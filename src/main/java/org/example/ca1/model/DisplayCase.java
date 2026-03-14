package org.example.ca1.model;

import org.example.ca1.structures.MyLinkedList;

public class DisplayCase {
    private int caseNumber;
    private String type;
    private boolean lit;
    private MyLinkedList<DisplayTray> trays;

    public DisplayCase(int caseNumber, String type, boolean lit) {
        this.caseNumber = caseNumber;
        this.type = type;
        this.lit = lit;
        this.trays = new MyLinkedList<>();
    }

    public void addTray(DisplayTray tray) {
        trays.add(tray);
    }

    public int getCaseNumber() {
        return caseNumber;
    }

    public String getType() {
        return type;
    }

    public boolean isLit() {
        return lit;
    }

    public MyLinkedList<DisplayTray> getTrays() {
        return trays;
    }

    @Override
    public String toString() {
        return "Case " + caseNumber + " - " + type + " - " + (lit ? "Lit" : "Unlit");
    }
}