package project.implementation.usercompute;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import project.api.compute.ComputeEngineAPI;
import project.api.compute.ComputeInput;
import project.api.compute.ComputeJobRequest;
import project.api.compute.ComputeJobResponse;
import project.api.usercompute.UserComputeAPI;
import project.api.usercompute.UserComputeRequest;
import project.api.usercompute.UserComputeResponse;
import project.implementation.compute.ComputeInputIm;
import project.implementation.compute.ComputeJobRequestIm;
import project.implementation.compute.ComputeEngineAPIImpl;
import project.implementation.storagecompute.StorageComputeAPIImpl;

public class MultiThreadedUserComputeAPIImpl
        extends UserComputeAPIBase
        implements UserComputeAPI {

    private static final int MAX_THREADS = 4;

    private final ComputeEngineAPI computeApi;

    public MultiThreadedUserComputeAPIImpl() {
        computeApi = new ComputeEngineAPIImpl(
                new StorageComputeAPIImpl());
    }

    @Override
    public UserComputeResponse process(UserComputeRequest request) {

        try {

            String inputPath = request.getSource().getIdentifier();

            String outputPath = request.getEnd().getIdentifier();

            int[] inputData = readInputFile(inputPath);

            ExecutorService threadPool = Executors.newFixedThreadPool(MAX_THREADS);

            List<Future<int[]>> futures = new ArrayList<>();

            for (int value : inputData) {

                futures.add(
                        threadPool.submit(() -> {

                            ComputeInput computeInput = new ComputeInputIm(
                                    new int[] { value });

                            ComputeJobRequest computeRequest = new ComputeJobRequestIm(
                                    computeInput);

                            ComputeJobResponse response = computeApi.compute(
                                    computeRequest);

                            return response.getOutput()
                                    .getData();
                        }));
            }

            List<Integer> results = new ArrayList<>();

            for (Future<int[]> future : futures) {

                int[] partial = future.get();

                for (int value : partial) {
                    results.add(value);
                }
            }

            threadPool.shutdown();

            int[] outputData = new int[results.size()];

            for (int i = 0; i < results.size(); i++) {
                outputData[i] = results.get(i);
            }

            writeOutputFile(
                    outputPath,
                    outputData);

            return new UserComputeResponseIm(
                    true,
                    "Success",
                    outputData);

        } 
        catch (Exception e) {

            return new UserComputeResponseIm(
                    false,
                    e.getMessage(),
                    null);
        }
    }
}