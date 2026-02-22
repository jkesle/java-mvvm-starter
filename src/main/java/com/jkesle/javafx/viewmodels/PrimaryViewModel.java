package com.jkesle.javafx.viewmodels;

import java.io.IOException;

import com.jkesle.javafx.App;
import com.jkesle.javafx.mvvm.Command;
import com.jkesle.javafx.mvvm.RelayCommand;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PrimaryViewModel extends ViewModel {
    private final StringProperty title = new SimpleStringProperty(this, "title", "Primary View");
    private final StringProperty buttonText = new SimpleStringProperty(this, "buttonText", "Switch To Secondary View");

    private final Command<Void> switchToSecondary;

    public PrimaryViewModel() {
        switchToSecondary = new RelayCommand<>(this::switchToSecondary);
    }

    public Command<Void> switchToSecondaryCommand() { return switchToSecondary; }
    public StringProperty titleProperty() { return title; }
    public StringProperty buttonTextProperty() { return buttonText; }

    private void switchToSecondary() {
        try {
            App.setRoot("SecondaryView");
        } catch (IOException ex) {
            System.out.println("Error loading secondary view");
        }

    }
}
