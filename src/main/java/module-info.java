module hangman {
    requires javafx.controls;
    requires javafx.fxml;

    opens hangman to javafx.fxml;
    opens hangman.controller to javafx.fxml;

    exports hangman;
    exports hangman.model;
    exports hangman.controller;
    exports hangman.provisional;
}