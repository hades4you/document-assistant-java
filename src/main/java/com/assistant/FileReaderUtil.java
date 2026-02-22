package com.assistant;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class FileReaderUtil {
    public static String readFile(String filePath) throws IOException{
        return Files.readString(Path.of(filePath));
    }
}