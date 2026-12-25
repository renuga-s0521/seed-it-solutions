/**
 * Problem: Q0.181 - Check Palindrome Number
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

        String rev="";
        for(int i = s.length()-1;i>=0;i--){
          rev +=s.charAt(i);
        }
      if(s.equals(rev))
        System.out.println("Yes");
      else
        System.out.println("No");
        
    }
}
