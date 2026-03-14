package org.example.ca1.model;

import org.example.ca1.structures.MyLinkedList;
import org.example.ca1.structures.Node;

public class JewelleryStore {
    private MyLinkedList<DisplayCase> displayCases;

    public JewelleryStore() {
        this.displayCases = new MyLinkedList<>();
    }

    public void addDisplayCase(DisplayCase displayCase) {
        displayCases.add(displayCase);
    }

    public MyLinkedList<DisplayCase> getDisplayCases() {
        return displayCases;
    }

    public void reset() {
        displayCases.clear();
    }

    public DisplayCase findDisplayCase(int caseNumber) {
        Node<DisplayCase> current = displayCases.getHead();

        while (current != null) {
            if (current.getData().getCaseNumber() == caseNumber) {
                return current.getData();
            }
            current = current.getNext();
        }

        return null;
    }

    public boolean trayIdExists(String trayId) {
        Node<DisplayCase> caseNode = displayCases.getHead();

        while (caseNode != null) {
            DisplayCase displayCase = caseNode.getData();
            Node<DisplayTray> trayNode = displayCase.getTrays().getHead();

            while (trayNode != null) {
                if (trayNode.getData().getTrayId().equalsIgnoreCase(trayId)) {
                    return true;
                }
                trayNode = trayNode.getNext();
            }

            caseNode = caseNode.getNext();
        }

        return false;
    }

    public boolean addTrayToCase(int caseNumber, DisplayTray tray) {
        if (trayIdExists(tray.getTrayId())) {
            return false;
        }

        DisplayCase displayCase = findDisplayCase(caseNumber);

        if (displayCase == null) {
            return false;
        }

        displayCase.addTray(tray);
        return true;
    }

    public DisplayTray findTrayById(String trayId) {
        Node<DisplayCase> caseNode = displayCases.getHead();

        while (caseNode != null) {
            DisplayCase displayCase = caseNode.getData();
            Node<DisplayTray> trayNode = displayCase.getTrays().getHead();

            while (trayNode != null) {
                if (trayNode.getData().getTrayId().equalsIgnoreCase(trayId)) {
                    return trayNode.getData();
                }
                trayNode = trayNode.getNext();
            }

            caseNode = caseNode.getNext();
        }

        return null;
    }

    public boolean addItemToTray(String trayId, JewelleryItem item) {
        DisplayTray tray = findTrayById(trayId);

        if (tray == null) {
            return false;
        }

        tray.addItem(item);
        return true;
    }

    public JewelleryItem findItemInTray(String trayId, String itemDescription) {
        DisplayTray tray = findTrayById(trayId);

        if (tray == null) {
            return null;
        }

        Node<JewelleryItem> itemNode = tray.getItems().getHead();

        while (itemNode != null) {
            JewelleryItem item = itemNode.getData();
            if (item.getDescription().equalsIgnoreCase(itemDescription)) {
                return item;
            }
            itemNode = itemNode.getNext();
        }

        return null;
    }

    public boolean addMaterialToItem(String trayId, String itemDescription, MaterialComponent material) {
        JewelleryItem item = findItemInTray(trayId, itemDescription);

        if (item == null) {
            return false;
        }

        item.addMaterial(material);
        return true;
    }

    public boolean removeItemFromTray(String trayId, String itemDescription) {
        DisplayTray tray = findTrayById(trayId);

        if (tray == null) {
            return false;
        }

        Node<JewelleryItem> current = tray.getItems().getHead();
        while (current != null) {
            JewelleryItem item = current.getData();
            if (item.getDescription().equalsIgnoreCase(itemDescription)) {
                return tray.getItems().remove(item);
            }
            current = current.getNext();
        }

        return false;
    }

    public String searchItems(String term) {
        StringBuilder sb = new StringBuilder();
        Node<DisplayCase> caseNode = displayCases.getHead();
        boolean found = false;

        while (caseNode != null) {
            DisplayCase displayCase = caseNode.getData();
            Node<DisplayTray> trayNode = displayCase.getTrays().getHead();

            while (trayNode != null) {
                DisplayTray tray = trayNode.getData();
                Node<JewelleryItem> itemNode = tray.getItems().getHead();

                while (itemNode != null) {
                    JewelleryItem item = itemNode.getData();

                    if (item.matchesSearch(term)) {
                        found = true;
                        sb.append("Match found:\n");
                        sb.append("Case: ").append(displayCase.getCaseNumber()).append("\n");
                        sb.append("Tray: ").append(tray.getTrayId()).append("\n");
                        sb.append("Item: ").append(item).append("\n\n");
                    }

                    itemNode = itemNode.getNext();
                }

                trayNode = trayNode.getNext();
            }

            caseNode = caseNode.getNext();
        }

        if (!found) {
            return "No matches found for: " + term;
        }

        return sb.toString();
    }

    public double calculateTrayValue(DisplayTray tray) {
        double total = 0;
        Node<JewelleryItem> itemNode = tray.getItems().getHead();

        while (itemNode != null) {
            total += itemNode.getData().getRetailPrice();
            itemNode = itemNode.getNext();
        }

        return total;
    }

    public double calculateCaseValue(DisplayCase displayCase) {
        double total = 0;
        Node<DisplayTray> trayNode = displayCase.getTrays().getHead();

        while (trayNode != null) {
            total += calculateTrayValue(trayNode.getData());
            trayNode = trayNode.getNext();
        }

        return total;
    }

    public double calculateTotalStoreValue() {
        double total = 0;
        Node<DisplayCase> caseNode = displayCases.getHead();

        while (caseNode != null) {
            total += calculateCaseValue(caseNode.getData());
            caseNode = caseNode.getNext();
        }

        return total;
    }

    public String buildValueReport() {
        StringBuilder sb = new StringBuilder();
        Node<DisplayCase> caseNode = displayCases.getHead();

        if (caseNode == null) {
            return "Store is empty.";
        }

        while (caseNode != null) {
            DisplayCase displayCase = caseNode.getData();
            sb.append("Case ").append(displayCase.getCaseNumber())
                    .append(" value: €")
                    .append(calculateCaseValue(displayCase))
                    .append("\n");

            Node<DisplayTray> trayNode = displayCase.getTrays().getHead();
            while (trayNode != null) {
                DisplayTray tray = trayNode.getData();
                sb.append("   Tray ").append(tray.getTrayId())
                        .append(" value: €")
                        .append(calculateTrayValue(tray))
                        .append("\n");
                trayNode = trayNode.getNext();
            }

            sb.append("\n");
            caseNode = caseNode.getNext();
        }

        sb.append("TOTAL STORE VALUE: €").append(calculateTotalStoreValue());
        return sb.toString();
    }
}