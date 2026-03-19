package az.bank.kafka;

import az.bank.dto.kafkaDto.OrderEventDto;
import az.bank.dto.kafkaDto.PaymentEventDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String ORDER_EVENTS_TOPIC = "orderEventsTopic";
    private static final String PAYMENT_EVENTS_TOPIC = "paymentEventsTopic";

    public void sendOrder(OrderEventDto dto) {
        kafkaTemplate.send(ORDER_EVENTS_TOPIC, dto);
        log.info("Message with orderEventDto {} sent", dto);
    }

    public void sendPayment(PaymentEventDto dto) {
        kafkaTemplate.send(PAYMENT_EVENTS_TOPIC, dto);
    }
}
