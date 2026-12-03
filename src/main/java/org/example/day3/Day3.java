package org.example.day3;

import org.example.inputs.inputDay3;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class Day3 {

    public static int part1() {
        String input = inputDay3.input;
        AtomicInteger squares = new AtomicInteger();
        String[] rows = input.split("\n");
        IntStream.range(0, rows.length-1).forEach(row -> {
            //read rows '#' into list
            List<Vector<Integer>> list = new ArrayList<>();
            IntStream.range(0, rows[0].length()).forEach(i -> {
                if (rows[row].charAt(i) == '#') {
                    list.add(new Vector<>(List.of(row,i)));
                }
            });
            //finding squares
            for (int i = 0; i < list.size(); i++) {
                for (int j = i+1; j < list.size(); j++) {
                    if (isSquare(rows, list.get(i), list.get(j))) {
                        squares.getAndIncrement();
                    }
                }
            }
        });

        return squares.get();
    }

    private static boolean isSquare(String[] rows, Vector<Integer> p1, Vector<Integer> p2) {
        int sideLength = p2.get(1) - p1.get(1);
        if (p2.get(0) + sideLength >= rows.length)
            return false;
        Vector<Integer> bottomLeft = new Vector<>(List.of(p1.get(0)+sideLength, p1.get(1)));
        Vector<Integer> bottomRight = new Vector<>(List.of(p2.get(0)+sideLength, p2.get(1)));
        return rows[p1.get(0)].charAt(p1.get(1)) == '#' &&
                rows[p2.get(0)].charAt(p2.get(1)) == '#' &&
                rows[bottomLeft.get(0)].charAt(bottomLeft.get(1)) == '#' &&
                rows[bottomRight.get(0)].charAt(bottomRight.get(1)) == '#';
    }
}
