package com.smartcash;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class VideoFrame extends JFrame {

    private JLabel fileLabel;
    private JFileChooser fileChooser;

    public VideoFrame() {

        setTitle("SmartCash Detector - Video Input");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel heading = new JLabel("CCTV VIDEO INPUT");

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setHorizontalAlignment(JLabel.CENTER);

        JLabel instruction = new JLabel(
                "Select a recorded CCTV video for analysis."
        );

        instruction.setHorizontalAlignment(JLabel.CENTER);

        JButton selectButton = new JButton("Select & Analyze Video");

        fileLabel = new JLabel("No video selected.");
        fileLabel.setHorizontalAlignment(JLabel.CENTER);

        fileChooser = new JFileChooser();

        selectButton.addActionListener(e -> selectVideo());

        panel.add(heading);
        panel.add(instruction);
        panel.add(selectButton);
        panel.add(fileLabel);

        add(panel);
    }

    private void selectVideo() {

        fileChooser.setDialogTitle("Choose CCTV Video");

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = fileChooser.getSelectedFile();

            String fileName = selectedFile.getName().toLowerCase();

            if (fileName.endsWith(".mp4")
                    || fileName.endsWith(".avi")
                    || fileName.endsWith(".mov")
                    || fileName.endsWith(".mkv")) {

                fileLabel.setText("Analyzing: " + selectedFile.getName());

                String information =
                        VideoProcessor.processVideo(selectedFile);

                JOptionPane.showMessageDialog(
                        this,
                        information,
                        "Video Analysis Result",
                        JOptionPane.INFORMATION_MESSAGE
                );

                fileLabel.setText("Last analyzed: " + selectedFile.getName());

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a valid video file!",
                        "Invalid File",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}