package io.will.embabelpoc.command;

import com.embabel.agent.api.common.Ai;
import org.springframework.shell.command.annotation.Command;
import org.springframework.shell.command.annotation.Option;
import org.springframework.stereotype.Component;

@Component
@Command
public record Joker(Ai ai) {
    @Command(command = "free-joke", description = "Tell a freestyle joke", group = "Jokes")
    public String tellJokeAbout(
            @Option(shortNames = {'t'},
                    longNames = {"topic"},
                    defaultValue = "cat",
                    description = "the topic of the joke to tell")
            String topic
    ) {
        return ai.withDefaultLlm()
                .generateText("Tell me a joke about " + topic);
    }
}
