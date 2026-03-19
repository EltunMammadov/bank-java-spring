package az.bank.kafka;

import az.bank.dto.kafkaDto.OrderEventDto;
import az.bank.dto.kafkaDto.PaymentEventDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaListenerService {

    @KafkaListener(topics = "orderEvents")
    public void listenOrder(ConsumerRecord<String, OrderEventDto> orderEventRecord) {
        log.info("Received message: key -{},value - {}", orderEventRecord.key(), orderEventRecord.value());
    }

    @KafkaListener(topics = "paymentEvents")
    public void listenPayment(ConsumerRecord<String, PaymentEventDto> paymentEventRecord) {
        log.info("Received message: key -{},value - {}", paymentEventRecord.key(), paymentEventRecord.value());
    }
}
