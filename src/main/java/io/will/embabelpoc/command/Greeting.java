package io.will.embabelpoc.command;

import org.springframework.shell.command.annotation.Command;
import org.springframework.shell.command.annotation.Option;
import org.springframework.stereotype.Component;

@Component
@Command
public record Greeting() {
    @Command(command = {"hi"}, description = "Say hi to a given name", group = "Greetings")
    public void sayHi(
            @Option(shortNames = {'n'},
                    longNames = {"name"},
                    defaultValue = "Embabel",
                    description = "the name of the person to greet")
            String name
    ) {
        System.out.println("Hi, " + name + "!");
    }
}
