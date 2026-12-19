/**
 * Problem: Q0.44 - Valid Triangle by Three Sides
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-19
 * Language: java
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a= sc.nextLong();
        long b= sc.nextLong();
        long c= sc.nextLong();
      if(a+b>c&&b+c>a&&a+c>b){
        System.out.println("Valid");
      }
      else{
        System.out.println("Not Valid");
      }
    }
}
