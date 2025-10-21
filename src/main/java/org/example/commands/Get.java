package org.example.commands;

import org.example.models.Snippet;
import org.example.services.JsonService;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;

@Command(name = "get", description = "lê um snippet")
public class Get implements Callable<Integer> {

    @Parameters(index = "0", description = "nome do snippet")
    private String name;

    private final JsonService jsonService = new JsonService();

    @Override
    public Integer call() throws Exception {
        List<Snippet> snippets;
        if(name==null || name.isBlank()){
            System.err.println("É necessário passar o nome do snippet");
            return 2;
        }
        try {
            snippets = jsonService.list();
        } catch (Exception e) {
            System.err.println("Error: "+ e.getMessage());
            return 1;
        }
        Optional<Snippet> snippetResult = snippets.stream()
                .filter(snippet->name.equals(snippet.getName()))
                .findFirst();
        snippetResult.ifPresentOrElse(
                snippet -> System.out.println(snippet.getText()),
                () -> System.out.println("snippet não encontrado")
        );
        return 0;
    }
}
