package az.bank.controller;

import az.bank.dto.kafkaDto.OrderEventDto;
import az.bank.dto.kafkaDto.PaymentEventDto;
import az.bank.kafka.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer")
@RequiredArgsConstructor
public class KafkaProducerController {
    private final KafkaProducerService service;

    @PostMapping("/order")
    public void sendOrder(@RequestBody OrderEventDto dto) {
        service.sendOrder(dto);
    }

    @PostMapping("/payment")
    public void sendPayment(@RequestBody PaymentEventDto dto) {
        service.sendPayment(dto);
    }
}
