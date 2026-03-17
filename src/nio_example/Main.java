package nio_example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.regex.Pattern;

public class Main {
    static void main() throws IOException {
        Path path = Path.of("my.folder/readme.txt");



        if (!Files.exists(path)) {
            Files.createFile(path);
        }

        for (int i = 1; i <= 15; i++) {
            Files.writeString(path, "Hello" + i + "\n" + StandardOpenOption.APPEND);
        }


        List<String> list = Files.readAllLines(path);
        for (String s : list) {
            System.out.println(s);
        }
    }
}
