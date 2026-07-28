package utils;

//import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	// public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;
	//String path;

	/*
	 * public ExcelUtility(String path) { this.path=path; }
	 */

	// CHANGED: store file name instead of full path
	String fileName;

	// CHANGED: constructor now accepts file name only
	public ExcelUtility(String fileName) {
		this.fileName = fileName;
	}

	/*
	 * public int getRowCount(String sheetName) throws IOException { fi=new
	 * FileInputStream(path); workbook=new XSSFWorkbook(fi);
	 * sheet=workbook.getSheet(sheetName); int rowcount=sheet.getLastRowNum();
	 * workbook.close(); fi.close(); return rowcount; }
	 * 
	 * public int getCellCount(String sheetName,int rownum) throws IOException {
	 * fi=new FileInputStream(path); workbook=new XSSFWorkbook(fi);
	 * sheet=workbook.getSheet(sheetName); row=sheet.getRow(rownum); int
	 * cellcount=row.getLastCellNum(); workbook.close(); fi.close(); return
	 * cellcount; }
	 * 
	 * 
	 * public String getCellData(String sheetName,int rownum,int colnum) throws
	 * IOException { fi=new FileInputStream(path); workbook=new XSSFWorkbook(fi);
	 * sheet=workbook.getSheet(sheetName); row=sheet.getRow(rownum);
	 * cell=row.getCell(colnum);
	 * 
	 * DataFormatter formatter = new DataFormatter(); String data; try{ data =
	 * formatter.formatCellValue(cell); //Returns the formatted value of a cell as a
	 * String regardless of the cell type. } catch(Exception e) { data=""; }
	 * workbook.close(); fi.close(); return data; }
	 * 
	 * public void setCellData(String sheetName,int rownum,int colnum,String data)
	 * throws IOException { File xlfile=new File(path); if(!xlfile.exists()) // If
	 * file not exists then create new file { workbook=new XSSFWorkbook(); fo=new
	 * FileOutputStream(path); workbook.write(fo); }
	 * 
	 * fi=new FileInputStream(path); workbook=new XSSFWorkbook(fi);
	 * 
	 * if(workbook.getSheetIndex(sheetName)==-1) // If sheet not exists then create
	 * new Sheet workbook.createSheet(sheetName);
	 * sheet=workbook.getSheet(sheetName);
	 * 
	 * if(sheet.getRow(rownum)==null) // If row not exists then create new Row
	 * sheet.createRow(rownum); row=sheet.getRow(rownum);
	 * 
	 * cell=row.createCell(colnum); cell.setCellValue(data); fo=new
	 * FileOutputStream(path); workbook.write(fo); workbook.close(); fi.close();
	 * fo.close(); } }
	 */
	// CHANGED: read using classpath
	private XSSFWorkbook loadWorkbook() throws IOException {

		InputStream is = ExcelUtility.class.getClassLoader().getResourceAsStream("ExcelData/" + fileName);

		if (is == null) {
			throw new RuntimeException("Excel file not found in src/test/resources/ExcelData");
		}

		return new XSSFWorkbook(is);
	}

	public int getRowCount(String sheetName) throws IOException {

		workbook = loadWorkbook(); // CHANGED
		sheet = workbook.getSheet(sheetName);

		int rowcount = sheet.getLastRowNum();
		workbook.close();

		return rowcount;
	}

	public int getCellCount(String sheetName, int rownum) throws IOException {

		workbook = loadWorkbook(); // CHANGED
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);

		int cellcount = row.getLastCellNum();
		workbook.close();

		return cellcount;
	}

	public String getCellData(String sheetName, int rownum, int colnum) throws IOException {

		workbook = loadWorkbook(); // CHANGED
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);

		DataFormatter formatter = new DataFormatter();
		String data;

		try {
			data = formatter.formatCellValue(cell);
		} catch (Exception e) {
			data = "";
		}

		workbook.close();
		return data;
	}
}
