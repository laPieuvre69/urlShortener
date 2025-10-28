package com.example.urlshortener.adapters.inbound.rest;

import com.example.urlshortener.application.UrlService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Controller
public class RedirectController {
    private final UrlService service;
    public RedirectController(UrlService service){ this.service = service; }

    @GetMapping("/{code}")
    public void redirect(@PathVariable("code") String code, HttpServletResponse response) throws IOException {
        service.resolveAndIncrement(code).ifPresentOrElse(
                m -> {
                    try { response.sendRedirect(m.getLongUrl()); } catch (IOException e) { throw new RuntimeException(e); }
                },
                () -> {
                    try { response.sendError(HttpServletResponse.SC_NOT_FOUND); } catch (IOException e) { throw new RuntimeException(e); }
                }
        );
    }
}
