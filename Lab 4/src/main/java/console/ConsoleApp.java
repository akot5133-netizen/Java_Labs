package console;

import core.DataProcessor;
import core.FileUtils;
import models.InputArgs;

import java.util.Arrays;
import java.util.List;

public class ConsoleApp {

    public static void main(String[] args) {

        try {

            InputArgs inputArgs =
                    new InputArgs(args);

            List<String> data =
                    FileUtils.readFile(
                            inputArgs.getInputFile()
                    );

            String[] result =
                    DataProcessor.processPipeline(
                            data.toArray(new String[0])
                    );

            System.out.println("Результат:");

            for (String s : result) {
                System.out.println(s);
            }

            if (inputArgs.getOutputFile() != null) {

                FileUtils.writeFile(
                        inputArgs.getOutputFile(),
                        Arrays.asList(result)
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Ошибка: " + e.getMessage()
            );
        }
    }
}