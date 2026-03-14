package org.example;

public class E3ArrayOfScores {
    public static void main(String[] args) {

        int[] scores = {75, 85, 90, 60, 82, 70};

        int count = 0;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > 80) {
                count++;
            }
        }

        System.out.println("Scores above 80: " + count);
    }
}
