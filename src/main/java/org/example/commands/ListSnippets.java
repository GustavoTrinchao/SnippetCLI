package org.example.commands;


import org.example.models.Snippet;
import org.example.services.JsonService;
import picocli.CommandLine.Option;
import picocli.CommandLine.Command;

import java.util.List;
import java.util.concurrent.Callable;

@Command(name = "list", description = "lista os snippets")
public class ListSnippets implements Callable<Integer> {

    @Option(names = "--tag", description = "tags do snipped")
    private String tag;

    private final JsonService jsonService = new JsonService();
    @Override
    public Integer call() {
        List<Snippet> snippets;
        try {
            snippets = jsonService.list();
        } catch (Exception e) {
            System.err.println("Error: "+ e.getMessage());
            return 1;
        }
        int j = 1;
        for(int i = 0; i<snippets.size(); i++){
            Snippet snippet = snippets.get(i);
            String tags = tagsToString(snippet.getTags());
            if(tag==null || tag.isBlank() || tags.contains(tag)){
                System.out.printf("%d. %s [tags:%s]\n", j, snippet.getName(), tags);
                j++;
            }
        }
        if(j==1){
            System.out.println("Nenhum Snippet encontrado");
        }
        return 0;
    }

    public String tagsToString(List<String> tags){
        String result = "";
        if(tags==null){
            return result;
        }
        if(!tags.isEmpty()){
            result+=" "+ tags.get(0);
        }
        for (int i = 1;i< tags.size();i++){
            result += ", "+tags.get(i);
        }
        return result;
    }
}
