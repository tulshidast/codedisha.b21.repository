package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DemoUtil {

	public static String getValue(String key) {

		File file = new File("src/test/resources/globalData/data.properties");
		FileInputStream fileInputStream;
		Properties properties = null;
		try {
			fileInputStream = new FileInputStream(file);
			properties = new Properties();
			properties.load(fileInputStream);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return properties.getProperty(key);
	}

	public static ArrayList<ArrayList<Object>> readExcelData() {

		File file = new File("src/test/resources/userRegistrationData/userregistration.xlsx");

		XSSFWorkbook xssfWorkbook;

		ArrayList<ArrayList<Object>> userData = new ArrayList<ArrayList<Object>>();

		try {
			xssfWorkbook = new XSSFWorkbook(file);
			XSSFSheet xssfSheet = xssfWorkbook.getSheet("urdata");
			int lastNumberRow = xssfSheet.getLastRowNum();

			for (int i = 1; i <= lastNumberRow; i++) {

				XSSFRow xssfRow = xssfSheet.getRow(i);

				ArrayList<Object> rData = new ArrayList<Object>();
				rData.clear();

				int lastCellNumber = xssfRow.getLastCellNum();

				for (int j = 0; j < lastCellNumber; j++) {
					XSSFCell xssfCell = xssfRow.getCell(j);

					if (xssfCell.getCellType() == CellType.STRING) {
						String sCellValue = xssfCell.getStringCellValue();
						rData.add(sCellValue);
					}
					if (xssfCell.getCellType() == CellType.NUMERIC) {
						double numericCellValue = xssfCell.getNumericCellValue();
						rData.add(numericCellValue);

					}
					if (xssfCell.getCellType() == CellType.ERROR) {
						byte errorCellValue = xssfCell.getErrorCellValue();
						rData.add(errorCellValue);
					}
				}

				userData.add(rData);

			}

		} catch (InvalidFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return userData;
	}

	public static void selectOptionFromDropdown(WebElement dropdownElement, String optionToBeSelected) {
		Select select = new Select(dropdownElement);
		select.selectByVisibleText(optionToBeSelected);
	}

	public static ArrayList<Object> readExcelData(String sheetName, int rowNumber) {

		File file = new File("src/test/resources/userRegistrationData/userregistration.xlsx");

		XSSFWorkbook xssfWorkbook;

		ArrayList<Object> userData = new ArrayList<Object>();

		try {
			xssfWorkbook = new XSSFWorkbook(file);
			XSSFSheet xssfSheet = xssfWorkbook.getSheet(sheetName);

			XSSFRow xssfRow = xssfSheet.getRow(rowNumber);

			int lastCellNumber = xssfRow.getLastCellNum();

			for (int j = 0; j < lastCellNumber; j++) {
				XSSFCell xssfCell = xssfRow.getCell(j);

				if (xssfCell.getCellType() == CellType.STRING) {
					String sCellValue = xssfCell.getStringCellValue();
					userData.add(sCellValue);
				}
				if (xssfCell.getCellType() == CellType.NUMERIC) {
					double numericCellValue = xssfCell.getNumericCellValue();
					userData.add(numericCellValue);

				}
				if (xssfCell.getCellType() == CellType.ERROR) {
					byte errorCellValue = xssfCell.getErrorCellValue();
					userData.add(errorCellValue);
				}
			}

		} catch (InvalidFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return userData;
	}

	public static List<String> getAllOptionsFromDropdown(WebElement dropdown) {
		List<String> dropdownOptions = new ArrayList<String>();
		Select select = new Select(dropdown);
		List<WebElement> allOptions = select.getOptions();
		for (WebElement option : allOptions) {
			dropdownOptions.add(option.getText());
		}
		return dropdownOptions;
	}

}
