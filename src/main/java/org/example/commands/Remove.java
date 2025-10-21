package org.example.commands;

import org.example.models.Snippet;
import org.example.services.JsonService;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;

@Command(name = "remove", description = "remove um snippet")
public class Remove implements Callable<Integer> {

    @Parameters(index = "0", description = "nome do snipped")
    private String name;

    private final JsonService jsonService = new JsonService();
    @Override
    public Integer call() {
        List<Snippet> snippets;
        if(name==null || name.isBlank()) {
            System.err.println("Não é possivel remover snippet sem nome");
            return 2;
        }
        try {
            snippets = jsonService.list();
        } catch (Exception e) {
            System.err.println("Error: "+ e.getMessage());
            return 1;
        }
        snippets.removeIf(snippet -> name.equals(snippet.getName()));
        try{
            jsonService.save(snippets);
        } catch (Exception e) {
            System.out.println("Error: "+ e.getMessage());
        }

        return 0;
    }
}
