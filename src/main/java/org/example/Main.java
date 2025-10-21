package org.example;

import org.example.commands.*;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "snipped", mixinStandardHelpOptions = true, subcommands = {Add.class, ListSnippets.class, Get.class, Search.class, Remove.class})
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