package com.market.product.simple;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProductEndpoint {

    @Value("${spring.application.name}")
    private String appName;

//    @RabbitListener(queues = "${message.queue.product}")
    public void receiveMessage(String message){
        log.info("receive OrderId: {}, appName: {}", message, appName);
    }
}
