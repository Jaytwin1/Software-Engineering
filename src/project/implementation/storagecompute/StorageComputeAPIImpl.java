package project.implementation.storagecompute;

import project.api.storagecompute.StorageComputeAPI;
import project.api.storagecompute.StorageComputeRequest;
import project.api.storagecompute.StorageComputeResponse;

public class StorageComputeAPIImpl implements StorageComputeAPI {

    public StorageComputeAPIImpl() { }

    @Override
    public StorageComputeResponse transfer(StorageComputeRequest request) {

        if (request == null) {
            return new StorageComputeResponseIm(
                    false,
                    "Request was null");
        }

        return new StorageComputeResponseIm(
                true,
                "Transfer completed successfully");
    }
}