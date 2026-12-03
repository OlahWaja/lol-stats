package com.sloth.lol_stats.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpClientErrorException.class)
    public ModelAndView handleRiotClientError(HttpClientErrorException e) {
        int code = e.getStatusCode().value();

        if (code == 404 || code == 400) {
            log.info("Player not found: {}", e.getMessage());
            return page(HttpStatus.NOT_FOUND, "Player not found",
                    "Check the name, tag and region.");
        }

        if (code == 429) {
            log.warn("Riot rate limit hit");
            HttpHeaders headers = e.getResponseHeaders();
            String wait = headers == null ? null : headers.getFirst("Retry-After");
            String message = wait == null
                    ? "Wait a minute and try again."
                    : "Try again in " + wait + " seconds.";
            return page(HttpStatus.TOO_MANY_REQUESTS, "Too many requests", message);
        }

        if (code == 401 || code == 403) {
            log.error("Riot rejected the API key (expired or wrong?): {}", e.getMessage());
            return page(HttpStatus.SERVICE_UNAVAILABLE, "Data is unavailable right now",
                    "The site can't reach Riot's data at the moment. Try again later.");
        }

        log.error("Unexpected Riot error", e);
        return page(HttpStatus.BAD_GATEWAY, "Something went wrong",
                "Riot returned an unexpected answer. Try again in a moment.");
    }

    @ExceptionHandler({HttpServerErrorException.class, ResourceAccessException.class})
    public ModelAndView handleRiotDown(Exception e) {
        log.error("Could not reach Riot", e);
        return page(HttpStatus.BAD_GATEWAY, "Riot isn't responding",
                "Riot's servers didn't answer. Try again in a moment.");
    }

    private ModelAndView page(HttpStatus status, String title, String message) {
        ModelAndView mav = new ModelAndView("error");
        mav.setStatus(status);
        mav.addObject("title", title);
        mav.addObject("message", message);
        return mav;
    }
}