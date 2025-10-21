package org.example.commands;

import org.example.models.Snippet;
import org.example.services.JsonService;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.List;
import java.util.concurrent.Callable;

@Command(name = "search", description = "procura um snippet")
public class Search implements Callable<Integer> {
    @Option(names = {"--query", "-q"}, description = "procura nos textos dos snippets")
    private String query;

    private final JsonService jsonService = new JsonService();
    @Override
    public Integer call() {
        List<Snippet> snippets;
        if(query==null || query.isBlank()){
            System.err.println("É necessário passar o que buscar nos snippets");
            return 2;
        }
        try {
            snippets = jsonService.list();
        } catch (Exception e) {
            System.err.println("Error: "+ e.getMessage());
            return 1;
        }
        List<Snippet> snippetResult = snippets.stream()
                .filter(snippet->snippet.getText().contains(query))
                .toList();
        if(snippetResult.isEmpty()){
            System.err.println("Nenhum snippet encontrado");
            return 0;
        }
        Snippet snippet;
        if(snippetResult.size()==1){
            snippet = snippetResult.get(0);
            System.out.printf("Name: %s \nText: %s\n",snippet.getName(), snippet.getText());
            return 0;
        }
        for(int i=0;i<snippetResult.size();i++){
            snippet = snippetResult.get(i);
            System.out.printf("%d. Name: %s \n   Text: %s\n\n",i+1,snippet.getName(), snippet.getText());
        }
        return 0;
    }
}
