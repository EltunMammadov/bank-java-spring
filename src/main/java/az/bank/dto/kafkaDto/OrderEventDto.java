package az.bank.dto.kafkaDto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderEventDto {
    Long orderId;
    String orderStatus;
    String customerName;
    BigDecimal amount;
}
