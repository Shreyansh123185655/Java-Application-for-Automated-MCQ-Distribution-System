# Java Application for Automated MCQ Distribution System

A comprehensive Java application that manages multiple-choice questions (MCQs) and distributes them to students via PDF generation and email functionality.

## 🚀 Live Deployment

**🌐 Deployed Application:** https://dark-theme-builder--shreyanshfromra.replit.app

This application is live and accessible at the URL above. You can test all features directly in your browser.

## 🎯 Assignment Requirements Fulfilled

✅ **Read Excel file containing 100 MCQs**
✅ **Access separate sheet with 60+ students**  
✅ **Randomly assign 10 questions to each student**
✅ **Shuffle answer options for academic integrity**
✅ **Email questions to each student**
✅ **Generate PDF files** with naming convention: `StudentName_RegistrationNo.pdf`

## 🚀 Features

### Core Functionality
- **100 Comprehensive MCQs** covering Java, Data Structures, Databases, Web Development
- **65+ Students** with realistic data and registration numbers
- **Random Question Assignment** - 10 questions per student
- **Answer Shuffling** for academic integrity
- **PDF Generation** with proper naming convention
- **Email Distribution** with personalized content
- **Progress Tracking** and detailed logging

### User Interfaces
- **Java Swing Desktop Application** with industrial dashboard
- **Modern Web Interface** built with React + TypeScript
- **Responsive Design** for all screen sizes
- **Professional Dark Theme** UI

## � System Requirements & Installation

### 🔧 Prerequisites

#### **Java Development Environment**
- **Java JDK**: **OpenJDK 17** or **Oracle JDK 17+**
  - Download: https://adoptium.net/
  - Verify installation: `java -version` (should show 17.x.x)
- **Apache Maven**: **3.6.0+**
  - Download: https://maven.apache.org/download.cgi
  - Verify installation: `mvn -version`

#### **Node.js Environment**
- **Node.js**: **v20.19.27** or higher
  - Download: https://nodejs.org/ (LTS version recommended)
  - Verify installation: `node --version` (should show v20.x.x or higher)
- **npm**: Comes with Node.js
  - Verify installation: `npm --version`

#### **Optional: Web Deployment**
- **Apache Tomcat**: **10.1.x** (for WAR deployment)
  - Download: https://tomcat.apache.org/download-10.cgi
  - Alternative: Use built-in Node.js server

---

## 📦 Detailed Installation Guide

### **Step 1: System Requirements Verification**

Before installing, verify your system meets these requirements:

#### **Check Java Installation**
```bash
# Check if Java is installed
java -version

# Expected output should show:
# openjdk version "17.x.x" 202x-xx-xx
# OpenJDK Runtime Environment (build 17.x.x+xx)
# OpenJDK 64-Bit Server VM (build 17.x.x+xx, mixed mode, sharing)

# If Java is not installed or version < 17:
# Windows: Download from https://adoptium.net/
# macOS: brew install openjdk@17
# Linux: sudo apt install openjdk-17-jdk
```

#### **Check Maven Installation**
```bash
# Check if Maven is installed
mvn -version

# Expected output should show:
# Apache Maven 3.6.x or higher
# Maven home: /path/to/maven
# Java version: 17.x.x, vendor: AdoptOpenJDK

# If Maven is not installed:
# Windows: Download from https://maven.apache.org/download.cgi
# macOS: brew install maven
# Linux: sudo apt install maven
```

#### **Check Node.js Installation**
```bash
# Check Node.js version
node --version

# Expected output should show:
# v20.x.x or higher (v20.19.27 or newer)

# Check npm version
npm --version

# Expected output should show:
# 10.x.x or higher

# If Node.js is not installed:
# Windows: Download from https://nodejs.org/ (LTS version)
# macOS: brew install node
# Linux: curl -fsSL https://deb.nodesource.com/setup_20.x | sudo -E bash - && sudo apt-get install -y nodejs
```

---

### **Step 2: Clone the Repository**

```bash
# Create a directory for the project (optional)
mkdir ~/projects
cd ~/projects

# Clone the repository
git clone https://github.com/dibakarsinha/ShreyanshMinorProjectDemo.git

# Navigate to the project directory
cd ShreyanshMinorProjectDemo

# Verify the project structure
ls -la

# You should see these files and directories:
# - README.md
# - pom.xml
# - package.json
# - build.sh
# - run.sh
# - mcq_data.xlsx
# - src/
# - client/
# - server/
```

