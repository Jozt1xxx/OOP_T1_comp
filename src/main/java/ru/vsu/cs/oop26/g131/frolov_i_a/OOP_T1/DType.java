package ru.vsu.cs.oop26.g131.frolov_i_a.OOP_T1;

public class DType {
    public static String EQUAL = "EQUAL";
    public static String MODIFIED = "MODIFIED";
    public static String ADDED = "ADDED";
    public static String REMOVED = "REMOVED";

    private final int leftLineNum;
    private final int rightLineNum;
    private final String type;
    private final String leftText;
    private final String rightText;

    public DType(int leftLineNum, int rightLineNum, String type, String leftText, String rightText){
        this.leftLineNum = leftLineNum;
        this.rightLineNum = rightLineNum;
        this.type = type;
        this.leftText = leftText;
        this.rightText = rightText;
    }

    public int getLeftLineNum() {
        return leftLineNum;
    }

    public int getRightLineNum() {
        return rightLineNum;
    }

    public String getType() {
        return type;
    }

    public String getLeftText() {
        return leftText;
    }

    public String getRightText() {
        return rightText;
    }
}
