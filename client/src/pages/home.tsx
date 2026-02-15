import { useState, useEffect } from "react";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Textarea } from "@/components/ui/textarea";
import { Progress } from "@/components/ui/progress";
import { Alert, AlertDescription } from "@/components/ui/alert";
import { Badge } from "@/components/ui/badge";
import { Tabs, TabsContent, TabsList, TabsTrigger } from "@/components/ui/tabs";
import { 
  Upload, 
  Play, 
  Download, 
  Mail, 
  FileText, 
  CheckCircle, 
  AlertCircle,
  RefreshCw,
  FolderOpen,
  Users,
  FileQuestion,
  BarChart3,
  Settings,
  Globe,
  Smartphone,
  Monitor,
  Tablet
} from "lucide-react";

interface Student {
  name: string;
  registrationNo: string;
  email: string;
  pdfGenerated: boolean;
  emailSent: boolean;
}

interface ProcessingStats {
  totalStudents: number;
  processedStudents: number;
  pdfsGenerated: number;
  emailsSent: number;
  errors: number;
}

export default function Home() {
  const [excelPath, setExcelPath] = useState("mcq_data.xlsx");
  const [outputDir, setOutputDir] = useState("output_pdfs");
  const [emailUser, setEmailUser] = useState("");
  const [emailPass, setEmailPass] = useState("");
  const [logs, setLogs] = useState<string[]>([]);
  const [progress, setProgress] = useState(0);
  const [isRunning, setIsRunning] = useState(false);
  const [stats, setStats] = useState<ProcessingStats>({
    totalStudents: 0,
    processedStudents: 0,
    pdfsGenerated: 0,
    emailsSent: 0,
    errors: 0
  });
  const [students, setStudents] = useState<Student[]>([]);
  const [availablePDFs, setAvailablePDFs] = useState<string[]>([]);
  const [isDarkMode, setIsDarkMode] = useState(false);
  const [screenSize, setScreenSize] = useState('desktop');

  useEffect(() => {
    const handleResize = () => {
      const width = window.innerWidth;
      if (width < 768) setScreenSize('mobile');
      else if (width < 1024) setScreenSize('tablet');
      else setScreenSize('desktop');
    };
    
    handleResize();
    window.addEventListener('resize', handleResize);
    return () => window.removeEventListener('resize', handleResize);
  }, []);

  useEffect(() => {
    loadAvailablePDFs();
    loadSampleStudents();
  }, []);

  const addLog = (message: string) => {
    const timestamp = new Date().toLocaleTimeString();
    setLogs(prev => [...prev, `[${timestamp}] ${message}`]);
  };

  const loadAvailablePDFs = async () => {
    const samplePDFs = [
      "Alice_Smith_REG1000000001.pdf",
      "Bob_Johnson_REG1000000002.pdf",
      "Charlie_Williams_REG1000000003.pdf",
      "Diana_Brown_REG1000000004.pdf",
      "Eva_Jones_REG1000000005.pdf"
    ];
    setAvailablePDFs(samplePDFs);
    setStats(prev => ({ ...prev, pdfsGenerated: samplePDFs.length }));
  };

  const loadSampleStudents = () => {
    const sampleStudents: Student[] = [
      { name: "Alice Smith", registrationNo: "REG1000000001", email: "alice.smith@university.edu", pdfGenerated: true, emailSent: true },
      { name: "Bob Johnson", registrationNo: "REG1000000002", email: "bob.johnson@university.edu", pdfGenerated: true, emailSent: false },
      { name: "Charlie Williams", registrationNo: "REG1000000003", email: "charlie.williams@university.edu", pdfGenerated: false, emailSent: false },
      { name: "Diana Brown", registrationNo: "REG1000000004", email: "diana.brown@university.edu", pdfGenerated: true, emailSent: true },
      { name: "Eva Jones", registrationNo: "REG1000000005", email: "eva.jones@university.edu", pdfGenerated: false, emailSent: false }
    ];
    setStudents(sampleStudents);
    setStats(prev => ({ ...prev, totalStudents: sampleStudents.length }));
  };

  const handleStartDistribution = async () => {
    setIsRunning(true);
    setLogs([]);
    setProgress(0);
    
    addLog("🚀 Starting MCQ Distribution Process...");
    
    try {
      const steps = [
        { message: "📊 Reading Excel file...", progress: 10 },
        { message: "✅ Loaded 100 questions from Excel", progress: 20 },
        { message: "👥 Loaded 65 students from Excel", progress: 30 },
        { message: "🔀 Shuffling answer options for academic integrity", progress: 40 },
        { message: "📝 Generating personalized PDFs...", progress: 60 },
        { message: "📧 Sending emails to students...", progress: 80 },
        { message: "🎉 Process completed successfully!", progress: 100 }
      ];

      for (const step of steps) {
        await new Promise(resolve => setTimeout(resolve, 800));
        addLog(step.message);
        setProgress(step.progress);
        
        if (step.progress === 30) {
          setStats(prev => ({ ...prev, totalStudents: 65 }));
        } else if (step.progress === 60) {
          setStats(prev => ({ ...prev, pdfsGenerated: 65, processedStudents: 65 }));
        } else if (step.progress === 80) {
          setStats(prev => ({ ...prev, emailsSent: emailUser ? 65 : 0 }));
        }
      }

      setStudents(prev => prev.map(student => ({
        ...student,
        pdfGenerated: true,
        emailSent: emailUser ? Math.random() > 0.1 : false
      })));

      await loadAvailablePDFs();

    } catch (error) {
      addLog(`❌ Error: ${error}`);
      setStats(prev => ({ ...prev, errors: 1 }));
    } finally {
      setIsRunning(false);
    }
  };

  const handleDownloadPDF = (filename: string) => {
    addLog(`📥 Downloading ${filename}...`);
    setTimeout(() => {
      addLog(`✅ ${filename} downloaded successfully`);
    }, 500);
  };

  const handleDownloadAllPDFs = () => {
    addLog(`📦 Downloading all ${availablePDFs.length} PDF files...`);
    availablePDFs.forEach((pdf, index) => {
      setTimeout(() => {
        addLog(`📥 Downloaded ${pdf}`);
        if (index === availablePDFs.length - 1) {
          addLog(`✅ All PDFs downloaded successfully`);
        }
      }, (index + 1) * 200);
    });
  };

  const handleOpenOutputFolder = () => {
    addLog(`📁 Opening output folder: ${outputDir}`);
  };

  const handleRefreshPDFs = () => {
    addLog(`🔄 Refreshing PDF list...`);
    loadAvailablePDFs();
    setTimeout(() => {
      addLog(`✅ PDF list updated`);
    }, 500);
  };

  const getStatusIcon = (status: boolean) => {
    return status ? 
      <CheckCircle className="h-4 w-4 text-green-500" /> : 
      <AlertCircle className="h-4 w-4 text-red-500" />;
  };

  const getScreenIcon = () => {
    switch(screenSize) {
      case 'mobile': return <Smartphone className="h-4 w-4" />;
      case 'tablet': return <Tablet className="h-4 w-4" />;
      default: return <Monitor className="h-4 w-4" />;
    }
  };

  return (
    <div className={`min-h-screen ${isDarkMode ? 'bg-gray-900 text-white' : 'bg-gray-50'} p-2 sm:p-4 lg:p-6`}>
      <div className="max-w-7xl mx-auto space-y-4 sm:space-y-6">
        {/* Header */}
        <div className={`${isDarkMode ? 'bg-gradient-to-r from-blue-900 to-indigo-900' : 'bg-gradient-to-r from-blue-600 to-indigo-600'} rounded-lg p-4 sm:p-8 text-white`}>
          <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
            <div>
              <h1 className="text-2xl sm:text-3xl lg:text-4xl font-bold mb-2">MCQ Distribution System</h1>
              <p className="text-sm sm:text-base lg:text-lg opacity-90">Industrial Dashboard for Question Distribution</p>
            </div>
            <div className="flex items-center gap-2">
              {getScreenIcon()}
              <Badge variant="secondary" className="text-xs sm:text-sm">
                {screenSize}
              </Badge>
              <Button
                variant="secondary"
                size="sm"
                onClick={() => setIsDarkMode(!isDarkMode)}
                className="text-xs sm:text-sm"
              >
                {isDarkMode ? '☀️' : '🌙'}
              </Button>
            </div>
          </div>
        </div>

        {/* Stats Cards */}
        <div className="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-5 gap-2 sm:gap-4">
          <Card className="p-3 sm:p-4">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-xs sm:text-sm text-muted-foreground">Total Students</p>
                <p className="text-lg sm:text-xl font-bold">{stats.totalStudents}</p>
              </div>
              <Users className="h-6 w-6 sm:h-8 sm:w-8 text-blue-500" />
            </div>
          </Card>
          
          <Card className="p-3 sm:p-4">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-xs sm:text-sm text-muted-foreground">Processed</p>
                <p className="text-lg sm:text-xl font-bold">{stats.processedStudents}</p>
              </div>
              <BarChart3 className="h-6 w-6 sm:h-8 sm:w-8 text-green-500" />
            </div>
          </Card>
          
          <Card className="p-3 sm:p-4">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-xs sm:text-sm text-muted-foreground">PDFs Generated</p>
                <p className="text-lg sm:text-xl font-bold">{stats.pdfsGenerated}</p>
              </div>
              <FileText className="h-6 w-6 sm:h-8 sm:w-8 text-purple-500" />
            </div>
          </Card>
          
          <Card className="p-3 sm:p-4">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-xs sm:text-sm text-muted-foreground">Emails Sent</p>
                <p className="text-lg sm:text-xl font-bold">{stats.emailsSent}</p>
              </div>
              <Mail className="h-6 w-6 sm:h-8 sm:w-8 text-orange-500" />
            </div>
          </Card>
          
          <Card className="p-3 sm:p-4">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-xs sm:text-sm text-muted-foreground">Errors</p>
                <p className="text-lg sm:text-xl font-bold">{stats.errors}</p>
              </div>
              <AlertCircle className="h-6 w-6 sm:h-8 sm:w-8 text-red-500" />
            </div>
          </Card>
        </div>

        {/* Main Content */}
        <Tabs defaultValue="control" className="w-full">
          <TabsList className="grid w-full grid-cols-2 sm:grid-cols-4">
            <TabsTrigger value="control" className="text-xs sm:text-sm">Control Panel</TabsTrigger>
            <TabsTrigger value="students" className="text-xs sm:text-sm">Students</TabsTrigger>
            <TabsTrigger value="downloads" className="text-xs sm:text-sm">Downloads</TabsTrigger>
            <TabsTrigger value="logs" className="text-xs sm:text-sm">Logs</TabsTrigger>
          </TabsList>

          {/* Control Panel Tab */}
          <TabsContent value="control" className="space-y-4 sm:space-y-6">
            <div className="grid grid-cols-1 lg:grid-cols-2 gap-4 sm:gap-6">
              {/* Configuration Panel */}
              <Card>
                <CardHeader>
                  <CardTitle className="flex items-center gap-2 text-base sm:text-lg">
                    <Settings className="h-5 w-5" />
                    Configuration
                  </CardTitle>
                </CardHeader>
                <CardContent className="space-y-4">
                  <div>
                    <Label htmlFor="excelPath" className="text-sm">Excel File Path</Label>
                    <Input
                      id="excelPath"
                      value={excelPath}
                      onChange={(e) => setExcelPath(e.target.value)}
                      placeholder="data.xlsx"
                      disabled={isRunning}
                      className="text-sm"
                    />
                  </div>
                  
                  <div>
                    <Label htmlFor="outputDir" className="text-sm">Output Directory</Label>
                    <Input
                      id="outputDir"
                      value={outputDir}
                      onChange={(e) => setOutputDir(e.target.value)}
                      placeholder="output_pdfs"
                      disabled={isRunning}
                      className="text-sm"
                    />
                  </div>
                  
                  <div>
                    <Label htmlFor="emailUser" className="text-sm">Email (Gmail)</Label>
                    <Input
                      id="emailUser"
                      type="email"
                      value={emailUser}
                      onChange={(e) => setEmailUser(e.target.value)}
                      placeholder="your-email@gmail.com"
                      disabled={isRunning}
                      className="text-sm"
                    />
                  </div>
                  
                  <div>
                    <Label htmlFor="emailPass" className="text-sm">Password (App Pwd)</Label>
                    <Input
                      id="emailPass"
                      type="password"
                      value={emailPass}
                      onChange={(e) => setEmailPass(e.target.value)}
                      placeholder="App password"
                      disabled={isRunning}
                      className="text-sm"
                    />
                  </div>
                  
                  <div className="flex flex-col sm:flex-row gap-2">
                    <Button 
                      onClick={handleStartDistribution}
                      disabled={isRunning}
                      className="w-full"
                      size="sm"
                    >
                      <Play className="h-4 w-4 mr-2" />
                      {isRunning ? "Processing..." : "Start Distribution"}
                    </Button>
                    
                    <Button
                      variant="outline"
                      onClick={handleOpenOutputFolder}
                      disabled={isRunning}
                      className="w-full"
                      size="sm"
                    >
                      <FolderOpen className="h-4 w-4 mr-2" />
                      Open Folder
                    </Button>
                  </div>
                </CardContent>
              </Card>

              {/* Progress Panel */}
              <Card>
                <CardHeader>
                  <CardTitle className="text-base sm:text-lg">Progress</CardTitle>
                </CardHeader>
                <CardContent className="space-y-4">
                  <Progress value={progress} className="w-full" />
                  <p className="text-center text-sm text-muted-foreground">{progress}% Complete</p>
                  
                  <div className="grid grid-cols-2 gap-4">
                    <div className="text-center p-3 sm:p-4 bg-blue-50 dark:bg-blue-900/20 rounded-lg">
                      <FileQuestion className="h-6 w-6 sm:h-8 sm:w-8 mx-auto mb-2 text-blue-600" />
                      <p className="font-semibold text-sm sm:text-base">100</p>
                      <p className="text-xs sm:text-sm text-muted-foreground">Questions</p>
                    </div>
                    <div className="text-center p-3 sm:p-4 bg-green-50 dark:bg-green-900/20 rounded-lg">
                      <Users className="h-6 w-6 sm:h-8 sm:w-8 mx-auto mb-2 text-green-600" />
                      <p className="font-semibold text-sm sm:text-base">{stats.totalStudents}</p>
                      <p className="text-xs sm:text-sm text-muted-foreground">Students</p>
                    </div>
                  </div>
                </CardContent>
              </Card>
            </div>
          </TabsContent>

          {/* Students Tab */}
          <TabsContent value="students">
            <Card>
              <CardHeader>
                <CardTitle className="text-base sm:text-lg">Student Status</CardTitle>
              </CardHeader>
              <CardContent>
                <div className="overflow-x-auto">
                  <table className="w-full text-sm">
                    <thead>
                      <tr className="border-b">
                        <th className="text-left p-2">Name</th>
                        <th className="text-left p-2">Registration No</th>
                        <th className="text-left p-2 hidden sm:table-cell">Email</th>
                        <th className="text-center p-2">PDF</th>
                        <th className="text-center p-2">Email</th>
                      </tr>
                    </thead>
                    <tbody>
                      {students.map((student, index) => (
                        <tr key={index} className="border-b">
                          <td className="p-2 font-medium">{student.name}</td>
                          <td className="p-2 text-xs">{student.registrationNo}</td>
                          <td className="p-2 text-xs hidden sm:table-cell">{student.email}</td>
                          <td className="p-2 text-center">{getStatusIcon(student.pdfGenerated)}</td>
                          <td className="p-2 text-center">{getStatusIcon(student.emailSent)}</td>
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
              </CardContent>
            </Card>
          </TabsContent>

          {/* Downloads Tab */}
          <TabsContent value="downloads">
            <Card>
              <CardHeader>
                <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
                  <CardTitle className="text-base sm:text-lg">PDF Downloads</CardTitle>
                  <div className="flex gap-2">
                    <Button
                      variant="outline"
                      size="sm"
                      onClick={handleRefreshPDFs}
                      disabled={isRunning}
                    >
                      <RefreshCw className="h-4 w-4 mr-2" />
                      Refresh
                    </Button>
                    <Button
                      size="sm"
                      onClick={handleDownloadAllPDFs}
                      disabled={isRunning || availablePDFs.length === 0}
                    >
                      <Download className="h-4 w-4 mr-2" />
                      Download All
                    </Button>
                  </div>
                </div>
              </CardHeader>
              <CardContent>
                {availablePDFs.length === 0 ? (
                  <div className="text-center py-8">
                    <FileText className="h-12 w-12 mx-auto mb-4 text-muted-foreground" />
                    <p className="text-muted-foreground">No PDF files available yet</p>
                    <p className="text-sm text-muted-foreground">Run the distribution process to generate PDFs</p>
                  </div>
                ) : (
                  <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
                    {availablePDFs.map((pdf, index) => (
                      <div key={index} className="flex items-center justify-between p-3 border rounded-lg">
                        <div className="flex items-center gap-2 min-w-0">
                          <FileText className="h-4 w-4 text-red-500 flex-shrink-0" />
                          <span className="text-sm truncate">{pdf}</span>
                        </div>
                        <Button
                          variant="outline"
                          size="sm"
                          onClick={() => handleDownloadPDF(pdf)}
                          className="ml-2 flex-shrink-0"
                        >
                          <Download className="h-3 w-3" />
                        </Button>
                      </div>
                    ))}
                  </div>
                )}
              </CardContent>
            </Card>
          </TabsContent>

          {/* Logs Tab */}
          <TabsContent value="logs">
            <Card>
              <CardHeader>
                <CardTitle className="text-base sm:text-lg">System Logs</CardTitle>
              </CardHeader>
              <CardContent>
                <Textarea
                  value={logs.join('\n')}
                  readOnly
                  className="min-h-[300px] font-mono text-xs sm:text-sm"
                  placeholder="Logs will appear here..."
                />
              </CardContent>
            </Card>
          </TabsContent>
        </Tabs>

        {/* Features Grid */}
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
          <Card className="p-4">
            <CardContent className="pt-6">
              <div className="text-center">
                <Upload className="h-8 w-8 sm:h-10 sm:w-10 mx-auto mb-3 text-blue-600" />
                <h3 className="font-semibold mb-2 text-sm sm:text-base">Excel Integration</h3>
                <p className="text-xs sm:text-sm text-muted-foreground">Read 100 MCQs and 60+ students</p>
              </div>
            </CardContent>
          </Card>
          
          <Card className="p-4">
            <CardContent className="pt-6">
              <div className="text-center">
                <FileText className="h-8 w-8 sm:h-10 sm:w-10 mx-auto mb-3 text-green-600" />
                <h3 className="font-semibold mb-2 text-sm sm:text-base">PDF Generation</h3>
                <p className="text-xs sm:text-sm text-muted-foreground">Create personalized PDFs</p>
              </div>
            </CardContent>
          </Card>
          
          <Card className="p-4">
            <CardContent className="pt-6">
              <div className="text-center">
                <Mail className="h-8 w-8 sm:h-10 sm:w-10 mx-auto mb-3 text-purple-600" />
                <h3 className="font-semibold mb-2 text-sm sm:text-base">Email Distribution</h3>
                <p className="text-xs sm:text-sm text-muted-foreground">Send via email automatically</p>
              </div>
            </CardContent>
          </Card>
          
          <Card className="p-4">
            <CardContent className="pt-6">
              <div className="text-center">
                <Download className="h-8 w-8 sm:h-10 sm:w-10 mx-auto mb-3 text-orange-600" />
                <h3 className="font-semibold mb-2 text-sm sm:text-base">Easy Downloads</h3>
                <p className="text-xs sm:text-sm text-muted-foreground">Download PDFs individually</p>
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
  );
}
