package org.apache.poi.hssf.dev;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintStream;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

/* JADX INFO: loaded from: classes7.dex */
public class ReSave {
    public static void main(String[] strArr) throws Exception {
        boolean z4 = false;
        for (String str : strArr) {
            if (str.equals("-dg")) {
                z4 = true;
            } else {
                PrintStream printStream = System.out;
                printStream.print("reading " + str + "...");
                FileInputStream fileInputStream = new FileInputStream(str);
                HSSFWorkbook hSSFWorkbook = new HSSFWorkbook(fileInputStream);
                fileInputStream.close();
                printStream.println("done");
                for (int i10 = 0; i10 < hSSFWorkbook.getNumberOfSheets(); i10++) {
                    HSSFSheet sheetAt = hSSFWorkbook.getSheetAt(i10);
                    if (z4) {
                        sheetAt.getDrawingPatriarch();
                    }
                }
                String strReplace = str.replace(".xls", "-saved.xls");
                PrintStream printStream2 = System.out;
                printStream2.print("saving to " + strReplace + "...");
                FileOutputStream fileOutputStream = new FileOutputStream(strReplace);
                hSSFWorkbook.write(fileOutputStream);
                fileOutputStream.close();
                printStream2.println("done");
            }
        }
    }
}
