package ru.vsu.cs.oop26.g131.frolov_i_a.OOP_T1;

import java.io.IOException;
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
        return compareLines(firstLines, secondLines);

    }
    public List<DType> compareLines(List<String> firstLines, List<String> secondLines){
        List<DType> result = new ArrayList<>();
        int maxLines = Math.max(firstLines.size(), secondLines.size());

        for (int i = 0; i < maxLines; i++) {
            int lineNumber = i + 1;
            boolean hasFirst = i < firstLines.size();
            boolean hasSecond = i < secondLines.size();

            if(hasFirst && hasSecond){
                String first = firstLines.get(i);
                String second = secondLines.get(i);
                if(first.equals(second)){
                    result.add(new DType(lineNumber, lineNumber, DType.EQUAL, first, second));
                } else result.add(new DType(lineNumber, lineNumber, DType.MODIFIED, first, second));
            } else if (hasFirst) {
                result.add(new DType(lineNumber, -1, DType.REMOVED, firstLines.get(i), "" ));
            }else result.add(new DType(-1, lineNumber, DType.ADDED, "", secondLines.get(i)));
        }
        return result;

    }
}
