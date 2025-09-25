package opps.abstraction;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Executable {
	public static void main(String[] args) throws IOException {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();

		if (!input.matches("[a-zA-Z]+")) {
			System.out.println(input + " is an invalid input");
			return;
		}

		StringBuilder paired = new StringBuilder();

		for (char ch : input.toCharArray()) {
			if (Character.isLowerCase(ch)) {
				paired.append((char) ('a' + ('z' - ch)));
			} else if (Character.isUpperCase(ch)) {
				paired.append((char) ('A' + ('Z' - ch)));

			} else {
				paired.append(ch);
			}
		}

		System.out.println(paired.toString());
	}

};