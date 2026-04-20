package org.example;

import java.util.Arrays;

public class Main {
    private static final String NUMBER_ARRAY_REGEX = "^\\d+(,\\s*\\d+)*$";
    private static final String LOOP_MSG = """
                    Type an integer or comma separated integers or click Enter to use default list (1 ... 20)
                    Type "exit" to close the program
                    """;
    private static final String EXIT_KEYWORD = "exit";

    public static void main(String[] args) {

        while (true){
            System.out.println(LOOP_MSG);

            String input = System.console().readLine();

            if (input.equalsIgnoreCase(EXIT_KEYWORD))
                break;

            int[] numbers;

            if (input.matches(NUMBER_ARRAY_REGEX)) {
                numbers = inputToIntArray(input);
            } else {
                numbers = useDefaults();
            }

            for (int value : numbers){
                classifyNumber(value);
            }
        }
    }

    private static void classifyNumber(int value) {
        StringBuilder sb = new StringBuilder();
        if (value % 3 == 0) {
            sb.append("LOW");
        }
        if (value % 5 == 0) {
            sb.append("ADVISORY");
        }
        if (sb.isEmpty()) {
            sb.append(value);
        }
        System.out.println(sb);
    }

    private static int[] inputToIntArray(String input) {
        String formatted = input.replace(" ", "");

        return Arrays.stream(formatted.split(","))
                .mapToInt(Integer::valueOf)
                .toArray();
    }

    private static int[] useDefaults() {
        int[] defaultArray = new int[20];
        Arrays.setAll(defaultArray, v -> v + 1);

        return defaultArray;
    }
}