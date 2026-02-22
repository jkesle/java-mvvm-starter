package com.jkesle.javafx.views;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import com.jkesle.javafx.mvvm.CommandBinder;
import com.jkesle.javafx.viewmodels.SecondaryViewModel;

public class SecondaryView {
    @FXML private Button secondaryButton;
    @FXML private Label secondaryLabel;

    private SecondaryViewModel viewModel = new SecondaryViewModel();

    @FXML
    public void initialize() {
        CommandBinder.bind(secondaryButton, viewModel.switchToPrimaryCommand());
        secondaryButton.textProperty().bind(viewModel.secondaryButtonTextProperty());
        secondaryLabel.textProperty().bind(viewModel.titleProperty());
    }
}