package util;

import model.Resep;

// PDFBox 3.0.1
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportUtil {

    // =====================================================================
    // EXPORT KE TXT
    // =====================================================================
    public static void exportToTxt(List<Resep> list, File file) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Resep r : list) {
                bw.write("=== RESEP ==="); bw.newLine();
                bw.write("Judul    : " + safe(r.getJudul())); bw.newLine();
                bw.write("Kategori : " + safe(r.getKategori())); bw.newLine();
                bw.write("Bahan    : "); bw.newLine();
                bw.write(safe(r.getBahan())); bw.newLine();
                bw.write("Langkah  : "); bw.newLine();
                bw.write(safe(r.getLangkah())); bw.newLine();
                bw.newLine();
            }
        }
    }


    public static void exportToJson(List<Resep> list, File file) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("[");
            for (int i = 0; i < list.size(); i++) {
                Resep r = list.get(i);

                bw.write("{");
                bw.write("\"id\":" + r.getId() + ",");
                bw.write("\"judul\":" + jq(r.getJudul()) + ",");
                bw.write("\"kategori\":" + jq(r.getKategori()) + ",");
                bw.write("\"bahan\":" + jq(r.getBahan()) + ",");
                bw.write("\"langkah\":" + jq(r.getLangkah()));
                bw.write("}");

                if (i < list.size() - 1)
                    bw.write(",");
            }
            bw.write("]");
        }
    }


    public static void exportToPdf(List<Resep> list, File file) throws Exception {

        float MARGIN_X = 50f;
        float START_Y = 740f;
        float LEADING = 14f;
        float BOTTOM_MARGIN = 80f;

        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage(PDRectangle.LETTER);
            doc.addPage(page);

            PDPageContentStream cs = new PDPageContentStream(
                    doc,
                    page,
                    PDPageContentStream.AppendMode.OVERWRITE,
                    false
            );

            float y = START_Y;

            // ================= HEADER ==================
            cs.beginText();
            cs.newLineAtOffset(MARGIN_X, y);
            cs.showText(escape("DAFTAR RESEP MASAKAN"));
            cs.endText();

            y -= (LEADING * 2);

            // ================= ISI RESEP ==================
            for (Resep r : list) {

                // Tinggi minimal 5 baris
                float needed = LEADING * 5;

                if (y - needed < BOTTOM_MARGIN) {
                    cs.close();
                    page = new PDPage(PDRectangle.LETTER);
                    doc.addPage(page);
                    cs = new PDPageContentStream(
                            doc,
                            page,
                            PDPageContentStream.AppendMode.OVERWRITE,
                            false
                    );
                    y = START_Y;
                }

                // Judul
                writeLine(cs, MARGIN_X, y, "Judul    : " + safe(r.getJudul()));
                y -= LEADING;

                // Kategori
                writeLine(cs, MARGIN_X, y, "Kategori : " + safe(r.getKategori()));
                y -= LEADING;

                // Bahan (ringkas)
                writeLine(cs, MARGIN_X, y, "Bahan    : " + firstLine(r.getBahan(), 130));
                y -= LEADING;

                // Langkah (ringkas)
                writeLine(cs, MARGIN_X, y, "Langkah  : " + firstLine(r.getLangkah(), 130));
                y -= LEADING;

                // Separator
                writeLine(cs, MARGIN_X, y, "----------------------------------------------");
                y -= (LEADING + 4);
            }

            cs.close();
            doc.save(file);
        }
    }

    // =====================================================================
    // UTIL UNTUK NULIS BARIS DENGAN POSISI ABSOLUT (AMAN)
    // =====================================================================
    private static void writeLine(PDPageContentStream cs, float x, float y, String text) throws IOException {
        cs.beginText();
        cs.showText(escape(text));
        cs.endText();
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("(", "\\(")
                .replace(")", "\\)");
    }

    private static String safe(String s) {
        if (s == null) return "";
        return s.replace("\r", " ").replace("\n", " ");
    }

    private static String jq(String s) {
        if (s == null) return "null";
        return "\"" + s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n") + "\"";
    }

    private static String firstLine(String s, int max) {
        if (s == null) return "";
        String line = s.split("\\R")[0];
        return (line.length() > max) ? line.substring(0, max) + "..." : line;
    }
}
