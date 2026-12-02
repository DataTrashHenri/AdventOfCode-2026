package org.example;

import org.example.day1.Day1;
import org.example.day2.Day2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int day1Part1 = Day1.part1();
        System.out.println("Day 1 Part 1 : " + day1Part1);
        int day1Part2 = Day1.part2();
        System.out.println("Day 1 Part 2 : " + day1Part2);

        int day2Part1 = Day2.part1();
        System.out.println("Day 2 Part 1 : " + day2Part1);
        int day2Part2 = Day2.part2();
        System.out.println("Day 2 Part 2 : " + day2Part2);
    }
}
