package lesson06.task1;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main extends JFrame {
    private final JLabel preview = new JLabel("Файл не выбран", SwingConstants.CENTER);
    private File selectedFile;

    public Main() {
        setTitle("Клиент — отправка картинки");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton chooseButton = new JButton("Выбрать файл");
        JButton sendButton = new JButton("Отправить");

        JPanel buttons = new JPanel();
        buttons.add(chooseButton);
        buttons.add(sendButton);

        add(preview, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        chooseButton.addActionListener(e -> chooseFile());
        sendButton.addActionListener(e -> sendFile());
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
            ImageIcon icon = new ImageIcon(selectedFile.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(400, 300, Image.SCALE_SMOOTH);
            preview.setIcon(new ImageIcon(img));
            preview.setText("");
        }
    }

    private void sendFile() {
        if (selectedFile == null) {
            JOptionPane.showMessageDialog(this, "Сначала выберите файл");
            return;
        }
        try {
            ImageClient.send(selectedFile);
            JOptionPane.showMessageDialog(this, "Файл отправлен");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}