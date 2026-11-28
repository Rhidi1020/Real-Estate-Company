package com.example.realestatecompany.anho.controller;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class FeedbackSubmissionController {
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private TextField feedbackIdField;
    @javafx.fxml.FXML
    private TextField ratingField;
    @javafx.fxml.FXML
    private TextArea commentsTextArea;

    @javafx.fxml.FXML
    public void clearButton() {
    }

    @javafx.fxml.FXML
    public void submitFeedbackButton() {
    }
}
