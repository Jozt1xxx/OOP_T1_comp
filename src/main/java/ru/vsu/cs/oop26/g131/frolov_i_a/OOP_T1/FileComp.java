package ru.vsu.cs.oop26.g131.frolov_i_a.OOP_T1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;

public class FileComp {
    private List<String> readLines(String filePath){
        try{
            Path path = Path.of(filePath);
            return Files.readAllLines(path);
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл");
            return new ArrayList<>();
        }
    }
    public List<DType> compareFiles(String firstFilePath, String secondFilePath){
        List<String> firstLines = readLines(firstFilePath);
        List<String> secondLines = readLines(secondFilePath);
        return //

    }
    public List<DType> compareLines(List<String> firstLines, List<String> secondLines){
        List<DType> result = new ArrayList<>();
        int maxLines
    }
}
