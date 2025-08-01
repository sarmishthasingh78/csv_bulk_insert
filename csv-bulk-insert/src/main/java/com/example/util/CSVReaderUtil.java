package com.example.util;

import com.example.entity.User;
import com.opencsv.CSVReader;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReaderUtil {

    public static List<User> readChunk(String fileName, int skip, int limit) {
        List<User> users = new ArrayList<>();
        try {
            InputStream inputStream = Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream(fileName);
            if (inputStream == null) {
                throw new RuntimeException("CSV file not found!");
            }

            try (CSVReader reader = new CSVReader(new InputStreamReader(inputStream))) {
                List<String[]> allRows = reader.readAll();

                for (int i = skip + 1; i < Math.min(skip + limit + 1, allRows.size()); i++) {
                    String[] row = allRows.get(i); // Skipping header
                    users.add(User.builder()
                            .name(row[0])
                            .email(row[1])
                            .age(Integer.parseInt(row[2]))
                            .build());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }
}