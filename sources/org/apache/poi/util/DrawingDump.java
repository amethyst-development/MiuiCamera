package org.apache.poi.util;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public class DrawingDump {
    public static void main(String[] strArr) throws IOException {
        HSSFWorkbook hSSFWorkbook = new HSSFWorkbook(new POIFSFileSystem(new FileInputStream(strArr[0])));
        System.out.println("Drawing group:");
        hSSFWorkbook.dumpDrawingGroupRecords(true);
        for (int i10 = 1; i10 <= hSSFWorkbook.getNumberOfSheets(); i10++) {
            System.out.println("Sheet " + i10 + ":");
            hSSFWorkbook.getSheetAt(i10 + (-1)).dumpDrawingRecords(true);
        }
    }
}
