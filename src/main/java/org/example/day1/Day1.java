package org.example.day1;

import org.example.inputs.inputDay1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.OptionalDouble;
import java.util.stream.IntStream;


public class Day1 {

    public static int part1() {
        return solve((a, b) -> a > b);
    }

    public static int part2() {
        return solve((a, b) -> a < b);
    }

    public static int solve(Comparison comparison) {
        String input = inputDay1.input;
        HashMap<Integer, Integer> ids = new HashMap<>();

        String[] lines = input.split("\n");
        for (String line : lines) {
            int id = Integer.parseInt(line);
            ids.put(id, ids.getOrDefault(id, 0) + 1);
        }
        int[] result_ids = new int[3];
        IntStream.range(0,3).forEach(i -> {
            final int[] compared_id = {Integer.parseInt(lines[0])};
            ids.forEach((id, count) -> {
                if (comparison.compare(count, ids.get(compared_id[0]))) {
                    compared_id[0] = id;
                }
            });
            result_ids[i] = compared_id[0];
            ids.remove(compared_id[0]);
        });
        return Arrays.stream(result_ids).reduce(1, (a, b) -> a * b);
    }
}
