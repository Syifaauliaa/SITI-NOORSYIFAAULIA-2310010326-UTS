package util;

import model.Resep;

import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class ImportUtil {
    public static List<Resep> importFromTxt(File f) throws IOException {
        List<Resep> out = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String l; while((l=br.readLine())!=null) { sb.append(l).append("\n"); }
        }
        String content = sb.toString();
        String[] blocks = content.split("===RESEP===");
        for (String blk : blocks) {
            blk = blk.trim();
            if (blk.isEmpty()) continue;
            String[] lines = blk.split("\\R");
            String judul = ""; String kategori = ""; StringBuilder bahan = new StringBuilder(); StringBuilder langkah = new StringBuilder();
            String mode = "";
            for (String line : lines) {
                if (line.startsWith("Judul:")) { judul = line.substring("Judul:".length()).trim(); continue; }
                if (line.startsWith("Kategori:")) { kategori = line.substring("Kategori:".length()).trim(); continue; }
                if (line.equals("Bahan:")) { mode="BAHAN"; continue; }
                if (line.equals("LANGKAH:")) { mode="LANGKAH"; continue; }
                if ("BAHAN".equals(mode)) bahan.append(line).append(System.lineSeparator());
                else if ("LANGKAH".equals(mode)) langkah.append(line).append(System.lineSeparator());
            }
            if (!judul.isEmpty()) out.add(new Resep(judul, kategori, bahan.toString().trim(), langkah.toString().trim()));
        }
        return out;
    }
}
