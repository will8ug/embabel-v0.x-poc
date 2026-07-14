package io.will.embabelpoc.command;

import com.embabel.agent.api.common.Ai;
import com.embabel.common.ai.model.LlmOptions;
import org.springframework.shell.command.annotation.Command;
import org.springframework.shell.command.annotation.Option;
import org.springframework.stereotype.Component;

@Component
@Command
public record Joker(Ai ai) {
    @Command(command = "free-joke", description = "Tell a freestyle joke", group = "Jokes")
    public String tellJokeAbout(
            @Option(shortNames = {'t'}, longNames = {"topic"}, defaultValue = "cat",
                    description = "the topic of the joke to tell")
            String topic
    ) {
        return ai.withDefaultLlm()
                .generateText("Tell me a joke about " + topic);
    }

    @Command(command = "joke", description = "Tell a formulized joke", group = "Jokes")
    public Joke createJokeObjectAbout(
            @Option(defaultValue = "cat", description = "the first topic of the joke to tell")
            String topic1,
            @Option(defaultValue = "dog", description = "the second topic of the joke to tell")
            String topic2,
            @Option(defaultValue = "cat", description = "the voice of the joke")
            String voice
    ) {
        return ai
                .withLlm(LlmOptions.withModel("deepseek-v4-flash").withTemperature(.8))
                .createObject("""
                                Tell me a joke about %s and %s.
                                The voice of the joke should be %s.
                                The joke should have a leadup and a punchline.
                                """.formatted(topic1, topic2, voice),
                        Joke.class);
    }

    public record Joke(String leadup, String punchline) {}
}
