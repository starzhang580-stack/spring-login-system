package com.example.loginsystem.api.controller;

import com.example.loginsystem.common.ApiResponse;
import com.example.loginsystem.inventory.dto.InventoryAnalyzeVO;
import com.example.loginsystem.inventory.model.InventoryItem;
import com.example.loginsystem.inventory.service.InventoryExcelService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inventory")
public class InventoryApiController {

    private final InventoryExcelService inventoryExcelService;

    public InventoryApiController(InventoryExcelService inventoryExcelService) {
        this.inventoryExcelService = inventoryExcelService;
    }

    @PostMapping("/analyze")
    public ApiResponse<InventoryAnalyzeVO> analyze(@RequestParam("file") MultipartFile file) throws Exception {
        List<InventoryItem> items = inventoryExcelService.parse(file);
        long lowStockCount = items.stream().filter(InventoryItem::isNeedRestock).count();

        InventoryAnalyzeVO vo = new InventoryAnalyzeVO();
        vo.setItems(items);
        vo.setTotalCount(items.size());
        vo.setLowStockCount(lowStockCount);
        vo.setNormalStockCount(items.size() - lowStockCount);
        vo.setAvgShelfStock(Math.round(items.stream()
                .mapToInt(InventoryItem::getShelfStock)
                .average()
                .orElse(0) * 10) / 10.0);
        vo.setTotalWarehouseStock(items.stream().mapToInt(InventoryItem::getWarehouseStock).sum());
        vo.setThreshold(InventoryItem.SHELF_LOW_THRESHOLD);
        vo.setChartLabels(items.stream().map(InventoryItem::getProductName).collect(Collectors.toList()));
        vo.setShelfStocks(items.stream().map(InventoryItem::getShelfStock).collect(Collectors.toList()));
        vo.setWarehouseStocks(items.stream().map(InventoryItem::getWarehouseStock).collect(Collectors.toList()));

        return ApiResponse.success(vo);
    }
}
