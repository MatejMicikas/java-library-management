package com.example.library.app;

import com.example.library.service.LibraryService;
import com.example.library.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        LibraryService libraryService = new LibraryService();
        ConsoleUI consoleUI = new ConsoleUI(libraryService);
        consoleUI.start();
    }
}
