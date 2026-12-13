package project.client;

import java.util.Scanner;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import usercompute.UserCompute;
import usercompute.UserComputeServiceGrpc;

public class UserComputeClient {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Compute Engine ===");

        System.out.print("Input file path: ");
        String inputPath = scanner.nextLine();

        System.out.print("Output file path: ");
        String outputPath = scanner.nextLine();

        System.out.print("Delimiter (leave blank for default): ");
        String delimiter = scanner.nextLine();

        ManagedChannel channel =
                ManagedChannelBuilder
                        .forAddress("localhost", 50051)
                        .usePlaintext()
                        .build();

        UserComputeServiceGrpc.UserComputeServiceBlockingStub stub =
                UserComputeServiceGrpc.newBlockingStub(channel);

        UserCompute.UserComputeRequest request =
                UserCompute.UserComputeRequest
                        .newBuilder()
                        .setInputPath(inputPath)
                        .setOutputPath(outputPath)
                        .setDelimiter(delimiter)
                        .build();

        try {

            UserCompute.UserComputeResponse response =
                    stub.process(request);

            if (response.getSuccess()) {

                System.out.println(
                        "Computation completed successfully.");

                System.out.println(
                        "Results written to: " + outputPath);

            } else {

                System.out.println(
                        "Computation failed.");

                System.out.println(
                        response.getMessage());
            }

        } catch (Exception e) {

            System.out.println(
                    "Unable to connect to server.");

            System.out.println(
                    e.getMessage());
        }

        channel.shutdown();
        scanner.close();
    }
}