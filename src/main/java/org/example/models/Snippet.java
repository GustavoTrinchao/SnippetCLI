package org.example.models;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Data
public class Snippet {
    private String text;
    private LocalDateTime time;
    private String name;
    private List<String> tags;

    public Snippet() {}

    public Snippet(String name, String text){
        this.name = name;
        this.text = text;
        this.time = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));

    }
}
