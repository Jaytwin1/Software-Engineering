package project.implementation.storagecompute;

import project.api.storagecompute.StorageComputeAPI;
import project.api.storagecompute.StorageComputeRequest;
import project.api.storagecompute.StorageComputeResponse;

public class StorageComputeGrpcClientImpl
        implements StorageComputeAPI {

    @Override
    public StorageComputeResponse transfer(
            StorageComputeRequest request) {

        return new StorageComputeResponseIm(
                true,
                "Not implemented yet");
    }
}