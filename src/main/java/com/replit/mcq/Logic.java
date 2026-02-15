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

public class Logic {

    public interface LogCallback {
        void log(String message);
        void setProgress(int progress);
    }

    private LogCallback logger;

    public Logic(LogCallback logger) {
        this.logger = logger;
    }

    public void generateDummyExcel(String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
            // Sheet 1: Questions
            Sheet qSheet = workbook.createSheet("Questions");
            Row qHeader = qSheet.createRow(0);
            qHeader.createCell(0).setCellValue("Question");
            qHeader.createCell(1).setCellValue("Option A");
            qHeader.createCell(2).setCellValue("Option B");
            qHeader.createCell(3).setCellValue("Option C");
            qHeader.createCell(4).setCellValue("Option D");

            for (int i = 1; i <= 100; i++) {
                Row row = qSheet.createRow(i);
                row.createCell(0).setCellValue("Question " + i + ": What is Java?");
                row.createCell(1).setCellValue("A programming language");
                row.createCell(2).setCellValue("A type of coffee");
                row.createCell(3).setCellValue("An island");
                row.createCell(4).setCellValue("All of the above");
            }

            // Sheet 2: Students
            Sheet sSheet = workbook.createSheet("Students");
            Row sHeader = sSheet.createRow(0);
            sHeader.createCell(0).setCellValue("Name");
            sHeader.createCell(1).setCellValue("Registration No");
            sHeader.createCell(2).setCellValue("Email");

            for (int i = 1; i <= 60; i++) {
                Row row = sSheet.createRow(i);
                row.createCell(0).setCellValue("Student " + i);
                row.createCell(1).setCellValue("REG" + (1000 + i));
                row.createCell(2).setCellValue("student" + i + "@example.com");
            }

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
            logger.log("Generated dummy Excel file at: " + filePath);

        } catch (IOException e) {
            logger.log("Error generating Excel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void processDistribution(String excelPath, String outputDir, String emailUser, String emailPass) {
        try {
            logger.log("Starting process...");
            logger.setProgress(5);

            FileInputStream fis = new FileInputStream(excelPath);
            Workbook workbook = WorkbookFactory.create(fis);

            // Read Questions
            Sheet qSheet = workbook.getSheet("Questions");
            List<Question> allQuestions = new ArrayList<>();
            for (Row row : qSheet) {
                if (row.getRowNum() == 0) continue; // Skip header
                String qText = getCellValue(row.getCell(0));
                if (qText.isEmpty()) continue;
                
                List<String> options = new ArrayList<>();
                options.add(getCellValue(row.getCell(1)));
                options.add(getCellValue(row.getCell(2)));
                options.add(getCellValue(row.getCell(3)));
                options.add(getCellValue(row.getCell(4)));
                
                allQuestions.add(new Question(qText, options));
            }
            logger.log("Loaded " + allQuestions.size() + " questions.");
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
            logger.log("Loaded " + students.size() + " students.");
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
                
                // Send Email (Simulated if credentials missing)
                if (emailUser != null && !emailUser.isEmpty()) {
                    sendEmail(student, selected, emailUser, emailPass);
                } else {
                    logger.log("Skipping email for " + student.getName() + " (No credentials provided)");
                }

                currentProgress += progressStep;
                logger.setProgress(currentProgress);
            }

            logger.log("Completed successfully!");
            logger.setProgress(100);

        } catch (Exception e) {
            logger.log("Error: " + e.getMessage());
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
        String fileName = student.getName().replaceAll("\\s+", "") + "_" + student.getRegistrationNo() + ".pdf";
        File file = new File(outputDir, fileName);

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 12);
                contentStream.beginText();
                contentStream.setLeading(14.5f);
                contentStream.newLineAtOffset(25, 750);
                
                contentStream.showText("Name: " + student.getName());
                contentStream.newLine();
                contentStream.showText("Registration No: " + student.getRegistrationNo());
                contentStream.newLine();
                contentStream.newLine();
                
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 10);
                
                int qNum = 1;
                for (Question q : questions) {
                    // Simple text wrapping or truncation logic could go here
                    // For now, just printing the question text
                    contentStream.showText("Q" + qNum + ": " + q.getQuestionText());
                    contentStream.newLine();
                    for (String opt : q.getOptions()) {
                        contentStream.showText(" - " + opt);
                        contentStream.newLine();
                    }
                    contentStream.newLine();
                    qNum++;
                    
                    // Basic page break logic check omitted for brevity in this snippet
                    // In a full app, you'd check y-coordinate and add new page
                }
                
                contentStream.endText();
            }

            document.save(file);
            logger.log("Generated PDF for " + student.getName());

        } catch (IOException e) {
            logger.log("Failed to create PDF for " + student.getName() + ": " + e.getMessage());
        }
    }

    private void sendEmail(Student student, List<Question> questions, String from, String password) {
        Properties prop = new Properties();
        prop.put("mail.smtp.host", "smtp.gmail.com"); // Assuming Gmail
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true"); //TLS
        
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
            message.setSubject("Your MCQ Assignment");

            StringBuilder body = new StringBuilder();
            body.append("Dear ").append(student.getName()).append(",\n\n");
            body.append("Here are your assigned questions:\n\n");

            int i = 1;
            for (Question q : questions) {
                body.append(i).append(". ").append(q.getQuestionText()).append("\n");
                for (String opt : q.getOptions()) {
                    body.append("   - ").append(opt).append("\n");
                }
                body.append("\n");
                i++;
            }

            message.setText(body.toString());

            Transport.send(message);
            logger.log("Email sent to " + student.getEmail());

        } catch (MessagingException e) {
            logger.log("Failed to send email to " + student.getName() + ": " + e.getMessage());
        }
    }
}
