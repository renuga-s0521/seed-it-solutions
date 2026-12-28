/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[]words=sc.nextLine().split(" ");
          for(String w:words){
            if(w.length()%2==1)
              System.out.print(new StringBuilder(w).reverse()+" ");
            else
              System.out.print(w+" ");
          }
    }
}
