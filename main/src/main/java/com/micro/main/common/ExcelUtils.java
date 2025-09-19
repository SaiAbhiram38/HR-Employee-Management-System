package com.micro.main.common;

import java.time.LocalDate;
import java.util.Set;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.BuiltinFormats;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ExcelUtils {
	public static final String SNO = "S.No";
	public static final String EMPCODE = "Employee Code";
	public static final String USERNAME = "User Name";
	public static final String EMPNUMBER = "Employee Number";
	public static final String DESIGNATION = "Designation";
	public static final String ROLE = "Role";

	private static final String[] USERLIST = { SNO, EMPCODE, EMPNUMBER, USERNAME, DESIGNATION, ROLE};

	

	private ExcelUtils() {
	}

	

	public static String[] getUserList() {
		return USERLIST;
	}


	// --------- Styling border of cell and Cell format

	public static CellStyle getCellDateBodyStyle(Workbook workbook) {

		CreationHelper createHelper = workbook.getCreationHelper();
		short dateFormat = createHelper.createDataFormat().getFormat("dd-MM-yyyy");
		// Styling border of cell.
		CellStyle cellStyleDate = workbook.createCellStyle();
		cellStyleDate.setFont(getCellFont(workbook));
		cellStyleDate.setBorderBottom(BorderStyle.THIN);
		cellStyleDate.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		cellStyleDate.setBorderRight(BorderStyle.THIN);
		cellStyleDate.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		cellStyleDate.setBorderTop(BorderStyle.THIN);
		cellStyleDate.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		cellStyleDate.setBorderLeft(BorderStyle.THIN);
		cellStyleDate.setLeftBorderColor(IndexedColors.BLACK1.getIndex());
		cellStyleDate.setDataFormat(dateFormat);
		cellStyleDate.setAlignment(HorizontalAlignment.LEFT);

		return cellStyleDate;
	}

	public static CellStyle getCellNumberBodyStyle(Workbook workbook) {

		CellStyle genCellStyle = workbook.createCellStyle();
		genCellStyle.setFont(getCellFont(workbook));
		genCellStyle.setBorderBottom(BorderStyle.THIN);
		genCellStyle.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderRight(BorderStyle.THIN);
		genCellStyle.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderTop(BorderStyle.THIN);
		genCellStyle.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderLeft(BorderStyle.THIN);
		genCellStyle.setLeftBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setDataFormat((short) BuiltinFormats.getBuiltinFormat("0"));
		return genCellStyle;
	}

	public static CellStyle getCellBodyStyle(Workbook workbook) {
		CellStyle genCellStyle = workbook.createCellStyle();
		genCellStyle.setFont(getCellFont(workbook));
		genCellStyle.setBorderBottom(BorderStyle.THIN);
		genCellStyle.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderRight(BorderStyle.THIN);
		genCellStyle.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderTop(BorderStyle.THIN);
		genCellStyle.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderLeft(BorderStyle.THIN);
		genCellStyle.setLeftBorderColor(IndexedColors.BLACK1.getIndex());
		int builtinFormat = BuiltinFormats.getBuiltinFormat("text");
		genCellStyle.setDataFormat((short) builtinFormat);
		return genCellStyle;
	}

	public static CellStyle getCellPlainStyle(Workbook workbook) {
		CellStyle genCellStyle = workbook.createCellStyle();
		genCellStyle.setFont(getCellFont(workbook));
		genCellStyle.setBorderBottom(BorderStyle.THIN);
		genCellStyle.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderRight(BorderStyle.THIN);
		genCellStyle.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderTop(BorderStyle.THIN);
		genCellStyle.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		genCellStyle.setBorderLeft(BorderStyle.THIN);
		genCellStyle.setLeftBorderColor(IndexedColors.BLACK1.getIndex());

		genCellStyle.setAlignment(HorizontalAlignment.CENTER_SELECTION);
		genCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		return genCellStyle;
	}

	public static CellStyle getHeaderCellStyle(Workbook workbook) {
		// Create a CellStyle with the font
		CellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setLeftBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setAlignment(HorizontalAlignment.CENTER_SELECTION);
		headerStyle.setFont(getHeaderCellFont(workbook));
		headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.index);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		return headerStyle;
	}

	public static CellStyle getHeaderCellStyleBlue(Workbook workbook) {
		// Create a CellStyle with the font
		CellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setLeftBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setAlignment(HorizontalAlignment.CENTER_SELECTION);
		Font headerFont = workbook.createFont();
		headerFont.setColor(IndexedColors.WHITE.getIndex());
		headerFont.setBold(true);
		headerStyle.setFont(headerFont);

		XSSFColor lightBlue = new XSSFColor(new byte[] { 38, 66, (byte) 110 }, new DefaultIndexedColorMap());
//		    lightBlue.setTint(0.5); 
		((XSSFCellStyle) headerStyle).setFillForegroundColor(lightBlue);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		return headerStyle;
	}

	public static CellStyle getHeaderCellStyle(Workbook workbook, Short color) {
		// Create a CellStyle with the font
		CellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setLeftBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setAlignment(HorizontalAlignment.CENTER_SELECTION);
		headerStyle.setFont(getHeaderCellFont(workbook));
		headerStyle.setFillForegroundColor(color);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		return headerStyle;
	}

	public static CellStyle getHeaderXssfCellStyle(Workbook workbook, XSSFColor customColor) {
		// Create a CellStyle with the font
		XSSFCellStyle headerStyle = (XSSFCellStyle) workbook.createCellStyle();
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBottomBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderRight(BorderStyle.THIN);
		headerStyle.setRightBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setTopBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setLeftBorderColor(IndexedColors.BLACK1.getIndex());
		headerStyle.setAlignment(HorizontalAlignment.CENTER_SELECTION);
		headerStyle.setFont(getHeaderCellFont(workbook));
		headerStyle.setFillForegroundColor(customColor);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		return headerStyle;
	}

	// ------------------------ Font
	public static Font getHeaderCellFont(Workbook workbook) {
		Font headerFont = workbook.createFont();
		headerFont.setBold(true);
		headerFont.setFontName("Calibri");
		headerFont.setFontHeightInPoints((short) 11);
		headerFont.setColor(IndexedColors.BLACK.getIndex());
		return headerFont;
	}

	public static Font getCellFont(Workbook workbook) {
		Font headerFont = workbook.createFont();
		headerFont.setFontName("Calibri");
		headerFont.setFontHeightInPoints((short) 10.5);
		headerFont.setColor(IndexedColors.BLACK.getIndex());
		return headerFont;
	}

	public static void createCellValue(XSSFRow createRow, int col, Integer cellValue, CellStyle cellStyle) {
		XSSFCell cell = createRow.createCell(col);
		cell.setCellValue(Utility.getDouble(cellValue));
		if (cellStyle != null)
			cell.setCellStyle(cellStyle);
	}

	public static void createCellValue(XSSFRow createRow, int col, LocalDate cellValue, CellStyle cellStyle) {
		XSSFCell cell = createRow.createCell(col);
		cell.setCellValue(cellValue);
		if (cellStyle != null)
			cell.setCellStyle(cellStyle);
	}

	public static void createCellValue(Row createRow, int cellnum, String value, CellStyle cellStyle) {
		Cell genCell = createRow.createCell(cellnum);
		genCell.setCellValue(Utility.trim(value));
		if (cellStyle != null)
			genCell.setCellStyle(cellStyle);
	}

	public static void createCellFormulaValue(Row createRow, int cellnum, String value, CellStyle cellStyle) {
		Cell genCell = createRow.createCell(cellnum);
		genCell.setCellFormula(Utility.trim(value));
		if (cellStyle != null)
			genCell.setCellStyle(cellStyle);
	}

	public static void updatSize(XSSFWorkbook xssfWorkbook, Set<String> headerCells) {

		try {
			Workbook workbook = xssfWorkbook;
			Sheet sheet = workbook.getSheetAt(0);
			for (int i = 0; i < headerCells.size(); i++) {
				sheet.autoSizeColumn(i);
			}
		} catch (Exception e) {
			log.info("Erorr in updating cell size");
		}
	}

	public static void updatSize(XSSFWorkbook xssfWorkbook, String[] headerCells) {

		try {
			Workbook workbook = xssfWorkbook;
			Sheet sheet = workbook.getSheetAt(0);
			for (int i = 0; i < headerCells.length; i++) {
				sheet.autoSizeColumn(i);
			}
		} catch (Exception e) {
			log.info("Erorr in updating cell size");
		}

	}

	public static void updatSizeAll(XSSFWorkbook xssfWorkbook, Set<String> headerCells) {

		try {
			Workbook workbook = xssfWorkbook;
			int numberOfSheets = workbook.getNumberOfSheets();
			for (int sNo = 0; sNo < numberOfSheets; sNo++) {
				Sheet sheet = workbook.getSheetAt(sNo);
				for (int i = 0; i < headerCells.size(); i++) {
					sheet.autoSizeColumn(i);
				}
			}

		} catch (Exception e) {
			log.info("Erorr in updating cell size");
		}
	}

	public static void updatSizeAll(XSSFWorkbook xssfWorkbook, int col) {

		try {
			Workbook workbook = xssfWorkbook;
			int numberOfSheets = workbook.getNumberOfSheets();
			for (int sNo = 0; sNo < numberOfSheets; sNo++) {
				Sheet sheet = workbook.getSheetAt(sNo);
				for (int i = 0; i < col; i++) {
					sheet.autoSizeColumn(i);
				}
			}

		} catch (Exception e) {
			log.info("Erorr in updating cell size : " + e);
		}
	}

	public static void updatSizeAll(Sheet sheet, int col) {

		try {
			for (int i = 0; i < col; i++) {
				sheet.autoSizeColumn(i);
			}
		} catch (Exception e) {
			log.info("Erorr in updating cell size : " + e);
		}
	}

	public static XSSFRow getRow(int row, XSSFSheet sheet) {

		XSSFRow xssfRow = null;
		try {
			xssfRow = sheet.getRow(row);
		} catch (Exception e) {
			xssfRow = sheet.createRow(row);
		}
		if (xssfRow == null)
			xssfRow = sheet.createRow(row);

		return xssfRow;
	}

}
