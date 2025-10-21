package org.example.commands;

import org.example.models.Snippet;
import org.example.services.JsonService;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.List;
import java.util.concurrent.Callable;

@Command(name = "add", description = "Adiciona um snippet")
public class Add implements Callable<Integer> {

    @Parameters(index = "0", description = "Conteúdo do snippet")
    private String text;

    @Option(names = {"--name","-n"}, description = "nome do snipped")
    private String name;

    @Option(names = "--tags", split = ",", description = "tags do snipped")
    private List<String> tags;

    private final JsonService jsonService = new JsonService();
    @Override
    public Integer call() {
        if(text==null || text.isBlank()) {
            return 2;
        }
        Snippet snippet = new Snippet(name, text, tags);
        try {
            jsonService.add(snippet);
            return 0;
        } catch (Exception e) {
            System.err.println("Error: "+ e.getMessage());
            return 1;
        }
    }
}
