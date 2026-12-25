/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();

        int[]count= new int[10];
        for(int i=0;i<s.length();i++){
          count[s.charAt(i)-'0']++;
        }

        for(int i=0;i<10;i++){
          System.out.println(i+" : "+count[i]);
        }
    }
}
