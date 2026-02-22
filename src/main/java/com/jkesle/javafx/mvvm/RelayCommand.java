package com.jkesle.javafx.mvvm;

import java.util.function.Consumer;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ObservableBooleanValue;

public class RelayCommand<T> implements Command<T> {
    private final Consumer<T> action;
    private final ObservableBooleanValue executable;

    public RelayCommand(Consumer<T> action) { this(action, new SimpleBooleanProperty(true)); }

    public RelayCommand(Consumer<T> action, ObservableBooleanValue executable) {
        this.action = action;
        this.executable = executable;
    }

    public RelayCommand(Runnable action) { this(param -> action.run()); }
    public RelayCommand(Runnable action, ObservableBooleanValue executable) { this(param -> action.run(), executable); }

    @Override
    public void execute(T parameter) {
        if (Boolean.TRUE.equals(executable.getValue())) action.accept(parameter);
    }

    @Override
    public ObservableBooleanValue executableProperty() { return executable; }
}
