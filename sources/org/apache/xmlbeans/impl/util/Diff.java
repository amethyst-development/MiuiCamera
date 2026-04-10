package org.apache.xmlbeans.impl.util;

import androidx.constraintlayout.core.a;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.Reader;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Diff {
    public static void readersAsText(Reader reader, String str, Reader reader2, String str2, List list) throws IOException {
        LineNumberReader lineNumberReader = new LineNumberReader(reader);
        LineNumberReader lineNumberReader2 = new LineNumberReader(reader2);
        String line = lineNumberReader.readLine();
        String line2 = lineNumberReader2.readLine();
        while (true) {
            if (line == null || line2 == null) {
                break;
            }
            if (!line.equals(line2)) {
                StringBuffer stringBuffer = new StringBuffer("File \"");
                stringBuffer.append(str);
                stringBuffer.append("\" and file \"");
                stringBuffer.append(str2);
                stringBuffer.append("\" differ at line ");
                stringBuffer.append(lineNumberReader.getLineNumber());
                stringBuffer.append(":\n");
                stringBuffer.append(line);
                stringBuffer.append("\n========\n");
                stringBuffer.append(line2);
                list.add(stringBuffer.toString());
                break;
            }
            line = lineNumberReader.readLine();
            line2 = lineNumberReader2.readLine();
        }
        if (line == null && line2 != null) {
            StringBuffer stringBufferF = a.f("File \"", str2, "\" has extra lines at line ");
            stringBufferF.append(lineNumberReader2.getLineNumber());
            stringBufferF.append(":\n");
            stringBufferF.append(line2);
            list.add(stringBufferF.toString());
        }
        if (line == null || line2 != null) {
            return;
        }
        StringBuffer stringBufferF2 = a.f("File \"", str, "\" has extra lines at line ");
        stringBufferF2.append(lineNumberReader.getLineNumber());
        stringBufferF2.append(":\n");
        stringBufferF2.append(line);
        list.add(stringBufferF2.toString());
    }
}
