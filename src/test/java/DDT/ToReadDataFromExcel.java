package DDT;
import java.io.FileNotFoundException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import java.io.FileInputStream;

public class ToReadDataFromExcel {
    public static void main(String[] args)throws Throwable {
        FileInputStream fis=new FileInputStream("./src/test/resources/exceladvselelenium.xlsx");
        Workbook wb= WorkbookFactory.create(fis);
        Sheet sh=wb.getSheet("Campaign");
        String campname=sh.getRow(1).getCell(2).getStringCellValue();
        //give single quote to consider as string
        String size=sh.getRow(1).getCell(3).getStringCellValue();
        System.out.println(campname);
        System.out.println(size);
    }
}
