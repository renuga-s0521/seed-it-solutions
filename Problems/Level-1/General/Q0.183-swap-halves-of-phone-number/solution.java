/**
 * Problem: Q0.183 - Swap Halves of Phone Number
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

      if(s.length()==12)s=s.substring(2);

      System.out.println(s.substring(5)+s.substring(0,5));
    }
}
