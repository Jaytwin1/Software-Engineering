import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import project.api.usercompute.UserComputeAPI;
import project.api.usercompute.UserComputeRequest;
import project.api.usercompute.UserComputeResponse;
import project.implementation.usercompute.UserComputeAPIImpl;
import project.implementation.usercompute.UserComputeRequestIm;
import project.implementation.usercompute.UserComputeResponseIm;
import project.implementation.usercompute.InputSourceIm;
import project.implementation.usercompute.OutputEndIm;
public class ExceptionHandlingTest {

    @Test
    void badFileReturnsErrorResponse() {

        UserComputeAPIImpl api =
                new UserComputeAPIImpl();

        UserComputeRequest request =
                new UserComputeRequestIm(
                        new InputSourceIm("doesNotExist.txt"),
                        new OutputEndIm("output.txt"),
                        ",");

        UserComputeResponse response =
                api.process(request);

        assertFalse(response.isSuccess());
        assertNotNull(response.getMessage());
    }
}