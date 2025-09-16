package Package1;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileExsistsTest {


    @Test
    void FileExsistsTest(){
        boolean isFileExist = Files.exists(Path.of(System.getProperty("user.dir") + "\\files\\test_doc.txt"));
        System.out.println("isFileExist = " + isFileExist);
        assertTrue(isFileExist, "File does not exist! Check the file path.");

    }
}
