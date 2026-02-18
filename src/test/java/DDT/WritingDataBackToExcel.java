package DDT;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class WritingDataBackToExcel {
    public static void main(String[] args) throws Throwable{
        FileInputStream fis1=new FileInputStream("./src/test/resources/exceladvselelenium.xlsx");
        Workbook wb= WorkbookFactory.create(fis1);
        Sheet sh=wb.getSheet("campaign1");
        Row r=sh.getRow(1);
        Cell c=r.createCell(5);
        c.setCellValue("Tester");
        FileOutputStream fos=new FileOutputStream("./src/test/resources/exceladvselelenium.xlsx");
        wb.write(fos);
        wb.close();
    }
}
