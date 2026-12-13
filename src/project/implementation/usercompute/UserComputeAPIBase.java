package project.implementation.usercompute;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class UserComputeAPIBase {

    protected int[] readInputFile(String filePath) throws Exception {

        List<Integer> numbers = new ArrayList<>();

        Scanner scanner = new Scanner(new File(filePath));

        while (scanner.hasNextInt()) {
            numbers.add(scanner.nextInt());
        }

        scanner.close();

        int[] result = new int[numbers.size()];

        for (int i = 0; i < numbers.size(); i++) {
            result[i] = numbers.get(i);
        }

        return result;
    }

    protected void writeOutputFile(
            String filePath,
            int[] data) throws Exception {

        PrintWriter writer = new PrintWriter(new File(filePath));

        for (int i = 0; i < data.length; i++) {

            if (i > 0) {
                writer.print(",");
            }

            writer.print(data[i]);
        }

        writer.println();
        writer.close();
    }
}