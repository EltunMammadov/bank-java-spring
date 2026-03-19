package az.bank.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.HashMap;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ErrorResponseDTO {
    int status;
    String code;
    String message;
    String detail;
    String timestamp;
    String path;
    @JsonProperty("requested_lang")
    String requestedLang;
    @Builder.Default
    Map<String, Object> data = new HashMap<>();

}
