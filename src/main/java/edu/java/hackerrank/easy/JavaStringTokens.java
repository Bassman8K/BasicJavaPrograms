package edu.java.hackerrank.easy;

import java.util.Scanner;

public class JavaStringTokens {
  public void stringTokens() {
    String inputString = "";
    Scanner scanner = new Scanner(System.in);
    inputString = scanner.nextLine();
    scanner.close();
    String[] characters = inputString.split("[ !,?._'@]+^\\\\s+|\\\\s+$");
    System.out.println(characters.length);
    for (String character : characters) {
      System.out.println(character);
    }
  }
}
