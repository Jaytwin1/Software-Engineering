package project.implementation.compute;

import java.util.ArrayList;
import java.util.List;

import project.api.compute.ComputeEngineAPI;
import project.api.compute.ComputeInput;
import project.api.compute.ComputeJobRequest;
import project.api.compute.ComputeJobResponse;
import project.api.compute.ComputeOutput;
import project.api.storagecompute.StorageComputeAPI;

public class ComputeEngineAPIImpl implements ComputeEngineAPI {

    private final StorageComputeAPI storageComputeAPI;

    public ComputeEngineAPIImpl(StorageComputeAPI storageComputeAPI) {
        this.storageComputeAPI = storageComputeAPI;
    }

    @Override
    public ComputeJobResponse compute(ComputeJobRequest request) {

        ComputeInput input = request.getInput();
        int[] inputData = input.getData();

        List<Integer> factorResults = new ArrayList<>();

        for (int number : inputData) {
            addFactors(number, factorResults);
        }

        int[] outputData = convertToArray(factorResults);

        ComputeOutput output = new ComputeOutputIm();
        output.setData(outputData);

        return new ComputeJobResponseIm(
                output,
                true,
                "Factors calculated successfully");
    }

    private void addFactors(int number, List<Integer> factorResults) {

        int positiveNumber = Math.abs(number);

        for (int i = 1; i <= positiveNumber; i++) {
            if (number % i == 0) {
                factorResults.add(i);
            }
        }
    }

    private int[] convertToArray(List<Integer> factorResults) {

        int[] result = new int[factorResults.size()];

        for (int i = 0; i < factorResults.size(); i++) {
            result[i] = factorResults.get(i);
        }

        return result;
    }
}