---

### **Step 3: Verify Project Files**

```bash
# Check if all required files are present
echo "=== Checking Java Source Files ==="
ls -la src/main/java/com/replit/mcq/
# Expected files:
# - Main.java
# - MCQDistributor.java
# - Question.java
# - Student.java
# - Logic.java

echo "=== Checking React Frontend Files ==="
ls -la client/src/
# Expected files:
# - main.tsx
# - App.tsx
# - index.css
# - pages/
# - components/
# - lib/

echo "=== Checking Configuration Files ==="
ls -la *.xml *.json *.sh *.xlsx
# Expected files:
# - pom.xml
# - package.json
# - build.sh
# - run.sh
# - mcq_data.xlsx
```

---

### **Step 4: Install Dependencies**

#### **Install Node.js Dependencies**
```bash
# Install all Node.js packages listed in package.json
npm install

# Verify installation
ls -la node_modules/
# Should contain folders like:
# - react/
# - typescript/
# - vite/
# - tailwindcss/
# - @radix-ui/
# - lucide-react/
# - etc.

# Check package-lock.json was created
ls -la package-lock.json
```

#### **Build Java Dependencies**
```bash
# Compile Java source code
mvn clean compile

# Verify compilation was successful
ls -la target/classes/com/replit/mcq/
# Should see .class files:
# - Main.class
# - MCQDistributor.class
# - Question.class
# - Student.class
# - Logic.class

# Copy all required dependencies
mvn dependency:copy-dependencies -DoutputDirectory=target/dependency

# Verify dependencies were copied
ls -la target/dependency/
# Should see JAR files like:
# - poi-ooxml-5.2.5.jar
# - pdfbox-3.0.1.jar
# - javax.mail-1.6.2.jar
# - flatlaf-3.4.jar
# - log4j-api-2.20.0.jar
# - etc.
```

---

### **Step 5: Build the Application**

#### **Make Scripts Executable (Linux/macOS)**
```bash
# Make build and run scripts executable
chmod +x build.sh run.sh

# Verify scripts are executable
ls -la *.sh
# Should show -rwxr-xr-x permissions
```

#### **Run Automated Build**
```bash
# Execute the build script
./build.sh

# The script will:
# 1. Check Java installation
# 2. Check Maven installation  
# 3. Check Node.js installation
# 4. Build Java components
# 5. Install Node.js dependencies
# 6. Build React frontend
# 7. Create WAR file

# Verify build artifacts
ls -la target/
# Should see:
# - classes/ (compiled Java)
# - dependency/ (JAR dependencies)
# - mcq-distributor.war (final WAR file)
```

#### **Manual Build (Alternative)**
```bash
# If automated build fails, build manually:

# Step 1: Clean previous builds
mvn clean

# Step 2: Compile Java source
mvn compile

# Step 3: Copy dependencies
mvn dependency:copy-dependencies -DoutputDirectory=target/dependency

# Step 4: Build React frontend
npm run build

# Step 5: Create WAR file for deployment
mvn clean package

# Verify all build artifacts exist
ls -la target/classes/
ls -la target/dependency/
ls -la dist/public/
ls -la target/mcq-distributor.war
```

---

### **Step 6: Run the Application**

#### **Option 1: Desktop Application (Java Swing)**
```bash
# Run the desktop GUI application
./run.sh desktop

# Or run manually:
java -cp "target/classes:target/dependency/*" com.replit.mcq.Main

# Expected behavior:
# - Java Swing window should appear
# - Professional industrial dashboard interface
# - Buttons for: Generate Excel, Start Distribution, Open Output, Show Logs
# - Configuration fields for Excel path, output directory, email settings

# Verify the GUI is running:
ps aux | grep "com.replit.mcq.Main" | grep -v grep
# Should show a Java process running
```

