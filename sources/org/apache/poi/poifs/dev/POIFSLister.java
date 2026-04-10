package org.apache.poi.poifs.dev;

import androidx.constraintlayout.core.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentNode;
import org.apache.poi.poifs.filesystem.Entry;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public class POIFSLister {
    public static void displayDirectory(DirectoryNode directoryNode, String str, boolean z4) {
        String str2;
        PrintStream printStream = System.out;
        StringBuilder sbG = a.g(str);
        sbG.append(directoryNode.getName());
        sbG.append(" -");
        printStream.println(sbG.toString());
        String str3 = str + "  ";
        Iterator<Entry> entries = directoryNode.getEntries();
        boolean z7 = false;
        while (entries.hasNext()) {
            Entry next = entries.next();
            if (next instanceof DirectoryNode) {
                displayDirectory((DirectoryNode) next, str3, z4);
            } else {
                DocumentNode documentNode = (DocumentNode) next;
                String name = documentNode.getName();
                if (name.charAt(0) < '\n') {
                    name = name.substring(1) + " <" + ("(0x0" + ((int) name.charAt(0)) + ")" + name.substring(1)) + ">";
                }
                if (z4) {
                    str2 = " [" + documentNode.getSize() + " / 0x" + Integer.toHexString(documentNode.getSize()) + "]";
                } else {
                    str2 = "";
                }
                System.out.println(str3 + name + str2);
            }
            z7 = true;
        }
        if (z7) {
            return;
        }
        System.out.println(str3 + "(no children)");
    }

    public static void main(String[] strArr) throws IOException {
        if (strArr.length == 0) {
            System.err.println("Must specify at least one file to view");
            System.exit(1);
        }
        boolean z4 = false;
        boolean z7 = true;
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (strArr[i10].equalsIgnoreCase("-size") || strArr[i10].equalsIgnoreCase("-sizes")) {
                z4 = true;
            } else if (strArr[i10].equalsIgnoreCase("-old") || strArr[i10].equalsIgnoreCase("-old-poifs")) {
                z7 = false;
            } else if (z7) {
                viewFile(strArr[i10], z4);
            } else {
                viewFileOld(strArr[i10], z4);
            }
        }
    }

    public static void viewFile(String str, boolean z4) throws IOException {
        displayDirectory(new NPOIFSFileSystem(new File(str)).getRoot(), "", z4);
    }

    public static void viewFileOld(String str, boolean z4) throws IOException {
        displayDirectory(new POIFSFileSystem(new FileInputStream(str)).getRoot(), "", z4);
    }
}
