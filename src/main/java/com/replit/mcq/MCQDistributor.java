package com.replit.mcq;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class MCQDistributor {

    public interface LogCallback {
        void log(String message);
        void setProgress(int progress);
    }

    private LogCallback logger;

    public MCQDistributor(LogCallback logger) {
        this.logger = logger;
    }

    public void generateComprehensiveExcel(String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
            // Sheet 1: Questions (100 MCQs)
            Sheet qSheet = workbook.createSheet("Questions");
            Row qHeader = qSheet.createRow(0);
            qHeader.createCell(0).setCellValue("Question");
            qHeader.createCell(1).setCellValue("Option A");
            qHeader.createCell(2).setCellValue("Option B");
            qHeader.createCell(3).setCellValue("Option C");
            qHeader.createCell(4).setCellValue("Option D");
            qHeader.createCell(5).setCellValue("Correct Answer");

            // Java Programming Questions (1-25)
            String[][] javaQuestions = {
                {"What is the default value of a boolean variable in Java?", "true", "false", "null", "0", "B"},
                {"Which method is called when an object is created in Java?", "init()", "main()", "constructor", "create()", "C"},
                {"What is the size of int in Java?", "16 bits", "32 bits", "64 bits", "8 bits", "B"},
                {"Which keyword is used to inherit a class in Java?", "implements", "extends", "inherits", "super", "B"},
                {"What is the superclass of all classes in Java?", "Object", "Class", "Super", "Base", "A"},
                {"Which exception is thrown when you divide by zero?", "ArithmeticException", "NullPointerException", "ArrayIndexOutOfBoundsException", "IOException", "A"},
                {"What is the purpose of the 'final' keyword?", "To prevent inheritance", "To mark a method as final", "To create a constant", "All of the above", "D"},
                {"Which collection class does not allow duplicate elements?", "ArrayList", "LinkedList", "HashSet", "Vector", "C"},
                {"What is the default value of a String variable?", "null", "empty string", "\"\"", "None", "A"},
                {"Which method is used to get the length of a string?", "length()", "size()", "getLength()", "count()", "A"},
                {"What is polymorphism in Java?", "Method overloading", "Method overriding", "Both A and B", "None", "C"},
                {"Which interface is used to sort collections?", "Comparable", "Comparator", "Both A and B", "None", "C"},
                {"What is the purpose of the 'static' keyword?", "To create class-level members", "To create instance members", "To create local variables", "None", "A"},
                {"Which loop is guaranteed to execute at least once?", "for", "while", "do-while", "None", "C"},
                {"What is the default access modifier in Java?", "public", "private", "protected", "package-private", "D"},
                {"Which method is used to start a thread?", "run()", "start()", "execute()", "begin()", "B"},
                {"What is the purpose of the 'this' keyword?", "To refer to current object", "To refer to parent class", "To refer to static members", "None", "A"},
                {"Which class is used for input/output operations?", "IO", "Stream", "System", "File", "B"},
                {"What is the size of a char in Java?", "8 bits", "16 bits", "32 bits", "64 bits", "B"},
                {"Which keyword is used for method abstraction?", "abstract", "interface", "virtual", "override", "A"},
                {"What is the purpose of garbage collection?", "To free memory", "To optimize performance", "To handle exceptions", "None", "A"},
                {"Which class is the superclass of all exceptions?", "Exception", "Throwable", "Error", "RuntimeException", "B"},
                {"What is the purpose of the 'super' keyword?", "To refer to parent class", "To call parent constructor", "Both A and B", "None", "C"},
                {"Which interface is used for iteration?", "Iterator", "Enumeration", "Both A and B", "None", "C"},
                {"What is the default scope of a method in Java?", "public", "private", "protected", "package-private", "D"}
            };

            // Data Structures Questions (26-50)
            String[][] dsQuestions = {
                {"What is the time complexity of binary search?", "O(n)", "O(log n)", "O(n^2)", "O(1)", "B"},
                {"Which data structure uses LIFO principle?", "Queue", "Stack", "Array", "Linked List", "B"},
                {"What is the time complexity of inserting in a linked list?", "O(1)", "O(n)", "O(log n)", "O(n^2)", "A"},
                {"Which tree has at most two children per node?", "Binary Tree", "B-Tree", "B+ Tree", "AVL Tree", "A"},
                {"What is the purpose of a hash table?", "Fast lookup", "Sorting", "Searching", "All of the above", "A"},
                {"Which sorting algorithm has O(n log n) average time?", "Bubble Sort", "Quick Sort", "Selection Sort", "Insertion Sort", "B"},
                {"What is the space complexity of recursion?", "O(n)", "O(log n)", "O(1)", "O(n^2)", "A"},
                {"Which data structure is used in BFS?", "Stack", "Queue", "Array", "Tree", "B"},
                {"What is the purpose of a priority queue?", "FIFO", "LIFO", "Priority-based", "Random", "C"},
                {"Which algorithm is used for shortest path?", "Dijkstra's", "Prim's", "Kruskal's", "Floyd's", "A"},
                {"What is the height of a balanced binary tree?", "O(n)", "O(log n)", "O(1)", "O(n^2)", "B"},
                {"Which data structure supports range queries?", "Segment Tree", "Binary Tree", "Linked List", "Stack", "A"},
                {"What is the purpose of a heap?", "Priority queue", "Sorting", "Searching", "All of the above", "A"},
                {"Which traversal visits root first?", "Inorder", "Preorder", "Postorder", "Level order", "B"},
                {"What is the time complexity of quicksort in worst case?", "O(n log n)", "O(n^2)", "O(n)", "O(log n)", "B"},
                {"Which data structure is used for memoization?", "Array", "Hash Table", "Stack", "Queue", "B"},
                {"What is the purpose of a graph?", "Represent relationships", "Store data", "Sort elements", "None", "A"},
                {"Which algorithm finds minimum spanning tree?", "Dijkstra's", "Prim's", "Quick Sort", "Binary Search", "B"},
                {"What is the space complexity of merge sort?", "O(1)", "O(n)", "O(log n)", "O(n^2)", "B"},
                {"Which data structure is non-linear?", "Array", "Linked List", "Tree", "Stack", "C"},
                {"What is the purpose of a deque?", "Double-ended queue", "Priority queue", "Circular queue", "None", "A"},
                {"Which search algorithm requires sorted data?", "Linear Search", "Binary Search", "Hash Search", "None", "B"},
                {"What is the time complexity of heap operations?", "O(1)", "O(log n)", "O(n)", "O(n^2)", "B"},
                {"Which data structure is used in recursion?", "Stack", "Queue", "Array", "Tree", "A"},
                {"What is the purpose of a trie?", "String searching", "Numeric operations", "Sorting", "None", "A"}
            };

            // Database Questions (51-75)
            String[][] dbQuestions = {
                {"What is a primary key?", "Unique identifier", "Foreign key", "Index", "None", "A"},
                {"Which SQL command retrieves data?", "SELECT", "INSERT", "UPDATE", "DELETE", "A"},
                {"What is normalization?", "Data organization", "Data security", "Data backup", "None", "A"},
                {"Which join returns all records from left table?", "INNER JOIN", "LEFT JOIN", "RIGHT JOIN", "FULL JOIN", "B"},
                {"What is a foreign key?", "Reference to primary key", "Primary key", "Unique key", "None", "A"},
                {"Which SQL command adds data?", "SELECT", "INSERT", "UPDATE", "DELETE", "B"},
                {"What is an index?", "Data structure for fast search", "Primary key", "Foreign key", "None", "A"},
                {"Which clause filters data?", "WHERE", "GROUP BY", "ORDER BY", "HAVING", "A"},
                {"What is a transaction?", "Unit of work", "Database", "Table", "None", "A"},
                {"Which SQL command modifies data?", "SELECT", "INSERT", "UPDATE", "DELETE", "C"},
                {"What is denormalization?", "Combining tables", "Splitting tables", "Normalizing", "None", "A"},
                {"Which aggregate function counts rows?", "SUM()", "COUNT()", "AVG()", "MAX()", "B"},
                {"What is a view?", "Virtual table", "Physical table", "Index", "None", "A"},
                {"Which SQL command removes data?", "SELECT", "INSERT", "UPDATE", "DELETE", "D"},
                {"What is a stored procedure?", "Precompiled SQL", "Table", "View", "None", "A"},
                {"Which constraint ensures uniqueness?", "PRIMARY KEY", "FOREIGN KEY", "CHECK", "DEFAULT", "A"},
                {"What is a trigger?", "Automatic action", "Manual action", "Query", "None", "A"},
                {"Which join returns matching records?", "INNER JOIN", "LEFT JOIN", "RIGHT JOIN", "FULL JOIN", "A"},
                {"What is a schema?", "Database structure", "Data", "Table", "None", "A"},
                {"Which SQL command creates table?", "CREATE TABLE", "ALTER TABLE", "DROP TABLE", "None", "A"},
                {"What is a cursor?", "Database pointer", "Table", "Index", "None", "A"},
                {"Which function returns average?", "SUM()", "COUNT()", "AVG()", "MAX()", "C"},
                {"What is a deadlock?", "Resource conflict", "Data loss", "System crash", "None", "A"},
                {"Which clause groups data?", "WHERE", "GROUP BY", "ORDER BY", "HAVING", "B"},
                {"What is a backup?", "Data copy", "Data deletion", "Data update", "None", "A"}
            };

            // Web Development Questions (76-100)
            String[][] webQuestions = {
                {"What does HTML stand for?", "Hyper Text Markup Language", "High Tech Modern Language", "Home Tool Markup Language", "None", "A"},
                {"Which CSS property changes text color?", "color", "text-color", "font-color", "foreground", "A"},
                {"What is JavaScript?", "Programming language", "Markup language", "Database", "None", "A"},
                {"Which HTML tag creates link?", "<link>", "<a>", "<href>", "<url>", "B"},
                {"What is CSS?", "Styling language", "Programming language", "Database", "None", "A"},
                {"Which method selects HTML element?", "getElementById()", "selectElement()", "findElement()", "getElement()", "A"},
                {"What is HTTP?", "Protocol", "Language", "Database", "None", "A"},
                {"Which CSS property adds margin?", "margin", "padding", "spacing", "gap", "A"},
                {"What is DOM?", "Document Object Model", "Data Object Model", "Document Object Method", "None", "A"},
                {"Which HTTP method retrieves data?", "GET", "POST", "PUT", "DELETE", "A"},
                {"What is responsive design?", "Adaptive layout", "Fixed layout", "Dynamic layout", "None", "A"},
                {"Which CSS property positions elements?", "position", "place", "locate", "set", "A"},
                {"What is JSON?", "Data format", "Language", "Database", "None", "A"},
                {"Which HTML5 tag adds video?", "<video>", "<movie>", "<media>", "<play>", "A"},
                {"What is AJAX?", "Asynchronous JavaScript", "Synchronous JavaScript", "Animation", "None", "A"},
                {"Which CSS property creates flexbox?", "display: flex", "flexbox: true", "layout: flex", "None", "A"},
                {"What is REST?", "API architecture", "Database", "Language", "None", "A"},
                {"Which event occurs on click?", "onclick", "click", "press", "tap", "A"},
                {"What is a cookie?", "Data storage", "Program", "File", "None", "A"},
                {"Which CSS property adds border?", "border", "outline", "frame", "edge", "A"},
                {"What is localStorage?", "Client storage", "Server storage", "Database", "None", "A"},
                {"Which HTML tag creates form?", "<form>", "<input>", "<submit>", "<field>", "A"},
                {"What is Bootstrap?", "CSS framework", "JavaScript library", "Database", "None", "A"},
                {"Which method sends HTTP request?", "fetch()", "request()", "send()", "get()", "A"},
                {"What is a session?", "User state", "Data storage", "File", "None", "A"}
            };

            // Add all questions to the sheet
            int row = 1;
            for (String[] question : javaQuestions) {
                Row r = qSheet.createRow(row++);
                for (int i = 0; i < question.length; i++) {
                    r.createCell(i).setCellValue(question[i]);
                }
            }
            for (String[] question : dsQuestions) {
                Row r = qSheet.createRow(row++);
                for (int i = 0; i < question.length; i++) {
                    r.createCell(i).setCellValue(question[i]);
                }
            }
            for (String[] question : dbQuestions) {
                Row r = qSheet.createRow(row++);
                for (int i = 0; i < question.length; i++) {
                    r.createCell(i).setCellValue(question[i]);
                }
            }
            for (String[] question : webQuestions) {
                Row r = qSheet.createRow(row++);
                for (int i = 0; i < question.length; i++) {
                    r.createCell(i).setCellValue(question[i]);
                }
            }

            // Sheet 2: Students (65 students)
            Sheet sSheet = workbook.createSheet("Students");
            Row sHeader = sSheet.createRow(0);
            sHeader.createCell(0).setCellValue("Name");
            sHeader.createCell(1).setCellValue("Registration No");
            sHeader.createCell(2).setCellValue("Email");

            String[] firstNames = {"Alice", "Bob", "Charlie", "Diana", "Eva", "Frank", "Grace", "Henry", "Iris", "Jack", 
                                   "Kate", "Liam", "Mia", "Noah", "Olivia", "Peter", "Quinn", "Rachel", "Sam", "Tina",
                                   "Uma", "Victor", "Wendy", "Xavier", "Yara", "Zoe", "Adam", "Beth", "Carl", "Dana",
                                   "Eric", "Fiona", "George", "Helen", "Ian", "Julia", "Kevin", "Laura", "Mike", "Nancy",
                                   "Oscar", "Penny", "Quincy", "Ruby", "Steve", "Tara", "Ursula", "Vince", "Walter", "Xena",
                                   "Yvonne", "Zach", "Aaron", "Bella", "Chris", "Donna", "Ethan", "Faith", "Gary", "Hannah"};

            String[] lastNames = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Rodriguez", "Martinez",
                                 "Anderson", "Taylor", "Thomas", "Hernandez", "Moore", "Martin", "Jackson", "Thompson", "White", "Lopez",
                                 "Lee", "Gonzalez", "Harris", "Clark", "Lewis", "Robinson", "Walker", "Young", "Allen", "King"};

            for (int i = 0; i < 65; i++) {
                Row r = sSheet.createRow(i + 1);
                String firstName = firstNames[i % firstNames.length];
                String lastName = lastNames[i % lastNames.length];
                String name = firstName + " " + lastName;
                String regNo = "REG" + String.format("%09d", 1000000000L + i);
                String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@university.edu";
                
                r.createCell(0).setCellValue(name);
                r.createCell(1).setCellValue(regNo);
                r.createCell(2).setCellValue(email);
            }

            // Auto-size columns
            for (int i = 0; i < 6; i++) {
                qSheet.autoSizeColumn(i);
            }
            for (int i = 0; i < 3; i++) {
                sSheet.autoSizeColumn(i);
            }

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
            logger.log("Generated comprehensive Excel file with 100 MCQs and 65 students at: " + filePath);

        } catch (IOException e) {
            logger.log("Error generating Excel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void processDistribution(String excelPath, String outputDir, String emailUser, String emailPass) {
        try {
            logger.log("Starting MCQ Distribution Process...");
            logger.setProgress(5);

            FileInputStream fis = new FileInputStream(excelPath);
            Workbook workbook = WorkbookFactory.create(fis);

            // Read Questions
            Sheet qSheet = workbook.getSheet("Questions");
            List<Question> allQuestions = new ArrayList<>();
            for (Row row : qSheet) {
                if (row.getRowNum() == 0) continue;
                String qText = getCellValue(row.getCell(0));
                if (qText.isEmpty()) continue;
                
                List<String> options = new ArrayList<>();
                options.add(getCellValue(row.getCell(1)));
                options.add(getCellValue(row.getCell(2)));
                options.add(getCellValue(row.getCell(3)));
                options.add(getCellValue(row.getCell(4)));
                
                allQuestions.add(new Question(qText, options));
            }
            logger.log("Loaded " + allQuestions.size() + " questions from Excel.");
            logger.setProgress(15);

            // Read Students
            Sheet sSheet = workbook.getSheet("Students");
            List<Student> students = new ArrayList<>();
            for (Row row : sSheet) {
                if (row.getRowNum() == 0) continue;
                String name = getCellValue(row.getCell(0));
                String regNo = getCellValue(row.getCell(1));
                String email = getCellValue(row.getCell(2));
                if (!name.isEmpty()) {
                    students.add(new Student(name, regNo, email));
                }
            }
            logger.log("Loaded " + students.size() + " students from Excel.");
            logger.setProgress(25);

            File outDir = new File(outputDir);
            if (!outDir.exists()) outDir.mkdirs();

            int progressStep = 70 / Math.max(students.size(), 1);
            int currentProgress = 25;

            for (Student student : students) {
                // Randomly select 10 questions
                List<Question> assignedQuestions = new ArrayList<>(allQuestions);
                Collections.shuffle(assignedQuestions);
                List<Question> selected = assignedQuestions.subList(0, Math.min(10, assignedQuestions.size()));

                // Shuffle options for each question
                for (Question q : selected) {
                    Collections.shuffle(q.getOptions());
                }

                // Generate PDF
                createPDF(student, selected, outputDir);
                
                // Send Email
                if (emailUser != null && !emailUser.isEmpty()) {
                    sendEmail(student, selected, emailUser, emailPass);
                } else {
                    logger.log("Skipping email for " + student.getName() + " (No credentials provided)");
                }

                currentProgress += progressStep;
                logger.setProgress(Math.min(currentProgress, 95));
            }

            logger.log("Distribution completed successfully!");
            logger.log("Generated " + students.size() + " PDF files");
            if (emailUser != null && !emailUser.isEmpty()) {
                logger.log("Sent " + students.size() + " emails");
            }
            logger.setProgress(100);

        } catch (Exception e) {
            logger.log("Error during distribution: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
        case STRING:
            return cell.getStringCellValue();
        case NUMERIC:
            return String.valueOf((int) cell.getNumericCellValue());
        default:
            return "";
        }
    }

    private void createPDF(Student student, List<Question> questions, String outputDir) {
        String fileName = student.getName().replaceAll("\\s+", "_") + "_" + student.getRegistrationNo() + ".pdf";
        File file = new File(outputDir, fileName);

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 14);
                contentStream.beginText();
                contentStream.setLeading(16f);
                contentStream.newLineAtOffset(50, 720);
                
                contentStream.showText("MCQ Examination Paper");
                contentStream.newLine();
                contentStream.newLine();
                
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 12);
                contentStream.showText("Name: " + student.getName());
                contentStream.newLine();
                contentStream.showText("Registration No: " + student.getRegistrationNo());
                contentStream.newLine();
                contentStream.showText("Email: " + student.getEmail());
                contentStream.newLine();
                contentStream.newLine();
                
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 11);
                
                int qNum = 1;
                float yPosition = 650;
                
                for (Question q : questions) {
                    if (yPosition < 100) {
                        contentStream.endText();
                        page = new PDPage();
                        document.addPage(page);
                        contentStream.beginText();
                        contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 11);
                        contentStream.setLeading(16f);
                        contentStream.newLineAtOffset(50, 720);
                        yPosition = 650;
                    }
                    
                    contentStream.showText("Q" + qNum + ": " + q.getQuestionText());
                    contentStream.newLine();
                    
                    for (String opt : q.getOptions()) {
                        contentStream.showText("   " + opt);
                        contentStream.newLine();
                        yPosition -= 16;
                    }
                    
                    contentStream.newLine();
                    yPosition -= 16;
                    qNum++;
                }
                
                contentStream.endText();
            }

            document.save(file);
            logger.log("Generated PDF: " + fileName);

        } catch (IOException e) {
            logger.log("Failed to create PDF for " + student.getName() + ": " + e.getMessage());
        }
    }

    private void sendEmail(Student student, List<Question> questions, String from, String password) {
        Properties prop = new Properties();
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true");
        
        Session session = Session.getInstance(prop,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(from, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(student.getEmail())
            );
            message.setSubject("Your MCQ Examination Paper");

            StringBuilder body = new StringBuilder();
            body.append("Dear ").append(student.getName()).append(",\n\n");
            body.append("Please find below your MCQ examination questions:\n\n");
            body.append("Name: ").append(student.getName()).append("\n");
            body.append("Registration No: ").append(student.getRegistrationNo()).append("\n");
            body.append("Email: ").append(student.getEmail()).append("\n\n");
            body.append("Questions:\n");
            body.append("==========\n\n");

            int i = 1;
            for (Question q : questions) {
                body.append(i).append(". ").append(q.getQuestionText()).append("\n");
                for (String opt : q.getOptions()) {
                    body.append("   ").append(opt).append("\n");
                }
                body.append("\n");
                i++;
            }

            body.append("\nNote: Your personalized PDF has been generated and saved.\n");
            body.append("Please complete the examination and submit as per instructions.\n\n");
            body.append("Best regards,\n");
            body.append("Examination Department");

            message.setText(body.toString());

            Transport.send(message);
            logger.log("Email sent to " + student.getEmail());

        } catch (MessagingException e) {
            logger.log("Failed to send email to " + student.getName() + ": " + e.getMessage());
        }
    }
}
