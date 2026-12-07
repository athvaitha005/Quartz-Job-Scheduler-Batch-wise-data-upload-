package org.example.quartzjob_spring.Service;

import org.example.quartzjob_spring.Entity.UserData;
import org.example.quartzjob_spring.Repository.UserDataRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BatchUploadService {

    private final JsonReaderService jsonReaderService;
    private final UserDataRepository userDataRepository;

    private int currentIndex = 0;

    private boolean completionPrinted = false;

    private static final int BATCH_SIZE = 10;

    public BatchUploadService(
            JsonReaderService jsonReaderService,
            UserDataRepository userDataRepository) {

        this.jsonReaderService = jsonReaderService;
        this.userDataRepository = userDataRepository;
    }

    public void uploadNextBatch() {

        if (completionPrinted) {
            return;
        }

        List<UserData> users = jsonReaderService.getUsers();

        if (currentIndex >= users.size()) {
            System.out.println("SUCCESS: All " + users.size()
                    + " records have been uploaded!");
            completionPrinted = true;
            return;
        }
//calculate batch numbers(boudnaries)
        int start = currentIndex;
        int end = Math.min(start + BATCH_SIZE, users.size());

        List<UserData> batch = users.subList(start, end);

        userDataRepository.saveAll(batch);

        currentIndex = end;

        System.out.println("Batch uploaded successfully! Records "
                + (start + 1) + " to " + end);

        System.out.println("Total uploaded so far: " + currentIndex);

        if (currentIndex >= users.size()) {
            System.out.println("SUCCESS: All " + users.size()
                    + " records have been uploaded!");
            completionPrinted = true;
        }
    }
}