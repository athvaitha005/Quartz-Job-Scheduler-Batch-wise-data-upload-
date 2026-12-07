package org.example.quartzjob_spring.Service;

import org.example.quartzjob_spring.Entity.UserData;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import jakarta.annotation.PostConstruct;

import java.io.InputStream;
import java.io.IOException;
import java.util.List;

@Service
public class JsonReaderService {

    private final JsonMapper jsonMapper;

    private List<UserData> users;

    public JsonReaderService(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    @PostConstruct
    public void readJsonFile() throws IOException {

        ClassPathResource resource =
                new ClassPathResource("users.json");

        InputStream inputStream = resource.getInputStream() ;

            users = jsonMapper.readValue(
                    inputStream,
                    new TypeReference<List<UserData>>() {}
            );

        System.out.println("JSON file read successfully!");

        System.out.println("Total records loaded: " + users.size());

        if (!users.isEmpty()) {
            System.out.println("First record name: " + users.get(0).getName());
        }
    }

    public List<UserData> getUsers() {
        return users;
    }
}
