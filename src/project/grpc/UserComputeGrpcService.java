package project.grpc;
import io.grpc.stub.StreamObserver;
import project.api.usercompute.UserComputeAPI;
import project.implementation.usercompute.UserComputeAPIImpl;
import project.implementation.usercompute.UserComputeRequestIm;
import project.implementation.usercompute.InputSourceIm;
import project.implementation.usercompute.OutputEndIm;
import usercompute.UserComputeServiceGrpc;
import usercompute.UserCompute;

public class UserComputeGrpcService
        extends UserComputeServiceGrpc.
                UserComputeServiceImplBase {

    private final UserComputeAPI api =
            new UserComputeAPIImpl();

    @Override
    public void process(
        UserCompute.UserComputeRequest request,
        StreamObserver<UserCompute.UserComputeResponse> responseObserver) {

        try {

            project.api.usercompute.UserComputeRequest internal =
                    new UserComputeRequestIm(
                            new InputSourceIm(
                                    request.getInputPath()),
                            new OutputEndIm(
                                    request.getOutputPath()),
                            request.getDelimiter());

            project.api.usercompute.UserComputeResponse result =
                    api.process(internal);

            UserCompute.UserComputeResponse response =
                    UserCompute.UserComputeResponse
                            .newBuilder()
                            .setSuccess(result.isSuccess())
                            .setMessage(result.getMessage())
                            .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {

            UserCompute.UserComputeResponse response =
                    UserCompute.UserComputeResponse
                            .newBuilder()
                            .setSuccess(false)
                            .setMessage(e.getMessage())
                            .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }
    }
}