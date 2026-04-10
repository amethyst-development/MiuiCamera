package org.apache.poi.hmef.extractor;

import A.C0644w3;
import A.W;
import androidx.constraintlayout.core.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import org.apache.poi.hmef.Attachment;
import org.apache.poi.hmef.HMEFMessage;
import org.apache.poi.hmef.attribute.MAPIRtfAttribute;
import org.apache.poi.hsmf.datatypes.MAPIProperty;

/* JADX INFO: loaded from: classes7.dex */
public final class HMEFContentsExtractor {
    private HMEFMessage message;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HMEFContentsExtractor(File file) throws IOException {
        this(new HMEFMessage(new FileInputStream(file)));
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 2) {
            PrintStream printStream = System.err;
            W.j(printStream, "Use:", "  HMEFContentsExtractor <filename> <output dir>", "", "");
            printStream.println("Where <filename> is the winmail.dat file to extract,");
            printStream.println(" and <output dir> is where to place the extracted files");
            System.exit(2);
        }
        HMEFContentsExtractor hMEFContentsExtractor = new HMEFContentsExtractor(new File(strArr[0]));
        File file = new File(strArr[1]);
        File file2 = new File(file, "message.rtf");
        if (!file.exists()) {
            throw new FileNotFoundException("Output directory " + file.getName() + " not found");
        }
        PrintStream printStream2 = System.out;
        printStream2.println("Extracting...");
        hMEFContentsExtractor.extractMessageBody(file2);
        hMEFContentsExtractor.extractAttachments(file);
        printStream2.println("Extraction completed");
    }

    public void extractAttachments(File file) throws IOException {
        int i10 = 0;
        for (Attachment attachment : this.message.getAttachments()) {
            i10++;
            String longFilename = attachment.getLongFilename();
            if (longFilename == null || longFilename.length() == 0) {
                longFilename = attachment.getFilename();
            }
            if (longFilename == null || longFilename.length() == 0) {
                longFilename = C0644w3.i("attachment", i10);
                if (attachment.getExtension() != null) {
                    StringBuilder sbG = a.g(longFilename);
                    sbG.append(attachment.getExtension());
                    longFilename = sbG.toString();
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, longFilename));
            fileOutputStream.write(attachment.getContents());
            fileOutputStream.close();
        }
    }

    public void extractMessageBody(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(((MAPIRtfAttribute) this.message.getMessageMAPIAttribute(MAPIProperty.RTF_COMPRESSED)).getData());
        fileOutputStream.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HMEFContentsExtractor(HMEFMessage hMEFMessage) {
        this.message = hMEFMessage;
    }
}
