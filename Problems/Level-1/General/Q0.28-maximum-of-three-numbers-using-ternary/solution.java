/**
 * Problem: Q0.28 - Maximum of Three Numbers using Ternary
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a= sc.nextLong();
        long b= sc.nextLong();
        long c= sc.nextLong();
        long max= (a>b)?((a>c)?a:c):((b>c)?b:c);
        System.out.println(max);
    }
}
