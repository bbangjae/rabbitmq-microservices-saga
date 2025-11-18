package com.market.product.delivery;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DeliveryProductEndpoint {

    private final DeliveryProductService productService;

    @RabbitListener(queues = "${message.queue.product}")
    public void receiveMessage(DeliveryMessage deliveryMessage) {

        productService.reduceProductAmount(deliveryMessage);
        log.info("Received product message: {}", deliveryMessage.toString());
    }

    @RabbitListener(queues = "${message.queue.err.product}")
    public void receiveError(DeliveryMessage deliveryMessage) {

        log.info("ERROR");
        productService.rollbackProduct(deliveryMessage);
    }
}
