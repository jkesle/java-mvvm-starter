package com.jkesle.javafx.mvvm;

import javafx.beans.value.ObservableBooleanValue;

public interface Command<T> {
    void execute(T parameter);

    ObservableBooleanValue executableProperty();

    default void execute() { execute(null); } 
}
