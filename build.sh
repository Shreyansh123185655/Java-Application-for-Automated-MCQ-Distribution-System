#!/bin/bash

# MCQ Distribution System - Build Script
# This script builds both Java and React components

echo "🚀 Building MCQ Distribution System..."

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

# Check if Java is installed
check_java() {
    print_status "Checking Java installation..."
    if command -v java &> /dev/null; then
        JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2)
        print_success "Java found: $JAVA_VERSION"
    else
        print_error "Java is not installed or not in PATH"
        exit 1
    fi
}

# Check if Maven is installed
check_maven() {
    print_status "Checking Maven installation..."
    if command -v mvn &> /dev/null; then
        MVN_VERSION=$(mvn -version | head -n 1 | cut -d' ' -f3)
        print_success "Maven found: $MVN_VERSION"
    else
        print_error "Maven is not installed or not in PATH"
        exit 1
    fi
}

# Check if Node.js is installed
check_node() {
    print_status "Checking Node.js installation..."
    if command -v node &> /dev/null; then
        NODE_VERSION=$(node --version)
        print_success "Node.js found: $NODE_VERSION"
    else
        print_error "Node.js is not installed or not in PATH"
        exit 1
    fi
}

# Build Java application
build_java() {
    print_status "Building Java application..."
    if mvn clean compile; then
        print_success "Java compilation successful"
    else
        print_error "Java compilation failed"
        exit 1
    fi
    
    # Copy dependencies
    print_status "Copying dependencies..."
    if mvn dependency:copy-dependencies -DoutputDirectory=target/dependency -q; then
        print_success "Dependencies copied successfully"
    else
        print_error "Failed to copy dependencies"
        exit 1
    fi
}

# Build React application
build_react() {
    print_status "Building React application..."
    
    # Check if node_modules exists
    if [ ! -d "node_modules" ]; then
        print_status "Installing Node.js dependencies..."
        if npm install; then
            print_success "Dependencies installed successfully"
        else
            print_error "Failed to install dependencies"
            exit 1
        fi
    fi
    
    # Build the React app
    if npm run build; then
        print_success "React build successful"
    else
        print_error "React build failed"
        exit 1
    fi
}

# Create WAR file
build_war() {
    print_status "Creating WAR file..."
    if mvn clean package; then
        print_success "WAR file created: target/mcq-distributor.war"
        
        # Show WAR file size
        if [ -f "target/mcq-distributor.war" ]; then
            WAR_SIZE=$(ls -lh target/mcq-distributor.war | awk '{print $5}')
            print_success "WAR file size: $WAR_SIZE"
        fi
    else
        print_error "WAR creation failed"
        exit 1
    fi
}

# Main build process
main() {
    echo "=================================="
    echo "MCQ Distribution System Builder"
    echo "=================================="
    echo
    
    # Check prerequisites
    check_java
    check_maven
    check_node
    echo
    
    # Build components
    build_java
    echo
    build_react
    echo
    build_war
    echo
    
    # Success message
    echo "=================================="
    print_success "🎉 Build completed successfully!"
    echo "=================================="
    echo
    echo "📦 Build artifacts:"
    echo "  • Java classes: target/classes/"
    echo "  • Dependencies: target/dependency/"
    echo "  • React build: dist/public/"
    echo "  • WAR file: target/mcq-distributor.war"
    echo
    echo "🚀 To run the application:"
    echo "  • Desktop: java -cp 'target/classes:target/dependency/*' com.replit.mcq.Main"
    echo "  • Web: Deploy target/mcq-distributor.war to Tomcat"
    echo "  • Development: npm run dev"
    echo
}

# Run main function
main "$@"
