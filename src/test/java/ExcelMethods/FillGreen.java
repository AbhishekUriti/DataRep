package ExcelMethods;

import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FillGreen {
    public static void main(String[] args) throws IOException {
        FileInputStream fi=new FileInputStream("D:/EmployeeData.xlsx");
        XSSFWorkbook wb=new XSSFWorkbook(fi);
        XSSFSheet ws= wb.getSheet("admin");
        int rowCount= ws.getLastRowNum();
        for (int i=1;i<rowCount;i++){
            String fname=ws.getRow(i).getCell(0).getStringCellValue();
            String mname=ws.getRow(i).getCell(1).getStringCellValue();
            String lname=ws.getRow(i).getCell(2).getStringCellValue();
            int eid=(int)ws.getRow(i).getCell(3).getNumericCellValue();
            System.out.println(fname+" "+mname+" "+lname+" "+eid);
            ws.getRow(i).createCell(4).setCellValue("Fail");

            XSSFCellStyle style=wb.createCellStyle();
            XSSFFont font=wb.createFont();
            font.setBold(true);
            style.setFont(font);
            style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            ws.getRow(i).getCell(4).setCellStyle(style);
        }
        fi.close();
        FileOutputStream fo=new FileOutputStream("D:/MyResultsColor1.xlsx");
        wb.write(fo);
        fo.close();
        wb.close();
    }
}
