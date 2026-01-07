package tests;

import com.codeborne.pdftest.PDF;
import com.codeborne.pdftest.assertj.PdfSoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Проверка pdf-файла из zip")
public class PdfParsingFromZipTest {
        private final ClassLoader cl = tests.PdfParsingFromZipTest.class.getClassLoader();


        @Test
        @DisplayName("Проверка имени pdf-файла")
        void pdfParsingNameTest() throws Exception {
            try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
                ZipEntry entry;
                boolean zipHavePdf = false;

                while ((entry = zis.getNextEntry()) != null) {
                    String pdfName = entry.getName();
                    if (entry.getName().endsWith(".pdf")) {
                        zipHavePdf = true;
                        assertEquals("pdf.pdf", pdfName);
                        break;
                    }
                }
                assertTrue(zipHavePdf, "PDF-файл не найден");
            }
        }

    @Test
    @DisplayName("Проверка размера pdf-файла")
    void pdfParsingSizeTest() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHavePdf = false;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".pdf")) {
                    zipHavePdf = true;
                    PDF pdf = new PDF(zis);
                    assertEquals(2, pdf.numberOfPages);
                    break;
                }
            }
            assertTrue(zipHavePdf, "PDF-файл не найден");
        }
    }

    @Test
    @DisplayName("Проверка данных pdf-файла")
    void csvParsingDataTes() throws Exception {
        try (ZipInputStream zis = new ZipInputStream(Objects.requireNonNull(cl.getResourceAsStream("test.zip")))) {
            ZipEntry entry;
            boolean zipHavePdf = false;

            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().endsWith(".pdf")) {
                    zipHavePdf = true;
                    PDF pdf = new PDF(zis);
                    PdfSoftAssertions softly = new PdfSoftAssertions();
                    softly.assertThat(pdf).containsExactText("Контрольные вопросы");
                    softly.assertThat(pdf).containsExactText("Верификация");
                    softly.assertThat(pdf).containsExactText("Валидация");
                    break;
                }
            }
            assertTrue(zipHavePdf, "PDF-файл не найден");
        }
    }
}
