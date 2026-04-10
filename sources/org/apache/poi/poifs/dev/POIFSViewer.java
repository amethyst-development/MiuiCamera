package org.apache.poi.poifs.dev;

import A.C0594m2;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public class POIFSViewer {
    public static void main(String[] strArr) {
        if (strArr.length < 0) {
            System.err.println("Must specify at least one file to view");
            System.exit(1);
        }
        boolean z4 = strArr.length > 1;
        for (String str : strArr) {
            viewFile(str, z4);
        }
    }

    private static void viewFile(String str, boolean z4) {
        if (z4) {
            StringBuffer stringBufferJ = C0594m2.j(".");
            for (int i10 = 0; i10 < str.length(); i10++) {
                stringBufferJ.append("-");
            }
            stringBufferJ.append(".");
            PrintStream printStream = System.out;
            printStream.println(stringBufferJ);
            printStream.println("|" + str + "|");
            printStream.println(stringBufferJ);
        }
        try {
            Iterator it = POIFSViewEngine.inspectViewable(new POIFSFileSystem(new FileInputStream(str)), true, 0, "  ").iterator();
            while (it.hasNext()) {
                System.out.print(it.next());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
