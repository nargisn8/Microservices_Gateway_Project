package com.microservices.gateway.profileservice.util;

import org.apache.tika.Tika;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.IOException;

@Component
public class FileUtils {

    private final Tika tika = new Tika();

    public String parsePdfToText(String filePath) {
        try {
            File file = new File(filePath);
            return tika.parseToString(file);
        } catch (Exception e) {
            return "Sənəd oxunarkən xəta baş verdi: " + e.getMessage();
        }
    }
}