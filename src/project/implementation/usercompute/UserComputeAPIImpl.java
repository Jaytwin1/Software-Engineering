package project.implementation.usercompute;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import project.api.compute.ComputeEngineAPI;
import project.api.compute.ComputeInput;
import project.api.compute.ComputeJobRequest;
import project.api.compute.ComputeJobResponse;
import project.api.usercompute.UserComputeAPI;
import project.api.usercompute.UserComputeRequest;
import project.api.usercompute.UserComputeResponse;

import project.implementation.compute.ComputeEngineAPIImpl;
import project.implementation.compute.ComputeInputIm;
import project.implementation.compute.ComputeJobRequestIm;
import project.implementation.storagecompute.StorageComputeAPIImpl;

public class UserComputeAPIImpl implements UserComputeAPI {

    private final ComputeEngineAPI computeApi;

    public UserComputeAPIImpl() {
        this.computeApi =
                new ComputeEngineAPIImpl(
                        new StorageComputeAPIImpl());
    }

    @Override
    public UserComputeResponse process(UserComputeRequest request) {
        if (request == null) {
            return new UserComputeResponseIm(
            false,
            "Request cannot be null",
            null);
        }

        if (request.getSource() == null) {
            return new UserComputeResponseIm(
            false,
            "Input source cannot be null",
            null);
            }

        if (request.getEnd() == null) {
            return new UserComputeResponseIm(
            false,
            "Output destination cannot be null",
            null);
        }
        try {

            String inputPath =
                    request.getSource().getIdentifier();

            String outputPath =
                    request.getEnd().getIdentifier();

            int[] inputData = readInputFile(inputPath);

            ComputeInput computeInput =
                    new ComputeInputIm(inputData);

            ComputeJobRequest computeRequest =
                    new ComputeJobRequestIm(computeInput);

            ComputeJobResponse computeResponse =
                    computeApi.compute(computeRequest);

            if (!computeResponse.isSuccess()) {

                return new UserComputeResponseIm(
                        false,
                        computeResponse.getMessage(),
                        null);
            }

            int[] outputData =
                    computeResponse.getOutput().getData();

            writeOutputFile(outputPath, outputData);

            return new UserComputeResponseIm(
                    true,
                    "Computation completed successfully",
                    outputData);

        } 
        catch (Exception exception) {

            return new UserComputeResponseIm(
                    false,
                    exception.getMessage(),
                    null);
        }
    }

    private int[] readInputFile(String filePath) throws Exception {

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

    private void writeOutputFile(String filePath,int[] data) throws Exception {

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