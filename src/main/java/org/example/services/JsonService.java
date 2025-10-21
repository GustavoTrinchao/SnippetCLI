package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.models.Snippet;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class JsonService {

    private ObjectMapper conversor = new ObjectMapper().registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);;
    private final String FILE_PATH = "/home/trinchao/self_projects/SnippetCLI/data/snippets.json";

    public void add(Snippet snippet) throws Exception {
        Path jsonFilePath = Paths.get(FILE_PATH);
        Files.createDirectories(jsonFilePath.getParent());
        System.out.println(jsonFilePath);
        List<Snippet> snippets;

        if(!Files.exists(jsonFilePath)){
            snippets = new ArrayList<>();
        }
        else{
            snippets = conversor.readValue(jsonFilePath.toFile(), new TypeReference<>(){});
        }
        snippets.add(snippet);
        conversor.writerWithDefaultPrettyPrinter().writeValue(jsonFilePath.toFile(), snippets);
    }
}
