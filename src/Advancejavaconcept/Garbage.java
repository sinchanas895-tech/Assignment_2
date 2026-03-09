package Advancejavaconcept;

public class Garbage {
    public static void main(String[] args) {
        Garbage garbage = new Garbage();
        garbage = null;
        System.gc();
    }
}