package project.grpc;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import io.grpc.stub.StreamObserver;

import storagecompute.StorageCompute;
import storagecompute.StorageComputeServiceGrpc;

public class StorageComputeGrpcService
        extends StorageComputeServiceGrpc.StorageComputeServiceImplBase {

    @Override
    public void readFile(
            StorageCompute.ReadFileRequest request,
            StreamObserver<StorageCompute.ReadFileResponse> responseObserver) {

        try {

            List<Integer> numbers = new ArrayList<>();

            Scanner scanner =
                    new Scanner(new File(request.getFilePath()));

            while (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }

            scanner.close();

            StorageCompute.ReadFileResponse response =
                    StorageCompute.ReadFileResponse
                            .newBuilder()
                            .setSuccess(true)
                            .setMessage("Read successful")
                            .addAllData(numbers)
                            .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {

            responseObserver.onNext(
                    StorageCompute.ReadFileResponse
                            .newBuilder()
                            .setSuccess(false)
                            .setMessage(e.getMessage())
                            .build());

            responseObserver.onCompleted();
        }
    }
}

  