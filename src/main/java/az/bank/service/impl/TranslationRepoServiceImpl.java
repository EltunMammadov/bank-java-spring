package az.bank.service.impl;

import az.bank.service.TranslationRepoService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class TranslationRepoServiceImpl implements TranslationRepoService {
    private final MessageSource messageSource;
    @Override
    public Optional<String> findByKey(String key, Locale lang, Object... arguments) {
        try {
            var res = messageSource.getMessage(key, arguments, lang);
            return Optional.of(res);
        } catch (NoSuchMessageException ex) {
            return Optional.empty();
        }
    }
}
