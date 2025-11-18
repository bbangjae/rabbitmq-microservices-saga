package com.market.payment.delivery;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeliveryPaymentService {

    private final RabbitTemplate rabbitTemplate;

    @Value("${message.queue.err.product}")
    private String productErrQueue;

    public void createPayment(DeliveryMessage deliveryMessage) {
        Payment payment = Payment.builder()
            .paymentId(UUID.randomUUID())
            .userId(deliveryMessage.getUserId())
            .payAmount(deliveryMessage.getPayAmount())
            .payStatus("SUCCESS")
            .build();

        if(deliveryMessage.getPayAmount() >= 10000) {
            log.error("금액 초과 {}", deliveryMessage.getPayAmount());
            deliveryMessage.setErrorType("금액 초과");
            this.rollbackPayment(deliveryMessage);
        }
    }

    public void rollbackPayment(DeliveryMessage deliveryMessage) {
        log.info("PAYMENT ROLLBACK");

        rabbitTemplate.convertAndSend(productErrQueue, deliveryMessage);
    }

}
