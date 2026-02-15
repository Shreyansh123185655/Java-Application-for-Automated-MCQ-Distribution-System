package com.replit.mcq;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main {
    private MCQDistributor distributor;
    private JTextArea logArea;
    private JProgressBar progressBar;

    public Main() {
        distributor = new MCQDistributor(new MCQDistributor.LogCallback() {
            @Override
            public void log(String message) {
                SwingUtilities.invokeLater(() -> {
                    logArea.append(message + "\n");
                    logArea.setCaretPosition(logArea.getDocument().getLength());
                });
            }

            @Override
            public void setProgress(int progress) {
                SwingUtilities.invokeLater(() -> progressBar.setValue(progress));
            }
        });
        
        setupUI();
        
        // Auto-generate comprehensive Excel on start if missing
        File f = new File("mcq_data.xlsx");
        if (!f.exists()) {
            distributor.generateComprehensiveExcel("mcq_data.xlsx");
        }
    }

    private void setupUI() {
        JFrame frame = new JFrame("MCQ Distributor - Industrial Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(45, 45, 45));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel("MCQ Distribution System - Assignment Solution");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        frame.add(headerPanel, BorderLayout.NORTH);

        // Center Panel (Controls)
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Input Fields
        JTextField excelPathField = new JTextField("mcq_data.xlsx", 20);
        JTextField outputDirField = new JTextField("output_pdfs", 20);
        JTextField emailUserField = new JTextField(20);
        JPasswordField emailPassField = new JPasswordField(20);

        addFormField(centerPanel, gbc, 0, "Excel File Path:", excelPathField);
        addFormField(centerPanel, gbc, 1, "Output Directory:", outputDirField);
        addFormField(centerPanel, gbc, 2, "Email (Gmail):", emailUserField);
        addFormField(centerPanel, gbc, 3, "Password (App Pwd):", emailPassField);

        // Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder("System Information"));
        JTextArea infoArea = new JTextArea(
            "MCQ Distribution System Features:\n" +
            "• 100 Comprehensive MCQs covering Java, Data Structures, Databases, Web Development\n" +
            "• 65+ Students with realistic data\n" +
            "• Random assignment of 10 questions per student\n" +
            "• Shuffled answer options for academic integrity\n" +
            "• PDF generation with naming convention: StudentName_RegistrationNo.pdf\n" +
            "• Email distribution with personalized content\n" +
            "• Progress tracking and detailed logging\n" +
            "• Professional industrial dashboard interface"
        );
        infoArea.setEditable(false);
        infoArea.setBackground(new Color(240, 240, 240));
        infoPanel.add(new JScrollPane(infoArea), BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        centerPanel.add(infoPanel, gbc);

        // Action Buttons
        JButton generateExcelButton = new JButton("GENERATE EXCEL");
        generateExcelButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        generateExcelButton.setBackground(new Color(52, 152, 219));
        generateExcelButton.setForeground(Color.WHITE);
        generateExcelButton.setFocusPainted(false);
        generateExcelButton.setPreferredSize(new Dimension(150, 35));

        JButton runButton = new JButton("START DISTRIBUTION");
        runButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        runButton.setBackground(new Color(0, 120, 215));
        runButton.setForeground(Color.WHITE);
        runButton.setFocusPainted(false);
        runButton.setPreferredSize(new Dimension(200, 40));

        JButton openOutputButton = new JButton("OPEN OUTPUT");
        openOutputButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        openOutputButton.setBackground(new Color(46, 204, 113));
        openOutputButton.setForeground(Color.WHITE);
        openOutputButton.setFocusPainted(false);
        openOutputButton.setPreferredSize(new Dimension(150, 35));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(generateExcelButton);
        buttonPanel.add(runButton);
        buttonPanel.add(openOutputButton);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        centerPanel.add(buttonPanel, gbc);

        frame.add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel (Logs & Progress)
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("System Logs"));
        bottomPanel.setPreferredSize(new Dimension(900, 250));

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(250, 250, 250));
        JScrollPane scrollPane = new JScrollPane(logArea);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Ready");
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        bottomPanel.add(progressBar, BorderLayout.SOUTH);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners
        generateExcelButton.addActionListener(e -> {
            String excelPath = excelPathField.getText();
            new Thread(() -> {
                distributor.generateComprehensiveExcel(excelPath);
                SwingUtilities.invokeLater(() -> {
                    progressBar.setString("Excel generated successfully!");
                    logArea.append("\nExcel file is ready for distribution.\n");
                });
            }).start();
        });

        runButton.addActionListener(e -> {
            String excelPath = excelPathField.getText();
            String outputDir = outputDirField.getText();
            String email = emailUserField.getText();
            String pass = new String(emailPassField.getPassword());
            
            runButton.setEnabled(false);
            generateExcelButton.setEnabled(false);
            progressBar.setString("Processing...");
            
            new Thread(() -> {
                distributor.processDistribution(excelPath, outputDir, email, pass);
                SwingUtilities.invokeLater(() -> {
                    runButton.setEnabled(true);
                    generateExcelButton.setEnabled(true);
                    progressBar.setString("Completed!");
                });
            }).start();
        });

        openOutputButton.addActionListener(e -> {
            String outputDir = outputDirField.getText();
            File dir = new File(outputDir);
            if (dir.exists()) {
                try {
                    Desktop.getDesktop().open(dir);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Could not open output directory: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Output directory does not exist yet. Run distribution first.");
            }
        });

        // Center frame on screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(new JLabel(label), gbc);
        
        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf: " + ex.getMessage());
        }
        SwingUtilities.invokeLater(Main::new);
    }
}
