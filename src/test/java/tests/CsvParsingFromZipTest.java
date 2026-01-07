package tests;

import com.opencsv.CSVReader;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Проверка csv-файла из zip")
public class CsvParsingFromZipTest {
    private final ClassLoader cl = CsvParsingFromZipTest.class.getClassLoader();


    @Test
    @DisplayName("Проверка имени csv-файла")
    void csvParsingNameTest() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHaveCsv = false;

            while ((entry = zis.getNextEntry()) != null) {
                String csvName = entry.getName();
                if (entry.getName().endsWith(".csv")) {
                    zipHaveCsv = true;
                    assertEquals("csv.csv", csvName);
                    break;
                }
            }
            assertTrue(zipHaveCsv, "CSV-файл не найден");
        }
    }

    @Test
    @DisplayName("Проверка размера csv-файла")
    void csvParsingSizeTest() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHaveCsv = false;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".csv")) {
                    zipHaveCsv = true;
                    InputStreamReader csv = new InputStreamReader(zis, StandardCharsets.UTF_8);
                    CSVReader reader = new CSVReader(csv);
                    List<String[]> data = reader.readAll();

                    assertEquals(14, data.size());
                }
            }
            assertTrue(zipHaveCsv, "CSV-файл не найден");
        }
    }

    @Test
    @DisplayName("Проверка данных csv-файла")
    void csvParsingDataTes() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHaveCsv = false;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".csv")) {
                    zipHaveCsv = true;
                    InputStreamReader csv = new InputStreamReader(zis, StandardCharsets.UTF_8);
                    CSVReader reader = new CSVReader(csv);
                    List<String[]> data = reader.readAll();

                    assertArrayEquals(new String[]{"Column1;Column2;Column3;Column4;Column5;Column6;Column7;Column8;Column9"}, data.get(0), "Ошибка в 1-ой строке");
                    assertArrayEquals(new String[]{"Demand;DoD;Comment;Restrictions;Estimate;;Implementation;Development;Comments on the requirements"}, data.get(1),"Ошибка во 2-ой строке");

                }
            }
            assertTrue(zipHaveCsv, "CSV-файл не найден");
        }
    }
}

