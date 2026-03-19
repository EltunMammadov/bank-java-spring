package az.bank.service;

import java.util.Locale;
import java.util.Optional;

public interface TranslationRepoService {
//    Optional<String> findByKey(String key, Object... arguments);
    Optional<String> findByKey(String key, Locale lang, Object... arguments);

//    Optional<String> findByKey(String key, Locale.Language lang, Object... arguments);
}