#### **Option 2: Web Application (React Development)**
```bash
# Start the React development server
./run.sh web

# Or start manually:
cd client
npx vite --port 3000 --host 0.0.0.0

# Expected behavior:
# - Vite development server starts
# - Access at http://localhost:3000
# - Hot reload enabled for development
# - Responsive web interface with dark/light theme

# Verify the server is running:
curl -s -w "Status: %{http_code}\n" http://localhost:3000 | tail -1
# Should return: Status: 200
```

#### **Option 3: Production Web Application (Tomcat)**
```bash
# Deploy to Tomcat (if Tomcat is installed)
./run.sh tomcat

# Or deploy manually:
# 1. Copy WAR file to Tomcat webapps
cp target/mcq-distributor.war /opt/homebrew/opt/tomcat@10/libexec/webapps/

# 2. Wait for Tomcat to deploy (usually 10-30 seconds)
sleep 15

# 3. Verify deployment
curl -s -w "Status: %{http_code}\n" http://localhost:8080/mcq-distributor/ | tail -1
# Should return: Status: 200

# Access the application at: http://localhost:8080/mcq-distributor/
```

---

### **Step 7: Verify Application Functionality**

#### **Check Sample Data**
```bash
# Verify Excel file exists
ls -la mcq_data.xlsx

# Check file size (should be around 10-15KB)
du -h mcq_data.xlsx

# Verify output directory exists
ls -la output_pdfs/

# If running for the first time, generate sample data:
# 1. Start desktop application
# 2. Click "Generate Excel" button
# 3. Check output_pdfs/ directory for generated PDFs
```

#### **Test Core Features**
```bash
# Test 1: Excel file reading
# The application should read mcq_data.xlsx containing:
# - 100 MCQs across 4 subjects
# - 65+ students with registration numbers

# Test 2: PDF generation
# After running distribution, check:
ls -la output_pdfs/*.pdf | wc -l
# Should show 65+ PDF files

# Test 3: File naming convention
ls output_pdfs/ | head -5
# Should show files like: StudentName_RegistrationNo.pdf

# Test 4: Web interface responsiveness
# Open http://localhost:3000 and test:
# - Dark/light theme toggle
# - Responsive design (resize browser)
# - Interactive PDF downloads
# - Real-time progress tracking
```

---

### **Step 8: Troubleshooting Common Issues**

#### **Java Issues**
```bash
# Problem: Java not found or wrong version
# Solution:
java -version
# If not Java 17+, install OpenJDK 17

# Problem: Class not found error
# Solution:
mvn clean compile
mvn dependency:copy-dependencies -DoutputDirectory=target/dependency

# Problem: GUI not appearing
# Solution:
# Check if running in headless environment
# Try: java -Djava.awt.headless=false -cp "target/classes:target/dependency/*" com.replit.mcq.Main
```

#### **Node.js Issues**
```bash
# Problem: npm install fails
# Solution:
npm cache clean --force
rm -rf node_modules package-lock.json
npm install

# Problem: Port already in use
# Solution:
lsof -ti:3000 | xargs kill -9
lsof -ti:5000 | xargs kill -9
lsof -ti:8080 | xargs kill -9

# Problem: Build fails
# Solution:
npm run build
# Check for any TypeScript errors
```

#### **Maven Issues**
```bash
# Problem: Maven command not found
# Solution:
# Add Maven to PATH or use full path to mvn executable

# Problem: Build fails with compilation errors
# Solution:
mvn clean
# Check Java version is 17+
# Check pom.xml for dependency issues

# Problem: Out of memory
# Solution:
export MAVEN_OPTS="-Xmx2g -XX:MaxPermSize=512m"
mvn clean package
```

---

### **Step 9: Success Verification**

```bash
# Final verification checklist:

echo "=== Java Application Check ==="
# 1. Java process running
ps aux | grep "com.replit.mcq.Main" | grep -v grep && echo "✅ Java app running" || echo "❌ Java app not running"

echo "=== Web Application Check ==="
# 2. Web server responding
curl -s http://localhost:3000 > /dev/null && echo "✅ Web app running" || echo "❌ Web app not running"

echo "=== Build Artifacts Check ==="
# 3. Build files exist
test -f target/mcq-distributor.war && echo "✅ WAR file created" || echo "❌ WAR file missing"
test -f target/classes/com/replit/mcq/Main.class && echo "✅ Java compiled" || echo "❌ Java compilation failed"
test -f dist/public/index.html && echo "✅ React built" || echo "❌ React build failed"

echo "=== Dependencies Check ==="
# 4. Dependencies installed
test -d node_modules && echo "✅ Node.js dependencies installed" || echo "❌ Node.js dependencies missing"
test -d target/dependency && echo "✅ Maven dependencies copied" || echo "❌ Maven dependencies missing"

echo "=== Sample Data Check ==="
# 5. Sample data available
test -f mcq_data.xlsx && echo "✅ Sample Excel file present" || echo "❌ Sample Excel file missing"
```

