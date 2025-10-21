package org.example;

import org.example.commands.Add;
import org.example.commands.Get;
import org.example.commands.ListSnippets;
import org.example.commands.Search;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "snipped", mixinStandardHelpOptions = true, subcommands = {Add.class, ListSnippets.class, Get.class, Search.class})
public class Main implements Runnable {
    public static void main(String[] args) {
        int exit = new CommandLine(new Main()).execute(args);
        System.exit(exit);
    }

    @Override
    public void run() {
        CommandLine.usage(this, System.out);
    }
}