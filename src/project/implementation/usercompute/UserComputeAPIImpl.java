package project.implementation.usercompute;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import storagecompute.StorageCompute;
import storagecompute.StorageComputeServiceGrpc;
import project.implementation.storagecompute.StorageComputeGrpcClientImpl;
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
        this.computeApi = new ComputeEngineAPIImpl(new StorageComputeGrpcClientImpl());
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
            return new UserComputeResponseIm(false, "Output destination cannot be null", null);
        }
        try {

            String inputPath = request.getSource().getIdentifier();

            String outputPath = request.getEnd().getIdentifier();

            ManagedChannel channel = ManagedChannelBuilder
                    .forAddress("localhost", 50052)
                    .usePlaintext()
                    .build();

            StorageComputeServiceGrpc.StorageComputeServiceBlockingStub storageStub = StorageComputeServiceGrpc
                    .newBlockingStub(channel);

            StorageCompute.ReadFileResponse storageResponse = storageStub.readFile(
                    StorageCompute.ReadFileRequest
                            .newBuilder()
                            .setFilePath(inputPath)
                            .build());

            int[] inputData = storageResponse.getDataList()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .toArray();

            ComputeInput computeInput = new ComputeInputIm(inputData);

            ComputeJobRequest computeRequest = new ComputeJobRequestIm(computeInput);

            ComputeJobResponse computeResponse = computeApi.compute(computeRequest);

            if (!computeResponse.isSuccess()) {
                return new UserComputeResponseIm(false, computeResponse.getMessage(), null);
            }

            int[] outputData = computeResponse.getOutput().getData();
            StorageCompute.WriteFileResponse writeResponse = storageStub.writeFile(
                    StorageCompute.WriteFileRequest
                            .newBuilder()
                            .setFilePath(outputPath)
                            .setDelimiter(",")
                            .addAllData(
                                    java.util.Arrays.stream(outputData)
                                            .boxed()
                                            .toList())
                            .build());

            channel.shutdown();
            return new UserComputeResponseIm(true, "Computation completed successfully", outputData);

        } catch (Exception exception) {
            return new UserComputeResponseIm(false, exception.getMessage(), null);
        }
    }
}