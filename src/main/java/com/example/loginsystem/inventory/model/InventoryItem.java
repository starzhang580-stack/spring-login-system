package com.example.loginsystem.inventory.model;

public class InventoryItem {

    public static final int SHELF_LOW_THRESHOLD = 20;
    public static final String RESTOCK_MESSAGE = "需要补货";
    public static final String NORMAL_MESSAGE = "库存正常";

    private String productName;
    private int shelfStock;
    private int warehouseStock;
    private boolean needRestock;
    private String alertMessage;

    public InventoryItem(String productName, int shelfStock, int warehouseStock) {
        this.productName = productName;
        this.shelfStock = shelfStock;
        this.warehouseStock = warehouseStock;
        this.needRestock = shelfStock < SHELF_LOW_THRESHOLD;
        this.alertMessage = needRestock ? RESTOCK_MESSAGE : NORMAL_MESSAGE;
    }

    public String getProductName() {
        return productName;
    }

    public int getShelfStock() {
        return shelfStock;
    }

    public int getWarehouseStock() {
        return warehouseStock;
    }

    public boolean isNeedRestock() {
        return needRestock;
    }

    public String getAlertMessage() {
        return alertMessage;
    }
}
