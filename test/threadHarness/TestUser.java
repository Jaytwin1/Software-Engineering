package threadHarness;

import java.io.File;
import project.api.usercompute.UserComputeAPI;
import project.api.usercompute.UserComputeRequest;
import project.implementation.usercompute.UserComputeRequestIm;
import project.implementation.usercompute.InputSourceIm;
import project.implementation.usercompute.OutputEndIm;

public class TestUser {

	// TODO 3: change the type of this variable to the name you're using for your
	// @NetworkAPI interface; also update the parameter passed to the constructor
	private final UserComputeAPI coordinator;

	public TestUser(UserComputeAPI coordinator) {
		this.coordinator = coordinator;
	}

	public void run(String outputPath) {
		String delimiter = ";";
		String inputPath = "test" + File.separatorChar + "testInputFile.test";

		UserComputeRequest request = new UserComputeRequestIm(
				new InputSourceIm(inputPath),
				new OutputEndIm(outputPath),
				delimiter);

		coordinator.process(request);
	}
}
