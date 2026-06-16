package com.sorald;
import java.beans.*;
import java.io.Serializable;

// Add a "static final long serialVersionUID" field to this class. (CODE_SMELL, critical)
public class ModelBean implements Serializable {
    private boolean checked;

    private PropertyChangeSupport propertySupport;


    public ModelBean() {
        propertySupport = new PropertyChangeSupport(this);
    }

    public boolean getChecked() {
        return checked;
    }

    public void setChecked(boolean checked) {
        boolean oldValue = this.checked;
        this.checked = checked;
        propertySupport.firePropertyChange("checked", oldValue, this.checked);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        propertySupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        propertySupport.removePropertyChangeListener(listener);
    }  
}


This solution adds a `static final long serialVersionUID` field to the class, which is crucial for serializing objects.