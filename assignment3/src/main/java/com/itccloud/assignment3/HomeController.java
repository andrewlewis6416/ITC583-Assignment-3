package com.itccloud.assignment3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        String serverTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Spring Boot Assignment</title>
                </head>
                <body>
                    <h1>Andrew Lewis</h1>
                    <p><strong>Major:</strong> IT Cybersecurity</p>
                    <p><strong>Server Local Time:</strong> %s</p>
                </body>
                </html>
                """.formatted(serverTime);
    }
}