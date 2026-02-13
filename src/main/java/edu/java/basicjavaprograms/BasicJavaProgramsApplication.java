package edu.java.basicjavaprograms;

import edu.java.runnable.Runner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BasicJavaProgramsApplication {

  public static void main(String[] args) {
    SpringApplication.run(BasicJavaProgramsApplication.class, args);
    Runner runner = new Runner();
    runner.run();
  }

}
