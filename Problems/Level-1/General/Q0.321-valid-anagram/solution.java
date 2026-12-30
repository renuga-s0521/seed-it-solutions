/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[]s=sc.next().toCharArray();
        char[]t=sc.next().toCharArray();

        Arrays.sort(s);
        Arrays.sort(t);

      System.out.println(Arrays.equals(s,t));
    }
}