---

## 🎯 Quick Start Summary

For experienced developers, here's the condensed version:

```bash
# 1. Clone and setup
git clone https://github.com/dibakarsinha/ShreyanshMinorProjectDemo.git
cd ShreyanshMinorProjectDemo

# 2. Verify requirements
java -version    # Must be 17+
mvn -version     # Must be 3.6+
node --version   # Must be v20+

# 3. Build and run
chmod +x build.sh run.sh
./build.sh
./run.sh desktop

# 4. Alternative web interface
./run.sh web
# Open http://localhost:3000
```

---

## 🎮 Running the Application

### **Option 1: Desktop Application (Java Swing)**
```bash
./run.sh desktop
```
**Features:**
- Professional industrial dashboard
- Excel file processing
- PDF generation and email distribution
- Real-time progress tracking
- System logs and error handling

### **Option 2: Web Application (React + Node.js)**
```bash
./run.sh web
```
**Access:** http://localhost:3000
**Features:**
- Responsive design (Mobile/Tablet/Desktop)
- Dark/Light theme toggle
- Interactive PDF downloads
- Real-time statistics
- Student status tracking

### **Option 3: Production Web App (Tomcat)**
```bash
./run.sh tomcat
```
**Access:** http://localhost:8080/mcq-distributor/
**Features:**
- Optimized production build
- WAR deployment
- High performance
- Enterprise-ready

### **Option 4: Development Mode**
```bash
# Frontend development server
cd client
npx vite --port 3000 --host 0.0.0.0

# Backend API server
npm run dev
```

---

## � Project Dependencies

### **Java Dependencies (Maven)**
```xml
<!-- Core Java -->
<java.version>17</java.version>

<!-- Libraries -->
- Apache POI: 5.2.5 (Excel processing)
- Apache PDFBox: 3.0.1 (PDF generation)
- JavaMail: 1.6.2 (Email functionality)
- FlatLaf: 3.4 (Modern UI theme)
- Log4j: 2.20.0 (Logging)
- Servlet API: 4.0.1 (Web deployment)
```

### **Node.js Dependencies**
```json
{
  "react": "^18.3.1",
  "typescript": "^5.6.3",
  "vite": "^7.3.0",
  "tailwindcss": "^3.4.17",
  "@tanstack/react-query": "^5.60.5",
  "wouter": "^3.3.5",
  "lucide-react": "^0.453.0",
  "@radix-ui/*": "^1.1.0 - ^1.2.0" (UI components)
}
```

---

## 🌍 Cross-Platform Installation

### **Windows Installation**
```powershell
# 1. Install Chocolatey (if not installed)
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))

# 2. Install Java 17
choco install openjdk17

# 3. Install Maven
choco install maven

# 4. Install Node.js
choco install nodejs

# 5. Clone and build
git clone https://github.com/dibakarsinha/ShreyanshMinorProjectDemo.git
cd ShreyanshMinorProjectDemo
npm install
mvn clean package
./run.sh desktop
```

### **macOS Installation**
```bash
# 1. Install Homebrew (if not installed)
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# 2. Install Java 17
brew install openjdk@17

# 3. Install Maven
brew install maven

# 4. Install Node.js
brew install node

# 5. Clone and build
git clone https://github.com/dibakarsinha/ShreyanshMinorProjectDemo.git
cd ShreyanshMinorProjectDemo
npm install
mvn clean package
./run.sh desktop
```

