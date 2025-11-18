package com.market.payment.delivery;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentEndPoint {

    private final DeliveryPaymentService paymentService;

    @RabbitListener(queues = "${message.queue.payment}")
    public void receiveMessage(DeliveryMessage deliveryMessage) {

        paymentService.createPayment(deliveryMessage);

        log.info("PAYMENT MESSAGE: {}", deliveryMessage);
    }

}
