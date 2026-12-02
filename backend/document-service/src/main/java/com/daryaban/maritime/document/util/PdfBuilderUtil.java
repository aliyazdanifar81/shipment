package com.daryaban.maritime.document.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Generates structurally valid single-page PDF 1.4 documents for seeded maritime laws
 * so inline browser previews and downloads work out of the box without external libraries.
 */
public final class PdfBuilderUtil {

    private PdfBuilderUtil() {
    }

    public static void writeSimplePdf(Path outputPath, String title, String reference, List<String> lines)
            throws IOException {
        Files.createDirectories(outputPath.getParent());

        StringBuilder contentStream = new StringBuilder();
        contentStream.append("BT\n");
        contentStream.append("/F1 16 Tf\n");
        contentStream.append("56 760 Td\n");
        contentStream.append("(").append(escapePdfText(title)).append(") Tj\n");
        contentStream.append("/F1 10 Tf\n");
        contentStream.append("0 -22 Td\n");
        contentStream.append("(").append(escapePdfText(reference)).append(") Tj\n");
        contentStream.append("0 -20 Td\n");
        contentStream.append("(Daryaban Maritime & Shipping Law Firm - Legal Document Bank) Tj\n");
        contentStream.append("/F1 11 Tf\n");
        contentStream.append("0 -24 Td\n");

        for (String line : lines) {
            contentStream.append("(").append(escapePdfText(line)).append(") Tj\n");
            contentStream.append("0 -18 Td\n");
        }
        contentStream.append("ET\n");

        byte[] streamBytes = contentStream.toString().getBytes(StandardCharsets.US_ASCII);

        List<byte[]> objects = new ArrayList<>();
        objects.add("1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n".getBytes(StandardCharsets.US_ASCII));
        objects.add("2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n".getBytes(StandardCharsets.US_ASCII));
        objects.add(
                ("3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] "
                        + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n")
                        .getBytes(StandardCharsets.US_ASCII));
        objects.add(
                "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n"
                        .getBytes(StandardCharsets.US_ASCII));

        ByteArrayOutputStream obj5 = new ByteArrayOutputStream();
        obj5.write(("5 0 obj\n<< /Length " + streamBytes.length + " >>\nstream\n")
                .getBytes(StandardCharsets.US_ASCII));
        obj5.write(streamBytes);
        obj5.write("endstream\nendobj\n".getBytes(StandardCharsets.US_ASCII));
        objects.add(obj5.toByteArray());

        ByteArrayOutputStream pdf = new ByteArrayOutputStream();
        pdf.write("%PDF-1.4\n".getBytes(StandardCharsets.US_ASCII));

        List<Integer> offsets = new ArrayList<>();
        for (byte[] obj : objects) {
            offsets.add(pdf.size());
            pdf.write(obj);
        }

        int xrefOffset = pdf.size();
        pdf.write(("xref\n0 " + (objects.size() + 1) + "\n").getBytes(StandardCharsets.US_ASCII));
        pdf.write("0000000000 65535 f \n".getBytes(StandardCharsets.US_ASCII));
        for (int offset : offsets) {
            pdf.write(String.format(Locale.ROOT, "%010d 00000 n \n", offset).getBytes(StandardCharsets.US_ASCII));
        }

        pdf.write(("trailer\n<< /Size " + (objects.size() + 1) + " /Root 1 0 R >>\nstartxref\n"
                + xrefOffset + "\n%%EOF\n").getBytes(StandardCharsets.US_ASCII));

        Files.write(outputPath, pdf.toByteArray());
    }

    private static String escapePdfText(String input) {
        if (input == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (c < 32 || c > 126) {
                sb.append(' ');
            } else if (c == '\\' || c == '(' || c == ')') {
                sb.append('\\').append(c);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
