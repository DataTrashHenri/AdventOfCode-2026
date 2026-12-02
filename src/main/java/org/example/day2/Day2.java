package org.example.day2;


public class Day2 {

    private static final int[] offsetToNext = {6, 1, 2, 3, 4, 5};
    private static final int[] lookup = new int['z'];
    static {
        lookup['r'] = 0;
        lookup['o'] = 1;
        lookup['y'] = 2;
        lookup['g'] = 3;
        lookup['b'] = 4;
        lookup['v'] = 5;
    }
    public static int part1() {
        String input = "royyy";

        int position = 0;
        for (var character :input.toCharArray()) {
            int rel_pos = position%6;
            int cmd_char = lookup[character];
            position += offsetToNext[(cmd_char - rel_pos +6)%6];
        }
        return position;
    }

    public static int part2() {
        String input = "roygbvroygbvroygbv";
        int position = 0;
        int index = 0;
        char cur_char = 'r'; //start of search
        while (index < input.length()) {
            if (cur_char != input.charAt(index)) input = swapToNextBest(input,index,cur_char);
            position += offsetToNext[(lookup[input.charAt(index)] - position%6 +6)%6];
            cur_char = input.charAt(index++);
        }
        return position;
    }

    private static String swapToNextBest(String input, int index, char cur_char) {
        // find same of its kind
        for (int i = index+1; i < input.length(); i++) {
            if (input.charAt(i)== cur_char) {
                char temp = input.charAt(i);
                input = setCharAt(input,i,input.charAt(index));
                input = setCharAt(input,index,temp);
                return input;
            }
        }
        // next best option
        int max_index = index;
        for (int i = index; i < input.length(); i++) {
            if (offsetToNext[(lookup[input.charAt(i)] - lookup[input.charAt(index-1)] +6)%6] > offsetToNext[(lookup[input.charAt(max_index)] - lookup[input.charAt(index-1)] +6)%6])
                max_index = i;
        }
        char temp = input.charAt(max_index);
        input = setCharAt(input,max_index,input.charAt(index));
        input = setCharAt(input,index,temp);
        return input;
    }
    public static String setCharAt(String s, int index, char ch) {
        return s.substring(0,index) + ch + s.substring(index+1);
    }
}
