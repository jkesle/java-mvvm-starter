package com.jkesle.javafx.mvvm;

import javafx.scene.control.ButtonBase;
import javafx.scene.control.MenuItem;

public class CommandBinder {
    public static void bind(ButtonBase button, Command<?> command) {
        button.setOnAction(event -> command.execute());
        if (command.executableProperty() != null) button.disableProperty().bind(javafx.beans.binding.Bindings.not(command.executableProperty()));
    }

    public static void bind(MenuItem menuItem, Command<?> command) {
        menuItem.setOnAction(event -> command.execute());
        if (command.executableProperty() != null) menuItem.disableProperty().bind(javafx.beans.binding.Bindings.not(command.executableProperty()));
    }
}
