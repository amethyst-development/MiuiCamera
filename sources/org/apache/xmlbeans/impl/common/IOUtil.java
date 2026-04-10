package org.apache.xmlbeans.impl.common;

import A.C0542c0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URI;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes7.dex */
public class IOUtil {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$common$IOUtil;

    static {
        if (class$org$apache$xmlbeans$impl$common$IOUtil == null) {
            class$org$apache$xmlbeans$impl$common$IOUtil = class$("org.apache.xmlbeans.impl.common.IOUtil");
        }
        $assertionsDisabled = true;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void copyCompletely(InputStream inputStream, OutputStream outputStream) throws IOException {
        if ((outputStream instanceof FileOutputStream) && (inputStream instanceof FileInputStream)) {
            try {
                FileChannel channel = ((FileOutputStream) outputStream).getChannel();
                FileChannel channel2 = ((FileInputStream) inputStream).getChannel();
                channel2.transferTo(0L, 2147483647L, channel);
                channel2.close();
                channel.close();
                return;
            } catch (Exception unused) {
            }
        }
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 < 0) {
                try {
                    break;
                } catch (IOException unused2) {
                }
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
        inputStream.close();
        try {
            outputStream.close();
        } catch (IOException unused3) {
        }
    }

    public static File createDir(File file, String str) {
        if (str != null) {
            file = new File(file, str);
        }
        boolean z4 = (file.exists() && file.isDirectory()) || file.mkdirs();
        if ($assertionsDisabled || z4) {
            return file;
        }
        StringBuffer stringBuffer = new StringBuffer("Could not create ");
        stringBuffer.append(file.getAbsolutePath());
        throw new AssertionError(stringBuffer.toString());
    }

    public static void copyCompletely(Reader reader, Writer writer) throws IOException {
        char[] cArr = new char[8192];
        while (true) {
            int i10 = reader.read(cArr);
            if (i10 < 0) {
                try {
                    break;
                } catch (IOException unused) {
                }
            } else {
                writer.write(cArr, 0, i10);
            }
        }
        reader.close();
        try {
            writer.close();
        } catch (IOException unused2) {
        }
    }

    public static void copyCompletely(URI uri, URI uri2) throws IOException {
        InputStream inputStreamOpenStream = null;
        try {
            File file = new File(uri);
            if (file.exists()) {
                inputStreamOpenStream = new FileInputStream(file);
            }
        } catch (Exception unused) {
        }
        try {
            File file2 = new File(uri2);
            file2.getParentFile().mkdirs();
            if (inputStreamOpenStream == null) {
                inputStreamOpenStream = uri.toURL().openStream();
            }
            copyCompletely(inputStreamOpenStream, new FileOutputStream(file2));
        } catch (IllegalArgumentException unused2) {
            StringBuffer stringBuffer = new StringBuffer("Cannot copy to ");
            stringBuffer.append(uri2);
            throw new IOException(stringBuffer.toString());
        }
    }
}
