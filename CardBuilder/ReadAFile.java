package CardBuilder;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadAFile {
    public void readFile(String fileName) {
        try {
            File file = new File(fileName);
            FileReader fileReader = new FileReader(file);

            BufferedReader reader = new BufferedReader(fileReader);
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void readFileJava8(String fileName) {
        try {
            Files.lines(Path.of(fileName)).forEach(line -> System.out.println(line));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
