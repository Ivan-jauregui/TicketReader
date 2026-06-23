package org.example;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import java.io.File;

public class Main {
    public static void main(String[] args) {

        Tesseract tesseract = new Tesseract();

        tesseract.setDatapath("src/main/resources/tessdata");
        tesseract.setLanguage("spa");

        tesseract.setLanguage("spa");

        try {

            File archivoTicket = new File("src/main/resources/ticket_compra.jpeg");

            if (!archivoTicket.exists()) {
                System.err.println(" ERROR: No se encontró el archivo en: " + archivoTicket.getAbsolutePath());
                return;
            }

            String textoExtraido = tesseract.doOCR(archivoTicket);

            System.out.println("\n=== TEXTOTICKET ===");
            System.out.println(textoExtraido);

        } catch (TesseractException e) {
            System.err.println("Error de Tesseract: " + e.getMessage());
        }
    }
}