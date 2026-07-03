package PROBLEMS;

import java.util.*;

public class Subsequence {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Character> s = new ArrayList<>();
        ArrayList<Character> t = new ArrayList<>();

        String st1 = input.nextLine();
        String st2 = input.nextLine();

        // String - 1
        for (Character n : st1.toCharArray()) {
            s.add(n);
        }

        // String - 2
        for (Character n : st2.toCharArray()) {
            t.add(n);
        }

        boolean isCorrect = false;

        for (Character i : s) {
            for (Character j : t) {
                if (i == j) {
                    isCorrect = true;
                    break;
                } else {
                    isCorrect = false;
                }
            }
            if (isCorrect == false) {
                break;
            }
        }

        System.out.println(isCorrect);

    }
}

// package PROBLEMS;
// import java.util.ArrayList;
// import java.util.Scanner;

// public class prob1 {
// public static void main(String[] args) {
// Scanner sc=new Scanner(System.in);
// String s1 = sc.nextLine();
// String t2 = sc.nextLine();
// ArrayList<Character> s = new ArrayList<>();
// for (char c : s1.toCharArray()) {
// s.add(c);
// }
// ArrayList<Character> t = new ArrayList<>();
// for (char c : t2.toCharArray()) {
// t.add(c);
// }
// boolean check = false;
// for (Character s2 : s) {
// for (Character t3 : t) {
// if (s2 == t3) {
// check = true;
// break;
// } else {
// check = false;
// }
// }
// }
// System.out.println(check);
// }

// }