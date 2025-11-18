package com.market.order.delivery;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeliveryOrderService {

    private final RabbitTemplate rabbitTemplate;

    @Value("${message.queue.product}")
    private String productQueue;

    private Map<UUID, Order> orderStore = new HashMap<UUID, Order>();

    public Order createOrder(OrderRequestDto request) {
        Order order = request.toOrder();
        orderStore.put(order.getOrderId(), order);

        DeliveryMessage deliveryMsg = request.toDeliveryMessage(order.getOrderId());

        rabbitTemplate.convertAndSend(productQueue, deliveryMsg);

        return order;
    }

    public Order getOrder(UUID orderId) {
        return orderStore.get(orderId);
    }

    public void rollbackOrder(DeliveryMessage deliveryMessage) {
        Order order = orderStore.get(deliveryMessage.getOrderId());
        order.cancelOrder(deliveryMessage.getErrorType());
    }
}
