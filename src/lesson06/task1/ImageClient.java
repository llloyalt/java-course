package lesson06.task1;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;

public class ImageClient {
    public static void send(File file) throws IOException {
        try (Socket socket = new Socket("127.0.0.1", 8888);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             FileInputStream in = new FileInputStream(file)) {

            out.writeUTF(file.getName());
            out.writeLong(file.length());

            byte[] buffer = new byte[4096];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            out.flush();
        }
    }
}