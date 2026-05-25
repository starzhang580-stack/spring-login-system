package com.example.loginsystem.inventory.dto;

import com.example.loginsystem.inventory.model.InventoryItem;

import java.util.List;

public class InventoryAnalyzeVO {

    private List<InventoryItem> items;
    private int totalCount;
    private long lowStockCount;
    private long normalStockCount;
    private double avgShelfStock;
    private int totalWarehouseStock;
    private int threshold;
    private List<String> chartLabels;
    private List<Integer> shelfStocks;
    private List<Integer> warehouseStocks;

    public List<InventoryItem> getItems() {
        return items;
    }

    public void setItems(List<InventoryItem> items) {
        this.items = items;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public long getLowStockCount() {
        return lowStockCount;
    }

    public void setLowStockCount(long lowStockCount) {
        this.lowStockCount = lowStockCount;
    }

    public long getNormalStockCount() {
        return normalStockCount;
    }

    public void setNormalStockCount(long normalStockCount) {
        this.normalStockCount = normalStockCount;
    }

    public double getAvgShelfStock() {
        return avgShelfStock;
    }

    public void setAvgShelfStock(double avgShelfStock) {
        this.avgShelfStock = avgShelfStock;
    }

    public int getTotalWarehouseStock() {
        return totalWarehouseStock;
    }

    public void setTotalWarehouseStock(int totalWarehouseStock) {
        this.totalWarehouseStock = totalWarehouseStock;
    }

    public int getThreshold() {
        return threshold;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }

    public List<String> getChartLabels() {
        return chartLabels;
    }

    public void setChartLabels(List<String> chartLabels) {
        this.chartLabels = chartLabels;
    }

    public List<Integer> getShelfStocks() {
        return shelfStocks;
    }

    public void setShelfStocks(List<Integer> shelfStocks) {
        this.shelfStocks = shelfStocks;
    }

    public List<Integer> getWarehouseStocks() {
        return warehouseStocks;
    }

    public void setWarehouseStocks(List<Integer> warehouseStocks) {
        this.warehouseStocks = warehouseStocks;
    }
}
