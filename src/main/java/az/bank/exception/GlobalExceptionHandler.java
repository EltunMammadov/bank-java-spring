package az.bank.exception;

import az.bank.service.TranslationRepoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import java.time.OffsetDateTime;
import java.util.Locale;

import static org.springframework.http.HttpHeaders.ACCEPT_LANGUAGE;

@RestControllerAdvice
@Slf4j
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final TranslationRepoService translationRepoService;
    @ExceptionHandler(CustomerNotFoundException.class)
    public final ResponseEntity<ErrorResponseDTO> handle(CustomerNotFoundException ex, WebRequest request) {
        log.error("Customer not fount with: {}");
        final ErrorResponseDTO response = ErrorResponseDTO.builder()
                .message("Not found. ")
                .detail("Customer with id {} not found")
                .code("BANK-ERROR-001")
                .status(404)
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .timestamp(OffsetDateTime.now().toString())
                .build();
        return ResponseEntity.status(404).body(response);
    }

    @ExceptionHandler(BadRequestException.class)
    public final ResponseEntity<ErrorResponseDTO> handle(BadRequestException ex,WebRequest request) {
        var language = getLanguage(request.getHeader(ACCEPT_LANGUAGE));
        log.error("Bad request");
        final ErrorResponseDTO response = ErrorResponseDTO.builder()
                .message(translationRepoService.findByKey(ex.getCode(),new Locale(language),ex.getArguments()).get())
                .detail(translationRepoService.findByKey(ex.getCode().concat("_DETAILS"),new Locale(language),ex.getArguments()).get())
                .code(ex.getCode())
                .status(ex.getStatus())
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .timestamp(OffsetDateTime.now().toString())
                .build();
        return ResponseEntity.status(ex.getStatus()).body(response);
    }

    private String getLanguage(String langHeader) {
        return ObjectUtils.isEmpty(langHeader) ? "az" : langHeader;
    }
}
