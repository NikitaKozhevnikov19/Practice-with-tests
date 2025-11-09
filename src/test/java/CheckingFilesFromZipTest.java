import com.codeborne.pdftest.PDF;
import com.codeborne.xlstest.XLS;
import com.opencsv.CSVReader;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static com.codeborne.pdftest.assertj.Assertions.assertThat;

public class CheckingFilesFromZipTest {
    @Test
    void readFilesFromZipTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("files.zip");
             ZipInputStream zis = new ZipInputStream(is)) {

            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                String fileName = entry.getName();

                if (fileName.endsWith(".pdf")) {
                    PDF pdf = new PDF(zis);
                    assertThat(pdf.text).contains("Example PDF for Java test");
                } else if (fileName.endsWith(".xlsx")) {
                    XLS xls = new XLS(zis);
                    String firstCell = xls.excel.getSheetAt(0).getRow(0).getCell(0).getStringCellValue();
                    assertThat(firstCell).isEqualTo("Name");
                } else if (fileName.endsWith(".csv")) {
                    CSVReader reader = new CSVReader(new InputStreamReader(zis));
                    List<String[]> data = reader.readAll();
                    assertThat(data.get(0)[0]).isEqualTo("id");
                }
            }
        }
    }
}



