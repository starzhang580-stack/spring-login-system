package com.example.loginsystem.inventory.service;

import com.example.loginsystem.inventory.model.InventoryItem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class InventoryExcelService {

    private static final DataFormatter FORMATTER = new DataFormatter();

    public List<InventoryItem> parse(MultipartFile file) throws IOException {
        validateFile(file);

        List<InventoryItem> items = new ArrayList<>();
        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(inputStream)) {

            Sheet sheet = workbook.getSheetAt(0);
            if (sheet == null) {
                throw new IllegalArgumentException("Excel 文件中没有工作表");
            }

            int startRow = isHeaderRow(sheet.getRow(sheet.getFirstRowNum())) ? 1 : 0;
            for (int i = startRow; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null || isEmptyRow(row)) {
                    continue;
                }

                String productName = getCellString(row.getCell(0));
                if (productName.isBlank()) {
                    continue;
                }

                int shelfStock = getCellInt(row.getCell(1));//库位上的库存
                int warehouseStock = getCellInt(row.getCell(2));//仓库的库存
                items.add(new InventoryItem(productName, shelfStock, warehouseStock));
            }
        }

        if (items.isEmpty()) {
            throw new IllegalArgumentException("未解析到有效数据，请检查 Excel 格式与内容");
        }

        return items;
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("请上传 Excel 文件");
        }

        String filename = file.getOriginalFilename();
        if (filename == null) {
            throw new IllegalArgumentException("文件名无效");
        }

        String lowerName = filename.toLowerCase(Locale.ROOT);
        if (!lowerName.endsWith(".xlsx") && !lowerName.endsWith(".xls")) {
            throw new IllegalArgumentException("仅支持 .xlsx 或 .xls 格式");
        }
    }

    private boolean isHeaderRow(Row row) {
        if (row == null) {
            return false;
        }
        String firstCell = getCellString(row.getCell(0));
        return firstCell.contains("商品") || firstCell.equalsIgnoreCase("product");
    }

    private boolean isEmptyRow(Row row) {
        for (int i = 0; i < 3; i++) {
            Cell cell = row.getCell(i);
            if (cell != null && !getCellString(cell).isBlank()) {
                return false;
            }
        }
        return true;
    }

    private String getCellString(Cell cell) {
        if (cell == null) {
            return "";
        }
        return FORMATTER.formatCellValue(cell).trim();
    }

    private int getCellInt(Cell cell) {
        if (cell == null) {
            return 0;
        }
        String value = getCellString(cell);
        if (value.isBlank()) {
            return 0;
        }
        try {
            return (int) Math.round(Double.parseDouble(value));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("库存数量格式错误: " + value);
        }
    }
}
