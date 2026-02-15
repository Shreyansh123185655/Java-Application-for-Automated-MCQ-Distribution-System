#!/bin/bash

# MCQ Distribution System - Run Script
# This script runs the application in different modes

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

# Show usage
show_usage() {
    echo "Usage: $0 [MODE]"
    echo ""
    echo "MODES:"
    echo "  desktop    - Run Java desktop application"
    echo "  web        - Run React web application"
    echo "  tomcat     - Deploy and run on Tomcat"
    echo "  build      - Build all components"
    echo "  clean      - Clean build artifacts"
    echo ""
    echo "EXAMPLES:"
    echo "  $0 desktop     # Run desktop GUI"
    echo "  $0 web         # Run web interface"
    echo "  $0 build       # Build everything"
    echo ""
}

# Check if build exists
check_build() {
    if [ ! -d "target/classes" ]; then
        print_warning "Build not found. Running build first..."
        ./build.sh
    fi
}

# Run desktop application
run_desktop() {
    print_status "Starting Java Desktop Application..."
    check_build
    
    if [ -f "mcq_data.xlsx" ]; then
        print_success "Excel file found: mcq_data.xlsx"
    else
        print_warning "Excel file not found. Application will generate it automatically."
    fi
    
    print_status "Launching MCQ Distributor Desktop Application..."
    java -cp "target/classes:target/dependency/*" com.replit.mcq.Main
}

# Run web application
run_web() {
    print_status "Starting React Web Application..."
    
    # Check if node_modules exists
    if [ ! -d "node_modules" ]; then
        print_status "Installing dependencies..."
        npm install
    fi
    
    # Check if build exists
    if [ ! -d "dist/public" ]; then
        print_warning "Build not found. Running build first..."
        npm run build
    fi
    
    print_status "Starting development server..."
    print_success "Web application will be available at: http://localhost:3000"
    npm run dev
}

# Deploy to Tomcat
run_tomcat() {
    print_status "Deploying to Tomcat..."
    check_build
    
    # Build WAR file
    if [ ! -f "target/mcq-distributor.war" ]; then
        print_status "Building WAR file..."
        mvn clean package
    fi
    
    # Check if Tomcat is running
    if command -v brew &> /dev/null; then
        TOMCAT_PATH="/opt/homebrew/opt/tomcat@10/libexec/webapps/"
        if [ -d "$TOMCAT_PATH" ]; then
            print_status "Deploying WAR to Tomcat..."
            cp target/mcq-distributor.war "$TOMCAT_PATH"
            print_success "WAR deployed to Tomcat"
            print_success "Application available at: http://localhost:8080/mcq-distributor/"
        else
            print_error "Tomcat not found at expected location"
            print_status "Please install Tomcat or update TOMCAT_PATH in script"
        fi
    else
        print_error "Homebrew not found. Please install Tomcat manually."
    fi
}

# Build all components
run_build() {
    print_status "Building all components..."
    ./build.sh
}

# Clean build artifacts
run_clean() {
    print_status "Cleaning build artifacts..."
    
    # Clean Maven
    if [ -f "pom.xml" ]; then
        mvn clean
    fi
    
    # Clean Node.js
    if [ -d "node_modules" ]; then
        rm -rf node_modules
    fi
    
    if [ -d "dist" ]; then
        rm -rf dist
    fi
    
    if [ -d "target" ]; then
        rm -rf target
    fi
    
    # Clean output files
    if [ -d "output_pdfs" ]; then
        rm -rf output_pdfs
    fi
    
    # Clean generated files
    rm -f mcq_data.xlsx data.xlsx
    
    print_success "Clean completed"
}

# Main script logic
case "${1:-}" in
    "desktop")
        run_desktop
        ;;
    "web")
        run_web
        ;;
    "tomcat")
        run_tomcat
        ;;
    "build")
        run_build
        ;;
    "clean")
        run_clean
        ;;
    "help"|"-h"|"--help")
        show_usage
        ;;
    *)
        echo "Unknown mode: ${1:-}"
        echo ""
        show_usage
        exit 1
        ;;
esac
