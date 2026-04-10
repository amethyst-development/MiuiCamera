package org.apache.poi.openxml4j.opc;

import java.io.InputStream;
import java.io.OutputStream;
import org.dom4j.Document;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

/* JADX INFO: loaded from: classes7.dex */
public final class StreamHelper {
    private StreamHelper() {
    }

    public static boolean copyStream(InputStream inputStream, OutputStream outputStream) {
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 < 0) {
                    return true;
                }
                outputStream.write(bArr, 0, i10);
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean saveXmlInStream(Document document, OutputStream outputStream) {
        try {
            OutputFormat outputFormatCreatePrettyPrint = OutputFormat.createPrettyPrint();
            outputFormatCreatePrettyPrint.setEncoding("UTF-8");
            new XMLWriter(outputStream, outputFormatCreatePrettyPrint).write(document);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
