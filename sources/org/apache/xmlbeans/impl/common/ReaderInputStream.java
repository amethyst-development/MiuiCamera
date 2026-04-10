package org.apache.xmlbeans.impl.common;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;

/* JADX INFO: loaded from: classes7.dex */
public class ReaderInputStream extends PushedInputStream {
    public static int defaultBufferSize = 2048;
    private char[] buf;
    private Reader reader;
    private Writer writer;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReaderInputStream(Reader reader, String str) throws UnsupportedEncodingException {
        this(reader, str, defaultBufferSize);
    }

    @Override // org.apache.xmlbeans.impl.common.PushedInputStream
    public void fill(int i10) throws IOException {
        do {
            int i11 = this.reader.read(this.buf);
            if (i11 < 0) {
                return;
            }
            this.writer.write(this.buf, 0, i11);
            this.writer.flush();
        } while (available() <= 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ReaderInputStream(Reader reader, String str, int i10) throws UnsupportedEncodingException {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Buffer size <= 0");
        }
        this.reader = reader;
        this.writer = new OutputStreamWriter(getOutputStream(), str);
        this.buf = new char[i10];
    }
}
