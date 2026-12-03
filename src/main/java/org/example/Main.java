package org.example;

import org.example.day1.Day1;
import org.example.day2.Day2;
import org.example.day3.Day3;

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

        int day3Part1 = Day3.part1();
        System.out.println("Day 3 Part 1 : " + day3Part1);
    }
}
