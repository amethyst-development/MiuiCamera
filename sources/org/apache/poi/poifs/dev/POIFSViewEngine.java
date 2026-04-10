package org.apache.poi.poifs.dev;

import java.io.IOException;
import java.io.LineNumberReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class POIFSViewEngine {
    private static final String _EOL = System.getProperty("line.separator");

    private static String indent(int i10, String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i11 = 0; i11 < i10; i11++) {
            stringBuffer2.append(str);
        }
        LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(str2));
        try {
            for (String line = lineNumberReader.readLine(); line != null; line = lineNumberReader.readLine()) {
                stringBuffer.append(stringBuffer2);
                stringBuffer.append(line);
                stringBuffer.append(_EOL);
            }
        } catch (IOException e) {
            stringBuffer.append(stringBuffer2);
            stringBuffer.append(e.getMessage());
            stringBuffer.append(_EOL);
        }
        return stringBuffer.toString();
    }

    public static List inspectViewable(Object obj, boolean z4, int i10, String str) {
        ArrayList arrayList = new ArrayList();
        if (obj instanceof POIFSViewable) {
            POIFSViewable pOIFSViewable = (POIFSViewable) obj;
            arrayList.add(indent(i10, str, pOIFSViewable.getShortDescription()));
            if (z4) {
                if (pOIFSViewable.preferArray()) {
                    for (Object obj2 : pOIFSViewable.getViewableArray()) {
                        arrayList.addAll(inspectViewable(obj2, z4, i10 + 1, str));
                    }
                } else {
                    Iterator viewableIterator = pOIFSViewable.getViewableIterator();
                    while (viewableIterator.hasNext()) {
                        arrayList.addAll(inspectViewable(viewableIterator.next(), z4, i10 + 1, str));
                    }
                }
            }
        } else {
            arrayList.add(indent(i10, str, obj.toString()));
        }
        return arrayList;
    }
}
