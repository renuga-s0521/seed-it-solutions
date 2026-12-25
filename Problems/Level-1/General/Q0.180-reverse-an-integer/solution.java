/**
 * Problem: Q0.180 - Reverse an Integer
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
        String s= sc.next();

        for(int i= s.length()-1; i>=0;i--){
          System.out.print(s.charAt(i));
        }
    }
}
