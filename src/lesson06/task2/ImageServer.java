package lesson06.task2;

import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ImageServer implements Runnable {
    private final File imagesDir;
    private final Runnable onFileSaved;

    public ImageServer(File imagesDir, Runnable onFileSaved) {
        this.imagesDir = imagesDir;
        this.onFileSaved = onFileSaved;
    }

    @Override
    public void run() {
        try (ServerSocket server = new ServerSocket(8888)) {
            System.out.println("Сервер запущен на порту 8888");
            while (true) {
                Socket client = server.accept();
                Thread t = new Thread(new ClientHandler(client, imagesDir, onFileSaved));
                t.setDaemon(true);
                t.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}