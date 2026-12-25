package model;

public class InventoryItem {
    private int itemId;
    private String assetTag;
    private String itemName;
    private String department;
    private int quantity;
    private String conditionStatus;

    public InventoryItem(int itemId, String assetTag, String itemName, String department, int quantity, String conditionStatus) {
        this.itemId = itemId;
        this.assetTag = assetTag;
        this.itemName = itemName;
        this.department = department;
        this.quantity = quantity;
        this.conditionStatus = conditionStatus;
    }

    public int getItemId() { return itemId; }
    public String getAssetTag() { return assetTag; }
    public String getItemName() { return itemName; }
    public String getDepartment() { return department; }
    public int getQuantity() { return quantity; }
    public String getConditionStatus() { return conditionStatus; }

    public void updateQuantity(int delta) {
        int next = this.quantity + delta;
        if (next < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative for asset: " + assetTag);
        }
        this.quantity = next;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Dept: %s | Qty: %d | Status: %s",
                assetTag, itemName, department, quantity, conditionStatus);
    }
}
