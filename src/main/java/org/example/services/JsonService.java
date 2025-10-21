package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.models.Snippet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class JsonService {

    private ObjectMapper conversor = new ObjectMapper().registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);;
    private final String FILE_PATH = "/home/trinchao/self_projects/SnippetCLI/data/snippets.json";

    public void add(Snippet snippet) throws Exception {
        Path jsonFilePath = Paths.get(FILE_PATH);
        List<Snippet> snippets = getSnippets(jsonFilePath);
        snippets.add(snippet);
        conversor.writerWithDefaultPrettyPrinter().writeValue(jsonFilePath.toFile(), snippets);
    }
    public List<Snippet> list() throws Exception {
        Path jsonFilePath = Paths.get(FILE_PATH);
        return getSnippets(jsonFilePath);
    }
    public List<Snippet> getSnippets(Path jsonFilePath) throws Exception {
        if(Files.exists(jsonFilePath) && Files.size(jsonFilePath)>0) {
            return conversor.readValue(jsonFilePath.toFile(), new TypeReference<>(){});
        }
        if(!Files.exists(jsonFilePath)){
            Files.createDirectories(jsonFilePath.getParent());
        }
        return new ArrayList<>();
    }
    public void save(List<Snippet> snippets) throws IOException {
        Path jsonFilePath = Paths.get(FILE_PATH);
        conversor.writerWithDefaultPrettyPrinter().writeValue(jsonFilePath.toFile(), snippets);
    }

}
