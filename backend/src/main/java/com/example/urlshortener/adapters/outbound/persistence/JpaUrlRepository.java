package com.example.urlshortener.adapters.outbound.persistence;

import com.example.urlshortener.domain.model.UrlMapping;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaUrlRepository {
    private final SpringUrlRepo repo;
    public JpaUrlRepository(SpringUrlRepo repo) { this.repo = repo; }

    public UrlMapping save(UrlMapping mapping){ return repo.save(mapping); }
    public Optional<UrlMapping> findByShortCode(String code){ return repo.findByShortCode(code); }
    public Optional<UrlMapping> findByLongUrl(String longUrl){ return repo.findByLongUrl(longUrl); }
}
