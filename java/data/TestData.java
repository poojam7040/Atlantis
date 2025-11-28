package data;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class TestData {


	public static Map<String, Long> readExcelToHashMap(String filePath, String sheetName) {
		Map<String, Long> dataMap = new HashMap<>();

		try (FileInputStream fis = new FileInputStream(filePath);
				Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheet(sheetName);
			Iterator<Row> rows = sheet.iterator();
//			rows.next(); // Skip header

			
			
			while (rows.hasNext()) {
				Row row = rows.next();
				Cell keyCell = row.getCell(0); // Username
				Cell valueCell = row.getCell(1); // Password

				String key = keyCell.getStringCellValue();
	//			String value = new String().valueOf(valueCell.getStringCellValue());
				long value =  (long) valueCell.getNumericCellValue();

				dataMap.put(key, value);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		return dataMap;
	}

	public static void main(String[] args) {
		String filePath = "C:\\Users\\POOJA\\Desktop\\TestData.xlsx";
		String sheetName = "Sheet1";

		Map<String, Long> loginData = readExcelToHashMap(filePath, sheetName);

		// Print the data
		for (Map.Entry<String, Long> entry : loginData.entrySet()) {
			System.out.println("Username: " + entry.getKey() + ", Password: " + entry.getValue());
		}
	}


}
