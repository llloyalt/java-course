package lesson06.task2;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket client;
    private final File imagesDir;
    private final Runnable onFileSaved;

    public ClientHandler(Socket client, File imagesDir, Runnable onFileSaved) {
        this.client = client;
        this.imagesDir = imagesDir;
        this.onFileSaved = onFileSaved;
    }

    @Override
    public void run() {
        try (DataInputStream in = new DataInputStream(client.getInputStream())) {
            String name = in.readUTF();
            long size = in.readLong();

            String newName = System.currentTimeMillis() + "_" + name;
            File outFile = new File(imagesDir, newName);

            try (FileOutputStream out = new FileOutputStream(outFile)) {
                byte[] buffer = new byte[4096];
                long remaining = size;
                while (remaining > 0) {
                    int read = in.read(buffer, 0, (int) Math.min(buffer.length, remaining));
                    if (read == -1) break;
                    out.write(buffer, 0, read);
                    remaining -= read;
                }
            }

            System.out.println("Сохранён файл: " + outFile.getName());
            onFileSaved.run();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try { client.close(); } catch (IOException ignored) {}
        }
    }
}