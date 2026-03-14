package org.example.ca1.app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.ca1.model.DisplayCase;
import org.example.ca1.model.DisplayTray;
import org.example.ca1.model.JewelleryItem;
import org.example.ca1.model.JewelleryStore;
import org.example.ca1.model.MaterialComponent;
import org.example.ca1.structures.Node;

import java.io.*;

public class JewelleryStoreApp extends Application {

    private JewelleryStore store = new JewelleryStore();
    private TextArea outputArea;

    @Override
    public void start(Stage stage) {
        Label titleLabel = new Label("Jewellery Store Management System");

        // =========================
        // Add Display Case
        // =========================
        Label caseSectionLabel = new Label("Add Display Case");

        TextField caseNumberField = new TextField();
        caseNumberField.setPromptText("Case Number");

        ComboBox<String> caseTypeBox = new ComboBox<>();
        caseTypeBox.getItems().addAll("Wall-mounted", "Freestanding");
        caseTypeBox.setPromptText("Case Type");

        CheckBox litCheckBox = new CheckBox("Lit");

        Button addCaseButton = new Button("Add Display Case");

        // =========================
        // Add Display Tray
        // =========================
        Label traySectionLabel = new Label("Add Display Tray");

        TextField trayCaseNumberField = new TextField();
        trayCaseNumberField.setPromptText("Case Number");

        TextField trayIdField = new TextField();
        trayIdField.setPromptText("Tray ID (e.g. A12)");

        TextField trayColourField = new TextField();
        trayColourField.setPromptText("Inlay Colour");

        TextField trayWidthField = new TextField();
        trayWidthField.setPromptText("Width");

        TextField trayDepthField = new TextField();
        trayDepthField.setPromptText("Depth");

        Button addTrayButton = new Button("Add Display Tray");

        // =========================
        // Add Jewellery Item
        // =========================
        Label itemSectionLabel = new Label("Add Jewellery Item");

        TextField itemTrayIdField = new TextField();
        itemTrayIdField.setPromptText("Tray ID");

        TextField itemDescriptionField = new TextField();
        itemDescriptionField.setPromptText("Item Description");

        ComboBox<String> itemTypeBox = new ComboBox<>();
        itemTypeBox.getItems().addAll("Ring", "Watch", "Necklace", "Bracelet", "Earrings");
        itemTypeBox.setPromptText("Item Type");

        ComboBox<String> genderBox = new ComboBox<>();
        genderBox.getItems().addAll("Male", "Female", "Unisex");
        genderBox.setPromptText("Target Gender");

        TextField imageUrlField = new TextField();
        imageUrlField.setPromptText("Image URL");

        TextField priceField = new TextField();
        priceField.setPromptText("Retail Price");

        Button addItemButton = new Button("Add Jewellery Item");

        // =========================
        // Add Material / Component
        // =========================
        Label materialSectionLabel = new Label("Add Material / Component");

        TextField materialTrayIdField = new TextField();
        materialTrayIdField.setPromptText("Tray ID");

        TextField materialItemDescriptionField = new TextField();
        materialItemDescriptionField.setPromptText("Item Description");

        TextField materialNameField = new TextField();
        materialNameField.setPromptText("Material Name");

        TextField materialDescriptionField = new TextField();
        materialDescriptionField.setPromptText("Material Description");

        TextField materialQuantityField = new TextField();
        materialQuantityField.setPromptText("Quantity / Weight");

        TextField materialQualityField = new TextField();
        materialQualityField.setPromptText("Quality");

        Button addMaterialButton = new Button("Add Material");

        // =========================
        // Remove Item
        // =========================
        Label removeSectionLabel = new Label("Remove Jewellery Item");

        TextField removeTrayIdField = new TextField();
        removeTrayIdField.setPromptText("Tray ID");

        TextField removeItemDescriptionField = new TextField();
        removeItemDescriptionField.setPromptText("Item Description");

        Button removeItemButton = new Button("Remove Item");

        // =========================
        // Search
        // =========================
        Label searchSectionLabel = new Label("Search Jewellery");

        TextField searchField = new TextField();
        searchField.setPromptText("Enter search text");

        Button searchButton = new Button("Search");

        // =========================
        // Utility Buttons
        // =========================
        Button viewStockButton = new Button("View Store Structure");
        Button valueButton = new Button("Value Stock");
        Button resetButton = new Button("Reset System");
        Button saveButton = new Button("Save");
        Button loadButton = new Button("Load");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(350);

        // Add Display Case
        addCaseButton.setOnAction(e -> {
            try {
                int caseNumber = Integer.parseInt(caseNumberField.getText());
                String type = caseTypeBox.getValue();
                boolean lit = litCheckBox.isSelected();

                if (type == null || type.isBlank()) {
                    outputArea.setText("Please select a case type.");
                    return;
                }

                if (store.findDisplayCase(caseNumber) != null) {
                    outputArea.setText("Display case number already exists.");
                    return;
                }

                DisplayCase displayCase = new DisplayCase(caseNumber, type, lit);
                store.addDisplayCase(displayCase);

                outputArea.setText("Display case added successfully:\n" + displayCase);

                caseNumberField.clear();
                caseTypeBox.setValue(null);
                litCheckBox.setSelected(false);

            } catch (NumberFormatException ex) {
                outputArea.setText("Case number must be a valid integer.");
            }
        });

        // Add Display Tray
        addTrayButton.setOnAction(e -> {
            try {
                int caseNumber = Integer.parseInt(trayCaseNumberField.getText());
                String trayId = trayIdField.getText();
                String colour = trayColourField.getText();
                double width = Double.parseDouble(trayWidthField.getText());
                double depth = Double.parseDouble(trayDepthField.getText());

                if (trayId.isBlank() || colour.isBlank()) {
                    outputArea.setText("Tray ID and colour cannot be empty.");
                    return;
                }

                DisplayTray tray = new DisplayTray(trayId, colour, width, depth);
                boolean added = store.addTrayToCase(caseNumber, tray);

                if (added) {
                    outputArea.setText("Display tray added successfully:\n" + tray + "\nTo case: " + caseNumber);
                } else {
                    outputArea.setText("Failed to add tray.\nEither case does not exist or tray ID is already in use.");
                }

                trayCaseNumberField.clear();
                trayIdField.clear();
                trayColourField.clear();
                trayWidthField.clear();
                trayDepthField.clear();

            } catch (NumberFormatException ex) {
                outputArea.setText("Case number, width, and depth must be valid numbers.");
            }
        });

        // Add Jewellery Item
        addItemButton.setOnAction(e -> {
            try {
                String trayId = itemTrayIdField.getText();
                String description = itemDescriptionField.getText();
                String type = itemTypeBox.getValue();
                String gender = genderBox.getValue();
                String imageUrl = imageUrlField.getText();
                double price = Double.parseDouble(priceField.getText());

                if (trayId.isBlank() || description.isBlank() || type == null || gender == null || imageUrl.isBlank()) {
                    outputArea.setText("All jewellery item fields must be completed.");
                    return;
                }

                JewelleryItem item = new JewelleryItem(description, type, gender, imageUrl, price);
                boolean added = store.addItemToTray(trayId, item);

                if (added) {
                    outputArea.setText("Jewellery item added successfully:\n" + item + "\nTo tray: " + trayId);
                } else {
                    outputArea.setText("Failed to add jewellery item.\nTray not found.");
                }

                itemTrayIdField.clear();
                itemDescriptionField.clear();
                itemTypeBox.setValue(null);
                genderBox.setValue(null);
                imageUrlField.clear();
                priceField.clear();

            } catch (NumberFormatException ex) {
                outputArea.setText("Retail price must be a valid number.");
            }
        });

        // Add Material
        addMaterialButton.setOnAction(e -> {
            try {
                String trayId = materialTrayIdField.getText();
                String itemDescription = materialItemDescriptionField.getText();
                String materialName = materialNameField.getText();
                String materialDescription = materialDescriptionField.getText();
                double quantity = Double.parseDouble(materialQuantityField.getText());
                double quality = Double.parseDouble(materialQualityField.getText());

                if (trayId.isBlank() || itemDescription.isBlank() || materialName.isBlank() || materialDescription.isBlank()) {
                    outputArea.setText("All material fields must be completed.");
                    return;
                }

                MaterialComponent material = new MaterialComponent(materialName, materialDescription, quantity, quality);
                boolean added = store.addMaterialToItem(trayId, itemDescription, material);

                if (added) {
                    outputArea.setText("Material added successfully:\n" + material +
                            "\nTo item: " + itemDescription +
                            "\nOn tray: " + trayId);
                } else {
                    outputArea.setText("Failed to add material.\nTray or item not found.");
                }

                materialTrayIdField.clear();
                materialItemDescriptionField.clear();
                materialNameField.clear();
                materialDescriptionField.clear();
                materialQuantityField.clear();
                materialQualityField.clear();

            } catch (NumberFormatException ex) {
                outputArea.setText("Quantity and quality must be valid numbers.");
            }
        });

        // Remove Item
        removeItemButton.setOnAction(e -> {
            String trayId = removeTrayIdField.getText();
            String itemDescription = removeItemDescriptionField.getText();

            if (trayId.isBlank() || itemDescription.isBlank()) {
                outputArea.setText("Tray ID and item description are required.");
                return;
            }

            boolean removed = store.removeItemFromTray(trayId, itemDescription);

            if (removed) {
                outputArea.setText("Item removed successfully:\n" + itemDescription + "\nFrom tray: " + trayId);
            } else {
                outputArea.setText("Failed to remove item.\nTray or item not found.");
            }

            removeTrayIdField.clear();
            removeItemDescriptionField.clear();
        });

        // Search
        searchButton.setOnAction(e -> {
            String term = searchField.getText();

            if (term.isBlank()) {
                outputArea.setText("Please enter a search term.");
                return;
            }

            outputArea.setText(store.searchItems(term));
        });

        // View Structure
        viewStockButton.setOnAction(e -> outputArea.setText(buildStoreReport()));

        // Value Stock
        valueButton.setOnAction(e -> outputArea.setText(store.buildValueReport()));

        // Reset
        resetButton.setOnAction(e -> {
            store.reset();
            outputArea.setText("System reset successfully. All data cleared.");
        });

        // Save
        saveButton.setOnAction(e -> {
            try {
                saveToFile("store_data.txt");
                outputArea.setText("System saved successfully to store_data.txt");
            } catch (IOException ex) {
                outputArea.setText("Error saving file: " + ex.getMessage());
            }
        });

        // Load
        loadButton.setOnAction(e -> {
            try {
                loadFromFile("store_data.txt");
                outputArea.setText("System loaded successfully from store_data.txt");
            } catch (IOException ex) {
                outputArea.setText("Error loading file: " + ex.getMessage());
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.setStyle(
                "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, " +
                        "#ff4dc4 0%, " +
                        "#3b4dff 35%, " +
                        "#7b3cff 70%, " +
                        "#ff4dc4 100%" +
                        ");"
        );


        root.getChildren().addAll(
                titleLabel,

                caseSectionLabel,
                caseNumberField,
                caseTypeBox,
                litCheckBox,
                addCaseButton,

                new Separator(),

                traySectionLabel,
                trayCaseNumberField,
                trayIdField,
                trayColourField,
                trayWidthField,
                trayDepthField,
                addTrayButton,

                new Separator(),

                itemSectionLabel,
                itemTrayIdField,
                itemDescriptionField,
                itemTypeBox,
                genderBox,
                imageUrlField,
                priceField,
                addItemButton,

                new Separator(),

                materialSectionLabel,
                materialTrayIdField,
                materialItemDescriptionField,
                materialNameField,
                materialDescriptionField,
                materialQuantityField,
                materialQualityField,
                addMaterialButton,

                new Separator(),

                removeSectionLabel,
                removeTrayIdField,
                removeItemDescriptionField,
                removeItemButton,

                new Separator(),

                searchSectionLabel,
                searchField,
                searchButton,

                new Separator(),

                viewStockButton,
                valueButton,
                resetButton,
                saveButton,
                loadButton,

                outputArea
        );

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");


        Scene scene = new Scene(scrollPane, 650, 950);

        var css = getClass().getResource("/org/example/ca1/app/style.css");
        if (css != null) {
            scene.getStylesheets().add(css.toExternalForm());
        } else {
            System.out.println("style.css not found");
        }

        stage.setTitle("CA1 - Jewellery Store");
        stage.setScene(scene);
        stage.show();
    }

    private String buildStoreReport() {
        StringBuilder sb = new StringBuilder();
        Node<DisplayCase> caseNode = store.getDisplayCases().getHead();

        if (caseNode == null) {
            return "Store is empty.";
        }

        while (caseNode != null) {
            DisplayCase displayCase = caseNode.getData();
            sb.append(displayCase).append("\n");

            Node<DisplayTray> trayNode = displayCase.getTrays().getHead();
            if (trayNode == null) {
                sb.append("  No trays in this case.\n");
            } else {
                while (trayNode != null) {
                    DisplayTray tray = trayNode.getData();
                    sb.append("  -> ").append(tray).append("\n");

                    Node<JewelleryItem> itemNode = tray.getItems().getHead();
                    if (itemNode == null) {
                        sb.append("      No items on this tray.\n");
                    } else {
                        while (itemNode != null) {
                            JewelleryItem item = itemNode.getData();
                            sb.append("      * ").append(item).append("\n");

                            Node<MaterialComponent> materialNode = item.getMaterials().getHead();
                            if (materialNode == null) {
                                sb.append("          No materials/components.\n");
                            } else {
                                while (materialNode != null) {
                                    MaterialComponent material = materialNode.getData();
                                    sb.append("          - ").append(material).append("\n");
                                    materialNode = materialNode.getNext();
                                }
                            }

                            itemNode = itemNode.getNext();
                        }
                    }

                    trayNode = trayNode.getNext();
                }
            }

            sb.append("\n");
            caseNode = caseNode.getNext();
        }

        return sb.toString();
    }

    private void saveToFile(String fileName) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

        Node<DisplayCase> caseNode = store.getDisplayCases().getHead();
        while (caseNode != null) {
            DisplayCase displayCase = caseNode.getData();
            writer.write("CASE|" + displayCase.getCaseNumber() + "|" + displayCase.getType() + "|" + displayCase.isLit());
            writer.newLine();

            Node<DisplayTray> trayNode = displayCase.getTrays().getHead();
            while (trayNode != null) {
                DisplayTray tray = trayNode.getData();
                writer.write("TRAY|" + tray.getTrayId() + "|" + tray.getInlayColour() + "|" + tray.getWidth() + "|" + tray.getDepth());
                writer.newLine();

                Node<JewelleryItem> itemNode = tray.getItems().getHead();
                while (itemNode != null) {
                    JewelleryItem item = itemNode.getData();
                    writer.write("ITEM|" + item.getDescription() + "|" + item.getType() + "|" + item.getTargetGender() + "|" + item.getImageUrl() + "|" + item.getRetailPrice());
                    writer.newLine();

                    Node<MaterialComponent> materialNode = item.getMaterials().getHead();
                    while (materialNode != null) {
                        MaterialComponent material = materialNode.getData();
                        writer.write("MATERIAL|" + material.getName() + "|" + material.getDescription() + "|" + material.getQuantity() + "|" + material.getQuality());
                        writer.newLine();
                        materialNode = materialNode.getNext();
                    }

                    itemNode = itemNode.getNext();
                }

                trayNode = trayNode.getNext();
            }

            caseNode = caseNode.getNext();
        }

        writer.close();
    }

    private void loadFromFile(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));

        store.reset();

        DisplayCase currentCase = null;
        DisplayTray currentTray = null;
        JewelleryItem currentItem = null;

        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split("\\|");

            switch (parts[0]) {
                case "CASE":
                    currentCase = new DisplayCase(
                            Integer.parseInt(parts[1]),
                            parts[2],
                            Boolean.parseBoolean(parts[3])
                    );
                    store.addDisplayCase(currentCase);
                    currentTray = null;
                    currentItem = null;
                    break;

                case "TRAY":
                    currentTray = new DisplayTray(
                            parts[1],
                            parts[2],
                            Double.parseDouble(parts[3]),
                            Double.parseDouble(parts[4])
                    );
                    if (currentCase != null) {
                        currentCase.addTray(currentTray);
                    }
                    currentItem = null;
                    break;

                case "ITEM":
                    currentItem = new JewelleryItem(
                            parts[1],
                            parts[2],
                            parts[3],
                            parts[4],
                            Double.parseDouble(parts[5])
                    );
                    if (currentTray != null) {
                        currentTray.addItem(currentItem);
                    }
                    break;

                case "MATERIAL":
                    MaterialComponent material = new MaterialComponent(
                            parts[1],
                            parts[2],
                            Double.parseDouble(parts[3]),
                            Double.parseDouble(parts[4])
                    );
                    if (currentItem != null) {
                        currentItem.addMaterial(material);
                    }
                    break;
            }
        }

        reader.close();
    }

    public static void main(String[] args) {
        launch();
    }
}