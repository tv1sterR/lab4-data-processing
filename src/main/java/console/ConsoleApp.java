package console;

import core.DataProcessor;
import core.FileUtils;
import models.InputArgs;

import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

public class ConsoleApp {

    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));

            InputArgs inputArgs = InputArgs.parse(args);

            List<String> lines = FileUtils.readLines(inputArgs.getInputFile());
            String[] inputArray = lines.toArray(new String[0]);

            String[] resultArray = DataProcessor.processPipeline(inputArray);

            System.out.println("Результат обработки:");
            Arrays.stream(resultArray).forEach(System.out::println);

            if (inputArgs.getOutputFile() != null) {
                FileUtils.writeLines(inputArgs.getOutputFile(), Arrays.asList(resultArray));
                System.out.println("Результат записан в файл: " + inputArgs.getOutputFile());
            }

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
