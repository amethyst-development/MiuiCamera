package org.apache.poi.extractor;

import java.io.File;
import java.io.PrintStream;
import org.apache.poi.POITextExtractor;

/* JADX INFO: loaded from: classes7.dex */
public class CommandLineTextExtractor {
    public static String DIVIDER = "=======================";

    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("   CommandLineTextExtractor <filename> [filename] [filename]");
            System.exit(1);
        }
        for (String str : strArr) {
            PrintStream printStream2 = System.out;
            printStream2.println(DIVIDER);
            File file = new File(str);
            printStream2.println(file);
            POITextExtractor pOITextExtractorCreateExtractor = ExtractorFactory.createExtractor(file);
            POITextExtractor metadataTextExtractor = pOITextExtractorCreateExtractor.getMetadataTextExtractor();
            printStream2.println("   " + DIVIDER);
            printStream2.println(metadataTextExtractor.getText());
            printStream2.println("   " + DIVIDER);
            printStream2.println(pOITextExtractorCreateExtractor.getText());
            printStream2.println(DIVIDER);
        }
    }
}
