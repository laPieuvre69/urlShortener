package com.example.urlshortener.application;

import com.example.urlshortener.adapters.outbound.persistence.JpaUrlRepository;
import com.example.urlshortener.domain.model.UrlMapping;
import com.example.urlshortener.domain.service.ShortCodeGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UrlService {
    private final JpaUrlRepository repository;
    private final ShortCodeGenerator generator = new ShortCodeGenerator();
    private final int codeLength = 6;

    public UrlService(JpaUrlRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public UrlMapping createShortUrl(String longUrl){
        Optional<UrlMapping> existing = repository.findByLongUrl(longUrl);
        if(existing.isPresent()) return existing.get();

        String code;
        int attempts = 0;
        do {
            if(++attempts > 20) throw new IllegalStateException("Unable to generate unique short code");
            code = generator.generate(codeLength);
        } while(repository.findByShortCode(code).isPresent());

        UrlMapping mapping = new UrlMapping();
        mapping.setLongUrl(longUrl);
        mapping.setShortCode(code);
        return repository.save(mapping);
    }

    @Transactional
    public Optional<UrlMapping> resolveAndIncrement(String shortCode){
        Optional<UrlMapping> opt = repository.findByShortCode(shortCode);
        opt.ifPresent(m -> {
            m.incrementHits();
            repository.save(m);
        });
        return opt;
    }
}
