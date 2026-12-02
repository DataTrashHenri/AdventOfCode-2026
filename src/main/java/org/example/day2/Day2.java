package org.example.day2;

import org.example.inputs.inputDay2;

public class Day2 {

    private static final int[] offsetToNext = {6, 1, 2, 3, 4, 5};
    private static final int[] lookup = new int['z'];
    public static int part1() {
        String input = inputDay2.input;
        lookup['r'] = 0;
        lookup['o'] = 1;
        lookup['y'] = 2;
        lookup['g'] = 3;
        lookup['b'] = 4;
        lookup['v'] = 5;
        int position = 0;
        for (var character :input.toCharArray()) {
            int rel_pos = position%6;
            int cmd_char = lookup[character];
            position += offsetToNext[(cmd_char - rel_pos +6)%6];
        }
        return position;
    }

}
