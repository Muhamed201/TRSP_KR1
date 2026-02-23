package com.example.kr1;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HtmlController {

    @GetMapping("/index")
    public ResponseEntity<String> getHtml() {
        String htmlContent = "<!DOCTYPE html>" +
                "<html lang='ru'>" +
                "<head><meta charset='UTF-8'><title>Пример простой страницы html</title></head>" +
                "<body>" +
                "<h1>Я ОБОЖАЮ ВСТАВАТЬ К ПЕРВОЙ ПАРЕ :)</h1>" +
                "</body>" +
                "</html>";

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(htmlContent);
    }
}