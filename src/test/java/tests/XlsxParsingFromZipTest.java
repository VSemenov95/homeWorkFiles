package tests;

import com.codeborne.xlstest.XLS;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static com.codeborne.xlstest.XLS.containsText;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class XlsxParsingFromZipTest {
    private final ClassLoader cl = tests.PdfParsingFromZipTest.class.getClassLoader();

    @Test
    @DisplayName("Проверка имени xls-файла")
    void xlsxParsingNameTest() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHaveXls = false;

            while ((entry = zis.getNextEntry()) != null) {
                String xlsxName = entry.getName();
                if (entry.getName().endsWith(".xlsx")) {
                    zipHaveXls = true;
                    assertEquals("xlsx.xlsx", xlsxName);
                    break;
                }
            }
            assertTrue(zipHaveXls, "XLSX-файл не найден");
        }
    }

    @Test
    @DisplayName("Проверка размера xlsx-файла")
    void xlsParsingSizeTest() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHaveXls = false;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".xlsx")) {
                    zipHaveXls = true;
                    XLS xls = new XLS(zis);
                    assertEquals(1, xls.excel.getNumberOfSheets());
                    break;
                }
            }
            assertTrue(zipHaveXls, "XLSX-файл не найден");
        }
    }

    @Test
    @DisplayName("Проверка данных xlsx-файла")
    void pdfParsingSizeTest() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHaveXls = false;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".xlsx")) {
                    zipHaveXls = true;
                    XLS xls = new XLS(zis);
                    assertThat(xls,containsText("Ключ"));
                    assertThat(xls,containsText("Название"));
                    assertThat(xls,containsText("Спринт"));
                    break;
                }
            }
            assertTrue(zipHaveXls, "XLSX-файл не найден");
        }
    }
}
