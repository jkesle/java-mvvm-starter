package com.jkesle.javafx.viewmodels;

import java.util.Objects;

import javafx.beans.property.Property;

public abstract class ViewModel {

    protected void onPropertyChanged(String propertyName) {
        // Override in derived classes that need this hook
    }

    protected <T> boolean setProperty(Property<T> property, T newValue) {
        if (Objects.equals(property.getValue(), newValue)) return false;
        property.setValue(newValue);
        onPropertyChanged(property.getName());
        return true;
    }
}
