package com.example.userServices;

import com.example.entity.User;
import com.example.userRepository.UserRepository;
import com.example.util.CSVReaderUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
public List<String> processCSV(String fileName, int chunkSize, int totalRecords) {
    List<String> logs = Collections.synchronizedList(new ArrayList<>());
    int numThreads = totalRecords / chunkSize;

    ExecutorService executor = Executors.newFixedThreadPool(5);
    CountDownLatch latch = new CountDownLatch(numThreads);

    for (int i = 0; i < numThreads; i++) {
        final int skip = i * chunkSize;
        executor.execute(() -> {
            List<User> users = CSVReaderUtil.readChunk(fileName, skip, chunkSize);
            userRepository.saveAll(users);
            String msg = " Inserted chunk of size: " + users.size();
            System.out.println(msg);
            logs.add(msg);
            latch.countDown();
        });
    }

    try {
        latch.await();
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        logs.add(" Error during processing");
    }

    executor.shutdown();
    logs.add("All chunks processed.");
    return logs;
}


}
