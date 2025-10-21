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

    @Parameters(index = "0", description = "nome do snipped")
    private String name;

    @Option(names = {"--text","-t"}, description = "conteúdo do snippet")
    private String text;

    @Option(names = "--tags", split = ",", description = "tags do snipped")
    private List<String> tags;

    private final JsonService jsonService = new JsonService();
    @Override
    public Integer call() {
        if(name==null || name.isBlank()) {
            System.err.println("Não é possivel criar snippet sem nome");
            return 2;
        }
        if(text==null || text.isBlank()) {
            System.err.println("Não é possivel criar snippet sem texto");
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
