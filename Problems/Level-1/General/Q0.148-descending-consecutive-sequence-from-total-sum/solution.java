/**
 * Problem: Q0.148 - Descending Consecutive Sequence from Total Sum
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int[]arr= new int[n];
      long total = 0;

      for( int i=0; i<n;i++){
        arr[i]=sc.nextInt();
        total=total+arr[i];
      }
      for(int i=0; i<n; i++){
        System.out.print((total-arr[i])+" ");
      }
    }
  
}
