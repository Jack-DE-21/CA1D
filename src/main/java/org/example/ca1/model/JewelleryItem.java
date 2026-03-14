package org.example.ca1.model;

import org.example.ca1.structures.MyLinkedList;
import org.example.ca1.structures.Node;

public class JewelleryItem {
    private String description;
    private String type;
    private String targetGender;
    private String imageUrl;
    private double retailPrice;
    private MyLinkedList<MaterialComponent> materials;

    public JewelleryItem(String description, String type, String targetGender, String imageUrl, double retailPrice) {
        this.description = description;
        this.type = type;
        this.targetGender = targetGender;
        this.imageUrl = imageUrl;
        this.retailPrice = retailPrice;
        this.materials = new MyLinkedList<>();
    }

    public void addMaterial(MaterialComponent material) {
        materials.add(material);
    }

    public String getDescription() {
        return description;
    }

    public String getType() {
        return type;
    }

    public String getTargetGender() {
        return targetGender;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public double getRetailPrice() {
        return retailPrice;
    }

    public MyLinkedList<MaterialComponent> getMaterials() {
        return materials;
    }

    public boolean matchesSearch(String term) {
        String lowerTerm = term.toLowerCase();

        if (description.toLowerCase().contains(lowerTerm) ||
                type.toLowerCase().contains(lowerTerm) ||
                targetGender.toLowerCase().contains(lowerTerm) ||
                imageUrl.toLowerCase().contains(lowerTerm)) {
            return true;
        }

        Node<MaterialComponent> current = materials.getHead();
        while (current != null) {
            MaterialComponent material = current.getData();
            if (material.getName().toLowerCase().contains(lowerTerm) ||
                    material.getDescription().toLowerCase().contains(lowerTerm)) {
                return true;
            }
            current = current.getNext();
        }

        return false;
    }

    @Override
    public String toString() {
        return type + " - " + description + " (€" + retailPrice + ")";
    }
}