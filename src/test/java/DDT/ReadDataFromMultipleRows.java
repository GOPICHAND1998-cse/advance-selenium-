package DDT;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

public class ReadDataFromMultipleRows {
    public static void main(String[] args) throws Throwable{
        FileInputStream fis=new FileInputStream("./src/test/resources/exceladvselelenium.xlsx");
        Workbook wb= WorkbookFactory.create(fis);
        Sheet sh=wb.getSheet("campaign1");
        int rowcount=sh.getLastRowNum();
        System.out.println(rowcount);
        for(int row=1;row<=rowcount;row++)
        {
            String prodcategory=sh.getRow(row).getCell(0).getStringCellValue();
            String prodname=sh.getRow(row).getCell(1).getStringCellValue();
            System.out.println(prodcategory+"====="+prodname);
        }
    }
}
