package core;

import java.util.ArrayList;
import java.util.List;

public class DataProcessor {

    public static List<Integer> processData(List<Integer> input) {

        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();

        for (Integer num : input) {

            if (num >= 0) {
                positive.add(num);
            } else {
                negative.add(num);
            }
        }

        List<Integer> result = new ArrayList<>();

        int i = 0;

        while (i < positive.size() && i < negative.size()) {

            result.add(negative.get(i));
            result.add(positive.get(i));

            i++;
        }

        while (i < negative.size()) {
            result.add(negative.get(i));
            i++;
        }

        while (i < positive.size()) {
            result.add(positive.get(i));
            i++;
        }

        return result;
    }

    public static String[] processPipeline(String[] input) {

        List<Integer> numbers = new ArrayList<>();

        for (String s : input) {

            try {
                numbers.add(Integer.parseInt(s.trim()));
            } catch (Exception ignored) {
            }
        }

        List<Integer> result =
                processData(numbers);

        String[] output =
                new String[result.size()];

        for (int i = 0; i < result.size(); i++) {
            output[i] =
                    String.valueOf(result.get(i));
        }

        return output;
    }
}