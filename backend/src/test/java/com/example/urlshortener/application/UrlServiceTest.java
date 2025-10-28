package com.example.urlshortener.application;

import com.example.urlshortener.adapters.outbound.persistence.JpaUrlRepository;
import com.example.urlshortener.domain.model.UrlMapping;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class UrlServiceTest {

    private JpaUrlRepository repository;
    private UrlService service;

    @BeforeEach
    void setUp() {
        repository = mock(JpaUrlRepository.class);
        service = new UrlService(repository);
    }

    @Test
    void should_return_existing_mapping_if_long_url_already_present() {
        UrlMapping existing = new UrlMapping();
        existing.setLongUrl("https://example.org");
        existing.setShortCode("abc123");

        when(repository.findByLongUrl("https://example.org")).thenReturn(Optional.of(existing));

        UrlMapping result = service.createShortUrl("https://example.org");

        verify(repository, never()).save(any());
        assertEquals("abc123", result.getShortCode());
    }

    @Test
    void should_create_new_mapping_when_long_url_not_found() {
        when(repository.findByLongUrl(anyString())).thenReturn(Optional.empty());
        when(repository.findByShortCode(anyString())).thenReturn(Optional.empty());
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        UrlMapping result = service.createShortUrl("https://new.com");

        assertNotNull(result.getShortCode());
        verify(repository).save(any(UrlMapping.class));
    }

    @Test
    void should_resolve_and_increment_hits() {
        UrlMapping mapping = new UrlMapping();
        mapping.setLongUrl("https://example.org");
        mapping.setShortCode("abc123");
        mapping.setHits(0);

        when(repository.findByShortCode("abc123")).thenReturn(Optional.of(mapping));
        when(repository.save(any())).thenReturn(mapping);

        Optional<UrlMapping> result = service.resolveAndIncrement("abc123");

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getHits());
    }

    @Test
    void should_return_empty_if_not_found() {
        when(repository.findByShortCode("notfound")).thenReturn(Optional.empty());
        Optional<UrlMapping> result = service.resolveAndIncrement("notfound");
        assertTrue(result.isEmpty());
    }
}
