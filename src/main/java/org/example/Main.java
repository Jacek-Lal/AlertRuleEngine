package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    private static final String NUMBER_ARRAY_REGEX = "^\\d+(,\\s*\\d+)*$";
    private static final String PROMPT_MSG = """
                    Type in an integer or comma separated integers OR
                    Click Enter to use default list (integers from 1 to 20) OR
                    Type "exit" to close the program
                    """;
    private static final String EXIT_KEYWORD = "exit";

    public static void main(String[] args) {

        List<IntegerRule> rules = setUpRules();
        int[] values;

        while (true) {
            System.out.println(PROMPT_MSG);

            String input = System.console().readLine();

            if (input.equalsIgnoreCase(EXIT_KEYWORD))
                break;

            if (input.matches(NUMBER_ARRAY_REGEX)) {
                values = inputToIntArray(input);
            } else {
                values = useDefaults();
            }

            StringBuilder sb = new StringBuilder();
            for (var value : values) {
                String label = evaluateByRules(value, rules);
                sb.append(label).append("\n");
            }
            System.out.println(sb);
        }
    }

    private static List<IntegerRule> setUpRules() {
        List<IntegerRule> rules = new ArrayList<>();
        rules.add(new DivisibleByRule(3, "LOW"));
        rules.add(new DivisibleByRule(5, "ADVISORY"));
        rules.add(new DivisibleByRule(7, "WARN"));
        rules.sort(IntegerRule::compareTo);

        return rules;
    }

    private static <T> String evaluateByRules(T value, List<? extends Rule<T>> rules) {
        String result = rules.stream()
                .filter(rule -> rule.evaluate(value))
                .map(Rule::getLabel)
                .collect(Collectors.joining());

        return result.isEmpty() ? value.toString() : result;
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