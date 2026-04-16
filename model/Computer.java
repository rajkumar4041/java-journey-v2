package model;

public class Computer {
    public void playMusic() {
        System.out.println("music playing...");
    }

    public String getMePen(int cost) {
        if (cost > 0) {
            return "pen";
        }

        return "less cost";
    }

}
