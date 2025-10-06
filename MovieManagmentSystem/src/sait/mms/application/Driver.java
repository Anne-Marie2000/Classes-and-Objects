package sait.mms.application;

import sait.mms.manager.MovieManager;
import java.util.Scanner;

public class Driver {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieManager manager = new MovieManager(scanner);
        manager.displayMenu();
        scanner.close();
    }
}

