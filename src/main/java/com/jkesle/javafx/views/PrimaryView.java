package com.jkesle.javafx.views;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import com.jkesle.javafx.mvvm.CommandBinder;
import com.jkesle.javafx.viewmodels.PrimaryViewModel;

public class PrimaryView {
    @FXML private Button primaryButton;
    @FXML private Label primaryLabel;

    private PrimaryViewModel viewModel = new PrimaryViewModel();

    @FXML
    public void initialize() {
        CommandBinder.bind(primaryButton, viewModel.switchToSecondaryCommand());
        primaryButton.textProperty().bind(viewModel.buttonTextProperty());
        primaryLabel.textProperty().bind(viewModel.titleProperty());
    }
}
