package io.will.embabelpoc;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.shell.command.annotation.CommandScan;

@SpringBootApplication
@CommandScan(value = "io.will.embabelpoc.command")
public class EmbabelPocApplication {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(EmbabelPocApplication.class, args);
    }
}
