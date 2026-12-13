package project.grpc;
import io.grpc.Server;
import io.grpc.ServerBuilder;   
import java.io.IOException;
public class UserComputeGrpcServer {

    private Server server;

    public void start() throws IOException {

        server = ServerBuilder
                .forPort(50051)
                .addService(
                        new UserComputeGrpcService())
                .build()
                .start();
    }

    public void stop() {

        if (server != null) {
            server.shutdown();
        }
    }
}