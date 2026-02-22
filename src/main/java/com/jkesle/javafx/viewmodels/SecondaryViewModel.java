package com.jkesle.javafx.viewmodels;

import java.io.IOException;

import com.jkesle.javafx.App;
import com.jkesle.javafx.mvvm.Command;
import com.jkesle.javafx.mvvm.RelayCommand;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class SecondaryViewModel extends ViewModel {
    private StringProperty title = new SimpleStringProperty(this, "title", "Secondary View");
    private StringProperty secondaryButtonText = new SimpleStringProperty(this, "secondaryButtonText", "Switch to primary view");

    private Command<Void> switchToPrimary;

    public SecondaryViewModel() {
        switchToPrimary = new RelayCommand<>(this::switchToPrimary);
    }

    public StringProperty titleProperty() { return title; }
    public StringProperty secondaryButtonTextProperty() { return secondaryButtonText; }
    public Command<Void> switchToPrimaryCommand() { return switchToPrimary; }

    private void switchToPrimary() {
        try {
            App.setRoot("PrimaryView");
        } catch (IOException ex) {
            System.out.println("Error loading primary view");
        }
    }
}