### **Linux (Ubuntu/Debian) Installation**
```bash
# 1. Update package manager
sudo apt update

# 2. Install Java 17
sudo apt install openjdk-17-jdk

# 3. Install Maven
sudo apt install maven

# 4. Install Node.js
curl -fsSL https://deb.nodesource.com/setup_20.x | sudo -E bash -
sudo apt-get install -y nodejs

# 5. Clone and build
git clone https://github.com/dibakarsinha/ShreyanshMinorProjectDemo.git
cd ShreyanshMinorProjectDemo
npm install
mvn clean package
./run.sh desktop
```

---

## � Sample Data

The application includes:
- **100 MCQs** across 4 categories:
  - Java Programming (25 questions)
  - Data Structures & Algorithms (25 questions)
  - Database Systems (25 questions)
  - Web Development (25 questions)
- **65 Students** with:
  - Realistic names
  - Registration numbers (REG1000000001+)
  - University email addresses

**Excel File:** `mcq_data.xlsx` (included in repository)

---

## 🎨 Features Showcase

### Industrial Dashboard
- Modern dark theme interface
- Real-time progress tracking
- Detailed system logs
- Professional UI components

### PDF Generation
- Custom formatting with headers
- Student information included
- Proper page breaks
- Academic question layout

### Email Distribution
- Personalized content
- Professional formatting
- Batch processing
- Error handling

### Web Interface
- Responsive design for all devices
- Interactive PDF downloads
- Real-time statistics
- Dark/light theme toggle

---

## � Email Configuration

For email functionality, configure:
- **SMTP Server**: Gmail (smtp.gmail.com:587)
- **Authentication**: Use App Password (not regular password)
- **TLS**: Enabled

**Gmail App Password Setup:**
1. Go to Google Account settings
2. Enable 2-Step Verification
3. Generate App Password
4. Use App Password in application

---

## �� Troubleshooting

### Common Issues

**Java Version Issues:**
```bash
# Check Java version
java -version
# If not Java 17+, install OpenJDK 17
```

**Port Conflicts:**
```bash
# Kill processes on ports 3000, 5000, 8080
lsof -ti:3000 | xargs kill -9
lsof -ti:5000 | xargs kill -9
lsof -ti:8080 | xargs kill -9
```

**Maven Build Issues:**
```bash
# Clean and rebuild
mvn clean
mvn compile
```

**Node.js Issues:**
```bash
# Clear npm cache
npm cache clean --force
# Reinstall dependencies
rm -rf node_modules package-lock.json
npm install
```

**PDF Generation Warnings:**
- Font warnings are normal, PDFs still generate
- Ensure sufficient memory allocation

**Email Issues:**
- Use Gmail App Password, not regular password
- Check SMTP settings and network connectivity

### Performance Tips
- Use SSD for better I/O performance
- Allocate sufficient memory for large batches
- Monitor logs for processing status

---

## 📈 Assignment Compliance

| Requirement | Status | Implementation |
|-------------|--------|----------------|
| Read 100 MCQs | ✅ | Apache POI Excel processing |
| 60+ Students | ✅ | 65 students with realistic data |
| Random Assignment | ✅ | Collections.shuffle() |
| Answer Shuffling | ✅ | Option randomization |
| PDF Generation | ✅ | Apache PDFBox with naming convention |
| Email Distribution | ✅ | JavaMail API with Gmail SMTP |
| Professional UI | ✅ | Industrial dashboard design |

---

## 🤝 Contributing

1. Fork the repository
2. Create feature branch: `git checkout -b feature-name`
3. Commit changes: `git commit -m 'Add feature'`
4. Push to branch: `git push origin feature-name`
5. Create Pull Request

---

## 📄 License

This project is created for educational purposes as part of a Java programming assignment.

---

## 👤 Author

Created as a comprehensive solution for MCQ distribution assignment requirements.

---

## 🔗 Quick Start Commands

```bash
# Clone and run immediately
git clone https://github.com/dibakarsinha/ShreyanshMinorProjectDemo.git
cd ShreyanshMinorProjectDemo
./build.sh
./run.sh desktop

# Or run web interface
./run.sh web
# Open http://localhost:3000

# Or deploy to Tomcat
./run.sh tomcat
# Open http://localhost:8080/mcq-distributor/
```

---

**Note**: This project demonstrates advanced Java programming concepts including file processing, PDF generation, email functionality, and modern UI development. All dependencies are version-locked for consistent deployment across different environments.
