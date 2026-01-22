package com.paws.game.grpcclient.controller;

import com.paws.game.grpccommon.grpc.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PostConstruct;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client/test")
public class TestController {

    //  标注引用哪个server
    @GrpcClient("grpc-server")
    private GreetServiceGrpc.GreetServiceBlockingStub stub;

    @PostConstruct
    public void init() {
        System.out.println("init，stub：" + stub);
    }

    //  http://127.0.0.1:8081/client/test/test1?name=bb
    @GetMapping("/test1")
    public Object test1(@RequestParam String name) {
        GreetRequest request = GreetRequest.newBuilder().setName(name).build();

        //  自动注入
        GreetResponse greet = stub.greet(request);
        return greet.toString();

        //  手动创建
//        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress("127.0.0.1", 9090).usePlaintext().build();
//        GreetServiceGrpc.GreetServiceBlockingStub stub1 = GreetServiceGrpc.newBlockingStub(managedChannel);
//        GreetResponse greet1 = stub1.greet(request);
//        return greet1.toString();
    }

}
