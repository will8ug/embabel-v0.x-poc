package io.will.embabelpoc;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.shell.command.annotation.Command;
import org.springframework.shell.command.annotation.EnableCommand;
import org.springframework.shell.command.annotation.Option;

@SpringBootApplication
@Command
@EnableCommand(EmbabelPocApplication.class)
public class EmbabelPocApplication {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(EmbabelPocApplication.class, args);
    }

    @Command(command = {"hi"}, description = "Say hi to a given name", group = "Greetings")
    public void sayHi(
            @Option(shortNames = {'n'},
                    longNames = {"name"},
                    defaultValue = "World",
                    description = "the name of the person to greet")
            String name
    ) {
        System.out.println("Hi, " + name + "!");
    }
}
