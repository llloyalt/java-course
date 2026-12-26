package lesson06.task2;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main extends JFrame {
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> fileList = new JList<>(listModel);
    private final File imagesDir = new File("images");

    public Main() {
        setTitle("Сервер — images");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        if (!imagesDir.exists()) {
            imagesDir.mkdirs();
        }

        add(new JScrollPane(fileList), BorderLayout.CENTER);

        fileList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String name = fileList.getSelectedValue();
                if (name != null) {
                    openImage(new File(imagesDir, name));
                }
            }
        });

        refreshFileList();

        ImageServer server = new ImageServer(imagesDir, this::refreshFileList);
        Thread t = new Thread(server);
        t.setDaemon(true);
        t.start();
    }

    private void refreshFileList() {
        listModel.clear();
        File[] files = imagesDir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isFile()) listModel.addElement(f.getName());
            }
        }
    }

    private void openImage(File file) {
        JFrame frame = new JFrame(file.getName());
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(this);
        frame.add(new JScrollPane(new JLabel(new ImageIcon(file.getAbsolutePath()))));
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}