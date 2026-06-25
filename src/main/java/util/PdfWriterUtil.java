package util;

import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class PdfWriterUtil {

    public static void escribir(
            PDPageContentStream content,
            String texto,
            float x,
            float y,
            int tamanio)
            throws IOException {

        content.beginText();

        content.setFont(
                PDType1Font.HELVETICA,
                tamanio);
    
        float anchoTexto =
                PDType1Font.HELVETICA_BOLD
                        .getStringWidth(texto)
                / 1000 * tamanio;

        float centroX = x;

        float posicionX =
                centroX - (anchoTexto / 2);

        content.newLineAtOffset(posicionX, y);

        content.showText(texto);

        content.endText();
    }
}