package org.apache.poi.xssf.dev;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFDump {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void dump(ZipFile zipFile) throws Exception {
        String name = zipFile.getName();
        File file = new File(name.substring(0, name.lastIndexOf(46)));
        file.mkdir();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name2 = zipEntryNextElement.getName();
            int iLastIndexOf = name2.lastIndexOf(47);
            if (iLastIndexOf != -1) {
                new File(file, name2.substring(0, iLastIndexOf)).mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, zipEntryNextElement.getName()));
            if (zipEntryNextElement.getName().endsWith(".xml") || zipEntryNextElement.getName().endsWith(".vml") || zipEntryNextElement.getName().endsWith(".rels")) {
                try {
                    XmlObject xmlObject = XmlObject.Factory.parse(zipFile.getInputStream(zipEntryNextElement));
                    XmlOptions xmlOptions = new XmlOptions();
                    xmlOptions.setSavePrettyPrint();
                    xmlObject.save(fileOutputStream, xmlOptions);
                } catch (Exception unused) {
                    System.err.println("Failed to parse " + zipEntryNextElement.getName() + ", dumping raw content");
                    dump(zipFile.getInputStream(zipEntryNextElement), fileOutputStream);
                }
            } else {
                dump(zipFile.getInputStream(zipEntryNextElement), fileOutputStream);
            }
            fileOutputStream.close();
        }
    }

    public static void main(String[] strArr) throws Exception {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            System.out.println("Dumping " + strArr[i10]);
            dump(new ZipFile(strArr[i10]));
        }
    }

    public static void dump(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[2048];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }
}
