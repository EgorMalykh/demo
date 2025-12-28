package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.nio.file.*;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;


public class DemoApplication {

	public static void main(String[] args) throws IOException {
		Path startingDir = Path.of("C:/WorkBots/Hockey");

		try (Stream<Path> entries = Files.walk(startingDir)) {
			entries.filter(e -> e.toString().endsWith("xml")).forEach(System.out::println);
		}

//		PrintFiles pf = new PrintFiles();
//		Files.walkFileTree(startingDir, pf);

	}
}
