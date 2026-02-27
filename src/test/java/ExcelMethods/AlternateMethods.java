package ExcelMethods;


import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class AlternateMethods {
    public static void main(String[] args) throws IOException {
        FileInputStream fi=new FileInputStream("D:/EmployeeData.xlsx");
        XSSFWorkbook wb=new XSSFWorkbook(fi);
        XSSFSheet ws= wb.getSheet("admin");
        int rowCount= ws.getLastRowNum();

        for (int i=1;i<rowCount;i++){
            XSSFRow row= ws.getRow(i);
            for (int j=0;j<row.getLastCellNum();j++){
                XSSFCell cell=row.getCell(j);
                System.out.print(cell.toString()+" ");
            }
            System.out.println();
        }
        fi.close();
        wb.close();
    }
}
