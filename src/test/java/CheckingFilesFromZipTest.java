import com.codeborne.pdftest.PDF;
import com.codeborne.xlstest.XLS;
import com.opencsv.CSVReader;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static com.codeborne.pdftest.assertj.Assertions.assertThat;

public class CheckingFilesFromZipTest {

    @Test
    void readPdfFromZipTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("files.zip");
             ZipInputStream zis = new ZipInputStream(is)) {

            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".pdf")) {
                    PDF pdf = new PDF(zis);
                    assertThat(pdf.text).contains("Example PDF for Java test");
                    return; // тест найден – выходим
                }
            }
            throw new AssertionError("PDF file not found in zip");
        }
    }

    @Test
    void readXlsxFromZipTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("files.zip");
             ZipInputStream zis = new ZipInputStream(is)) {

            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".xlsx")) {
                    XLS xls = new XLS(zis);
                    String firstCell = xls.excel.getSheetAt(0).getRow(0).getCell(0).getStringCellValue();
                    assertThat(firstCell).isEqualTo("Name");
                    return;
                }
            }
            throw new AssertionError("XLSX file not found in zip");
        }
    }

    @Test
    void readCsvFromZipTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("files.zip");
             ZipInputStream zis = new ZipInputStream(is)) {

            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".csv")) {
                    CSVReader reader = new CSVReader(new InputStreamReader(zis));
                    List<String[]> data = reader.readAll();
                    assertThat(data.get(0)[0]).isEqualTo("id");
                    return;
                }
            }
            throw new AssertionError("CSV file not found in zip");
        }
    }
}



