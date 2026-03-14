package org.example.ca1.model;

import org.example.ca1.structures.MyLinkedList;

public class DisplayTray {
    private String trayId;
    private String inlayColour;
    private double width;
    private double depth;
    private MyLinkedList<JewelleryItem> items;

    public DisplayTray(String trayId, String inlayColour, double width, double depth) {
        this.trayId = trayId;
        this.inlayColour = inlayColour;
        this.width = width;
        this.depth = depth;
        this.items = new MyLinkedList<>();
    }

    public void addItem(JewelleryItem item) {
        items.add(item);
    }

    public String getTrayId() {
        return trayId;
    }

    public String getInlayColour() {
        return inlayColour;
    }

    public double getWidth() {
        return width;
    }

    public double getDepth() {
        return depth;
    }

    public MyLinkedList<JewelleryItem> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return trayId + " (" + inlayColour + ", " + width + " x " + depth + " cm)";
    }
}