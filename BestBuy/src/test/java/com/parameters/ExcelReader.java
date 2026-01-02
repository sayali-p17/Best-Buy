
package com.parameters;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
    
    private final String filePath;

    public ExcelReader(String filePath) {
        this.filePath = filePath;
    }

   
    // Read data for the e-gift card form
    public String[] validDataReader(int sheetNo, int rowno) {
    	FileInputStream fis = null;
        XSSFWorkbook workbook = null;
        try {
        	fis = new FileInputStream(filePath);					// open file
        	workbook = new XSSFWorkbook(fis);						// load workbook
            XSSFSheet sheet = workbook.getSheetAt(sheetNo);			// target sheet by index

            String[] data = new String[5];
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetNo + " in " + filePath);
            }

            data[0] = sheet.getRow(rowno).getCell(0).getStringCellValue(); 		// theirName
            data[1] = sheet.getRow(rowno).getCell(1).getStringCellValue(); 		// yourName
            data[2] = sheet.getRow(rowno).getCell(2).getStringCellValue(); 		// msg
            data[3] = sheet.getRow(rowno).getCell(3).getStringCellValue(); 		// email
            data[4] = sheet.getRow(rowno).getCell(4).getStringCellValue(); 		// cemail

            return data;

        } 
        catch (FileNotFoundException e) {
            throw new RuntimeException("Excel file not found: " + filePath, e);
        } 
        catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file: " + filePath, e);
        } 
        finally {
            // Close workbook
            try {
                if (workbook != null) workbook.close();
            } catch (IOException ignored) {}
            try {
                if (fis != null) fis.close();
            } catch (IOException ignored) {}
        }
    }

    
    
    // Read data for Ask Your Question form
    public String[] askYourQuedata(int sheetNo, int rowno) {
        FileInputStream fis = null;
        XSSFWorkbook workbook = null;
        try {
            fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(sheetNo);

            String[] data = new String[3];
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetNo + " in " + filePath);
            }

            data[0] = sheet.getRow(rowno).getCell(0).getStringCellValue(); 		// nickName
            data[1] = sheet.getRow(rowno).getCell(1).getStringCellValue(); 		// question
            data[2] = sheet.getRow(rowno).getCell(2).getStringCellValue(); 		// email

            return data;

        } catch (FileNotFoundException e) {
            throw new RuntimeException("Excel file not found: " + filePath, e);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file: " + filePath, e);
        } finally {
            try {
                if (workbook != null) workbook.close();
            } catch (IOException ignored) {}
            try {
                if (fis != null) fis.close();
            } catch (IOException ignored) {}
        }
    }
}
