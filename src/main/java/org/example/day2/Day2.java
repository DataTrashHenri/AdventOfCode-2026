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

    public static int part2() {
        String input = "groovyyoyo";
        int position = 0;
        int index = 0;
        char cur_char = 'r';
        while (index < input.length()) {
            if (cur_char != input.charAt(index)) {
                System.out.println(cur_char + " != " + input.charAt(index));
                input = swapNext(input,index,cur_char);
            } else {
                System.out.println(cur_char + " == " + input.charAt(index));
            }
            cur_char = input.charAt(index);
            int rel_pos = position%6;
            int cmd_char = lookup[input.charAt(index)];
            position += offsetToNext[(cmd_char - rel_pos +6)%6];
            index++;
        }
        return position;
    }

    private static String swapNext(String input, int index, char cur_char) {
        for (int i = index+1; i < input.length(); i++) {
            if (input.charAt(i)== cur_char) {
                char temp = input.charAt(i);
                input = setCharAt(input,i,input.charAt(index));
                input = setCharAt(input,index,temp);
                System.out.println("found best change "+input);
                return input;
            }
        }
        int max_index = index+1;
        for (int i = index+1; i < input.length(); i++) {
            if (offsetToNext[(lookup[i] - lookup[index] +6)%6] > offsetToNext[(lookup[max_index] - lookup[index] +6)%6]) {
                System.out.println("found better char "+input.charAt(i) + " in " +input);
                max_index = i;
            }
        }
        if (max_index < input.length()) {
            char temp = input.charAt(max_index);
            input = setCharAt(input,max_index,input.charAt(index));
            input = setCharAt(input,index,temp);
        }
        System.out.println("Not Best found, found optional char "+input.charAt(index) + " in " +input);

        return input;
    }
    public static String setCharAt(String s, int index, char ch) {
        return s.substring(0,index) + ch + s.substring(index+1);
    }
}
