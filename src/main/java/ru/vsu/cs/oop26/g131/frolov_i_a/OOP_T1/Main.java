//package ru.vsu.cs.oop26.g131.frolov_i_a.OOP_T1;
//
//
//import java.util.List;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner ss = new Scanner(System.in);
//        System.out.println("Введите путь к первому файлу");
//        String firstFilePath = ss.nextLine().trim();
//        System.out.println("Введите путь ко второму файлу");
//        String secondFilePath = ss.nextLine().trim();
//        FileComp comp = new FileComp();
//        List<DType> result = comp.compareFiles(firstFilePath, secondFilePath);
//        printResult(result);
//    }
//    private static void printResult(List<DType> diffResult) {
//        int equalCount = 0;
//        int modifiedCount = 0;
//        int addedCount = 0;
//        int removedCount = 0;
//
//        for (DType line : diffResult) {
//            if (DType.EQUAL.equals(line.getType())) {
//                equalCount++;
//                System.out.println("[" + line.getLeftLineNum() + "] = " + line.getLeftText());
//            } else if (DType.MODIFIED.equals(line.getType())) {
//                modifiedCount++;
//                System.out.println("[" + line.getLeftLineNum() + " -> " + line.getRightLineNum() + "] ~");
//                System.out.println("    - " + line.getLeftText());
//                System.out.println("    + " + line.getRightText());
//            } else if (DType.REMOVED.equals(line.getType())) {
//                removedCount++;
//                System.out.println("[" + line.getLeftLineNum() + "] - " + line.getLeftText());
//            } else if (DType.ADDED.equals(line.getType())) {
//                addedCount++;
//                System.out.println("[" + line.getRightLineNum() + "] + " + line.getRightText());
//            }
//        }
//
//        System.out.println();
//        System.out.println("Итого: совпало = " + equalCount
//                + ", изменено = " + modifiedCount
//                + ", добавлено =  " + addedCount
//                + ", удалено = " + removedCount);
//    }
//}
//
//
