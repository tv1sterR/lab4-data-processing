package models;

public class InputArgs {
    private final String inputFile;
    private final String outputFile; // может быть null

    public InputArgs(String inputFile, String outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
    }

    public String getInputFile() {
        return inputFile;
    }

    public String getOutputFile() {
        return outputFile;
    }

    public static InputArgs parse(String[] args) {
        String input = null;
        String output = null;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-i":
                case "--input":
                    if (i + 1 < args.length) {
                        input = args[++i];
                    }
                    break;
                case "-o":
                case "--output":
                    if (i + 1 < args.length) {
                        output = args[++i];
                    }
                    break;
            }
        }

        if (input == null) {
            throw new IllegalArgumentException("Не указан входной файл. Использование: -i input.txt [-o output.txt]");
        }

        return new InputArgs(input, output);
    }
}
