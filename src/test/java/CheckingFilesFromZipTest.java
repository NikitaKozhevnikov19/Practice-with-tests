import com.codeborne.pdftest.PDF;
import com.codeborne.xlstest.XLS;
import com.opencsv.CSVReader;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static com.codeborne.pdftest.assertj.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.fail;

public class CheckingFilesFromZipTest {

    private byte[] readEntryBytes(ZipInputStream zis) throws Exception {
        return zis.readAllBytes();
    }

    @Test
    void readPdfFromZipTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("files.zip");
             ZipInputStream zis = new ZipInputStream(is)) {

            ZipEntry entry;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".pdf")) {

                    byte[] bytes = readEntryBytes(zis);
                    PDF pdf = new PDF(new ByteArrayInputStream(bytes));

                    assertThat(pdf.text).contains("Example PDF for Java test");
                    return;  // файл найден и проверен
                }
            }

            fail("PDF file not found in zip");
        }
    }

    @Test
    void readXlsxFromZipTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("files.zip");
             ZipInputStream zis = new ZipInputStream(is)) {

            ZipEntry entry;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".xlsx")) {

                    byte[] bytes = readEntryBytes(zis);
                    XLS xls = new XLS(new ByteArrayInputStream(bytes));

                    String firstCell = xls.excel.getSheetAt(0).getRow(0).getCell(0).getStringCellValue();
                    assertThat(firstCell).isEqualTo("Name");
                    return;
                }
            }

            fail("XLSX file not found in zip");
        }
    }

    @Test
    void readCsvFromZipTest() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("files.zip");
             ZipInputStream zis = new ZipInputStream(is)) {

            ZipEntry entry;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".csv")) {

                    byte[] bytes = readEntryBytes(zis);

                    CSVReader reader =
                            new CSVReader(new InputStreamReader(new ByteArrayInputStream(bytes)));

                    List<String[]> data = reader.readAll();
                    assertThat(data.get(0)[0]).isEqualTo("id");
                    return;
                }
            }

            fail("CSV file not found in zip");
        }
    }
}



