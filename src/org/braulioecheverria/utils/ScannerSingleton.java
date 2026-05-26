package org.braulioecheverria.utils;

import java.util.Scanner;

public class ScannerSingleton {
    private static ScannerSingleton instance;
    private final Scanner scanner;

    private ScannerSingleton() {
        this.scanner = new Scanner(System.in);
    }

    public static synchronized ScannerSingleton getInstance() {
        if (instance == null) {
            instance = new ScannerSingleton();
        }
        return instance;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
