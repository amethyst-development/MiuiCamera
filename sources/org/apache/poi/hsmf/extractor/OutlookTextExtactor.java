package org.apache.poi.hsmf.extractor;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import org.apache.poi.POIOLE2TextExtractor;
import org.apache.poi.hsmf.MAPIMessage;
import org.apache.poi.hsmf.datatypes.AttachmentChunks;
import org.apache.poi.hsmf.datatypes.StringChunk;
import org.apache.poi.hsmf.exceptions.ChunkNotFoundException;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class OutlookTextExtactor extends POIOLE2TextExtractor {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OutlookTextExtactor(MAPIMessage mAPIMessage) {
        super(mAPIMessage);
    }

    public static void main(String[] strArr) throws Exception {
        for (String str : strArr) {
            System.out.println(new OutlookTextExtactor(new NPOIFSFileSystem(new File(str))).getText());
        }
    }

    public MAPIMessage getMAPIMessage() {
        return (MAPIMessage) this.document;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x009a, code lost:
    
        r4.append("Date:" + r6.substring(r6.indexOf(58) + 1) + "\n");
     */
    @Override // org.apache.poi.POITextExtractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getText() {
        StringUtil.StringsIterator stringsIterator;
        MAPIMessage mAPIMessage = (MAPIMessage) this.document;
        StringBuffer stringBuffer = new StringBuffer();
        mAPIMessage.guess7BitEncoding();
        try {
            stringsIterator = new StringUtil.StringsIterator(mAPIMessage.getRecipientEmailAddressList());
        } catch (ChunkNotFoundException unused) {
            stringsIterator = new StringUtil.StringsIterator(new String[0]);
        }
        try {
            stringBuffer.append("From: " + mAPIMessage.getDisplayFrom() + "\n");
        } catch (ChunkNotFoundException unused2) {
        }
        try {
            handleEmails(stringBuffer, "To", mAPIMessage.getDisplayTo(), stringsIterator);
        } catch (ChunkNotFoundException unused3) {
        }
        try {
            handleEmails(stringBuffer, "CC", mAPIMessage.getDisplayCC(), stringsIterator);
        } catch (ChunkNotFoundException unused4) {
        }
        try {
            handleEmails(stringBuffer, "BCC", mAPIMessage.getDisplayBCC(), stringsIterator);
        } catch (ChunkNotFoundException unused5) {
        }
        try {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss Z");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                stringBuffer.append("Date: " + simpleDateFormat.format(mAPIMessage.getMessageDate().getTime()) + "\n");
            } catch (ChunkNotFoundException unused6) {
                String[] headers = mAPIMessage.getHeaders();
                int length = headers.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        String str = headers[i10];
                        if (str.toLowerCase().startsWith("date:")) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        } catch (ChunkNotFoundException unused7) {
        }
        try {
            stringBuffer.append("Subject: " + mAPIMessage.getSubject() + "\n");
        } catch (ChunkNotFoundException unused8) {
        }
        for (AttachmentChunks attachmentChunks : mAPIMessage.getAttachmentFiles()) {
            String value = attachmentChunks.attachLongFileName.getValue();
            StringChunk stringChunk = attachmentChunks.attachMimeTag;
            if (stringChunk != null && stringChunk.getValue() != null) {
                value = attachmentChunks.attachMimeTag.getValue() + " = " + value;
            }
            stringBuffer.append("Attachment: " + value + "\n");
        }
        try {
            stringBuffer.append("\n" + mAPIMessage.getTextBody() + "\n");
        } catch (ChunkNotFoundException unused9) {
        }
        return stringBuffer.toString();
    }

    public void handleEmails(StringBuffer stringBuffer, String str, String str2, StringUtil.StringsIterator stringsIterator) {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        String[] strArrSplit = str2.split(";\\s*");
        stringBuffer.append(str + ": ");
        int length = strArrSplit.length;
        boolean z4 = true;
        for (int i10 = 0; i10 < length; i10++) {
            String str3 = strArrSplit[i10];
            if (z4) {
                z4 = false;
            } else {
                stringBuffer.append("; ");
            }
            stringBuffer.append(str3);
            if (stringsIterator.hasNext()) {
                String next = stringsIterator.next();
                if (!next.equals(str3)) {
                    stringBuffer.append(" <" + next + ">");
                }
            }
        }
        stringBuffer.append("\n");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public OutlookTextExtactor(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new MAPIMessage(directoryNode, pOIFSFileSystem));
    }

    public OutlookTextExtactor(DirectoryNode directoryNode) throws IOException {
        this(new MAPIMessage(directoryNode));
    }

    public OutlookTextExtactor(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new MAPIMessage(pOIFSFileSystem));
    }

    public OutlookTextExtactor(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(new MAPIMessage(nPOIFSFileSystem));
    }

    public OutlookTextExtactor(InputStream inputStream) throws IOException {
        this(new MAPIMessage(inputStream));
    }
}
