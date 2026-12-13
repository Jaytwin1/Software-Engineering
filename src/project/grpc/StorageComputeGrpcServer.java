package project.grpc.storage;

import java.io.IOException;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class StorageComputeGrpcServer {

    private Server server;

    public void start() throws IOException {

        server = ServerBuilder
                .forPort(50052)
                .addService(
                        new StorageComputeGrpcService())
                .build()
                .start();
    }

    public void stop() {

        if (server != null) {
            server.shutdown();
        }
    }
}