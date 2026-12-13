package project.implementation.storagecompute;

import project.api.storagecompute.DataInput;
import project.api.storagecompute.DataOutput;
import project.api.storagecompute.StorageComputeAPI;
import project.api.storagecompute.StorageComputeRequest;
import project.api.storagecompute.StorageComputeResponse;

public class StorageComputeAPIImpl implements StorageComputeAPI {

    public StorageComputeAPIImpl() {
    }

    @Override
    public StorageComputeResponse transfer(StorageComputeRequest request) {

        if (request == null) {
            return new StorageComputeResponseIm(
                    false,
                    "Request cannot be null");
        }

        if (request.getInput() == null) {
            return new StorageComputeResponseIm(
                    false,
                    "Input cannot be null");
        }

        if (request.getOutput() == null) {
            return new StorageComputeResponseIm(
                    false,
                    "Output cannot be null");
        }

        try {

            int[] data = request.getInput().getData();

            request.getOutput().setData(data);

            return new StorageComputeResponseIm(
                    true,
                    "Transfer successful");

        } 
        catch (Exception e) {
            return new StorageComputeResponseIm(false, e.getMessage());
        }
    }
}