package com.example.projappcarmaint;

public class Maintenance {

    private String maintenanceName;
    private int lastChanged;
    private int nextChange;
    private String remaining;

    public Maintenance(String maintenanceName, int lastChanged, int nextChange, String remaining) {
        setMaintenanceName(maintenanceName);
        setLastChanged(lastChanged);
        setNextChange(nextChange);
        setRemaining(remaining);
    }

    public String getMaintenanceName() {
        return maintenanceName;
    }

    public void setMaintenanceName(String maintenanceName) {
        this.maintenanceName = maintenanceName;
    }

    public int getLastChanged() {
        return lastChanged;
    }

    public void setLastChanged(int lastChanged) {
        this.lastChanged = lastChanged;
    }

    public int getNextChange() {
        return nextChange;
    }

    public void setNextChange(int nextChange) {
        this.nextChange = nextChange;
    }

    public String getRemaining() {
        return remaining;
    }

    public void setRemaining(String remaining) {
        this.remaining = remaining;
    }
}