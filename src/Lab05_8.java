import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Lab05_8 {

    static File currentFile = null;

    public static void main(String[] args) {

        JFrame frame = new JFrame("68160158 Phloiphailin Sangthong n34");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");

        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemSaveAs = new JMenuItem("Save As");
        JMenuItem itemExit = new JMenuItem("Exit");

        menuFile.add(itemNew);
        menuFile.add(itemOpen);
        menuFile.add(itemSave);
        menuFile.add(itemSaveAs);
        menuFile.addSeparator();
        menuFile.add(itemExit);

        menuBar.add(menuFile);
        frame.setJMenuBar(menuBar);

        itemNew.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
            frame.setTitle("68160155 Panatda n33");
        });

        itemOpen.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(frame);

            if (result == JFileChooser.APPROVE_OPTION) {
                currentFile = fileChooser.getSelectedFile();
                try {
                    BufferedReader reader = new BufferedReader(
                            new FileReader(currentFile)
                    );
                    textArea.setText("");
                    String line;
                    while ((line = reader.readLine()) != null) {
                        textArea.append(line + "\n");
                    }
                    reader.close();
                    frame.setTitle(currentFile.getName());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Cannot open file");
                }
            }
        });

        itemSave.addActionListener(e -> {
            if (currentFile == null) {
                saveAs(frame, textArea);
            } else {
                saveFile(frame, textArea, currentFile);
            }
        });

        itemSaveAs.addActionListener(e -> {
            saveAs(frame, textArea);
        });

        itemExit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    static void saveFile(JFrame frame, JTextArea textArea, File file) {
        try {
            PrintWriter writer = new PrintWriter(file);
            writer.write(textArea.getText());
            writer.close();
            JOptionPane.showMessageDialog(frame,
                    "Save file successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame,
                    "Error saving file.");
        }
    }

    static void saveAs(JFrame frame, JTextArea textArea) {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showSaveDialog(frame);

        if (result == JFileChooser.APPROVE_OPTION) {
            currentFile = fileChooser.getSelectedFile();
            saveFile(frame, textArea, currentFile);
            frame.setTitle(currentFile.getName());
        }
    }
}