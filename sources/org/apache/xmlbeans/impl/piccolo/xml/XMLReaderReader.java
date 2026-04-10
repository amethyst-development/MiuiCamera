package org.apache.xmlbeans.impl.piccolo.xml;

import A.N2;
import java.io.IOException;
import java.io.Reader;
import org.apache.xmlbeans.impl.piccolo.io.IllegalCharException;

/* JADX INFO: loaded from: classes7.dex */
public final class XMLReaderReader extends XMLInputReader {
    private static final int BUFFER_SIZE = 8192;
    private char[] cbuf;
    private int cbufEnd;
    private int cbufPos;
    private boolean eofReached;
    private Reader in;
    private char[] oneCharBuf;
    private boolean rewindDeclaration;
    private boolean sawCR;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XMLReaderReader() {
        this.cbuf = new char[8192];
        this.cbufPos = 0;
        this.cbufEnd = 0;
        this.eofReached = false;
        this.sawCR = false;
        this.oneCharBuf = new char[1];
    }

    private void fillCharBuffer() throws IOException {
        this.cbufPos = 0;
        int i10 = this.in.read(this.cbuf, 0, 8192);
        this.cbufEnd = i10;
        if (i10 <= 0) {
            this.eofReached = true;
        }
    }

    private void processXMLDecl() throws IOException {
        int xMLDeclaration = parseXMLDeclaration(this.cbuf, 0, this.cbufEnd);
        if (xMLDeclaration <= 0 || this.rewindDeclaration) {
            return;
        }
        this.cbufPos += xMLDeclaration;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.eofReached = true;
        this.cbufEnd = 0;
        this.cbufPos = 0;
        Reader reader = this.in;
        if (reader != null) {
            reader.close();
        }
    }

    @Override // java.io.Reader
    public void mark(int i10) throws IOException {
        throw new UnsupportedOperationException("mark() not supported");
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Reader
    public int read() throws IOException {
        int i10 = read(this.oneCharBuf, 0, 1);
        return i10 <= 0 ? i10 : this.oneCharBuf[0];
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        return this.cbufEnd - this.cbufPos > 0 || this.in.ready();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void reset(Reader reader, boolean z4) throws IOException {
        super.resetInput();
        this.in = reader;
        this.rewindDeclaration = z4;
        this.cbufEnd = 0;
        this.cbufPos = 0;
        this.sawCR = false;
        this.eofReached = false;
        fillCharBuffer();
        processXMLDecl();
    }

    @Override // java.io.Reader
    public long skip(long j10) throws IOException {
        int i10 = 0;
        while (i10 < j10) {
            int i11 = this.cbufPos;
            if (i11 < this.cbufEnd) {
                char[] cArr = this.cbuf;
                this.cbufPos = i11 + 1;
                char c6 = cArr[i11];
                if (c6 >= ' ') {
                    if (c6 > 55295 && ((c6 < 57344 || c6 > 65533) && (c6 < 0 || c6 > 65535))) {
                        throw new IllegalCharException(N2.i(new StringBuffer("Illegal XML Character: 0x"), c6));
                    }
                    this.sawCR = false;
                } else if (c6 != '\t') {
                    if (c6 != '\n') {
                        if (c6 != '\r') {
                            throw new IllegalCharException(N2.i(new StringBuffer("Illegal XML character: 0x"), c6));
                        }
                        this.sawCR = true;
                    } else if (this.sawCR) {
                        this.sawCR = false;
                    }
                }
                i10++;
            } else {
                if (this.eofReached) {
                    break;
                }
                fillCharBuffer();
            }
        }
        if (i10 == 0 && this.eofReached) {
            i10 = -1;
        }
        return i10;
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        return read(cArr, 0, cArr.length);
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = this.cbufPos;
            if (i14 < this.cbufEnd) {
                char[] cArr2 = this.cbuf;
                this.cbufPos = i14 + 1;
                char c6 = cArr2[i14];
                if (c6 < ' ') {
                    if (c6 == '\t') {
                        i12 = i13 + 1;
                        cArr[i13 + i10] = '\t';
                    } else if (c6 != '\n') {
                        if (c6 == '\r') {
                            this.sawCR = true;
                            i12 = i13 + 1;
                            cArr[i13 + i10] = '\n';
                        } else {
                            throw new IllegalCharException(N2.i(new StringBuffer("Illegal XML character: 0x"), c6));
                        }
                    } else if (this.sawCR) {
                        this.sawCR = false;
                    } else {
                        i12 = i13 + 1;
                        cArr[i13 + i10] = '\n';
                    }
                    i13 = i12;
                } else {
                    if (c6 > 55295 && ((c6 < 57344 || c6 > 65533) && (c6 < 0 || c6 > 65535))) {
                        throw new IllegalCharException(N2.i(new StringBuffer("Illegal XML Character: 0x"), c6));
                    }
                    this.sawCR = false;
                    cArr[i13 + i10] = c6;
                    i13++;
                }
            } else {
                if (this.eofReached || (i13 != 0 && !this.in.ready())) {
                    break;
                }
                fillCharBuffer();
            }
        }
        if (i13 == 0 && this.eofReached) {
            return -1;
        }
        return i13;
    }

    public XMLReaderReader(Reader reader) throws IOException {
        this(reader, true);
    }

    public XMLReaderReader(Reader reader, boolean z4) throws IOException {
        this.cbuf = new char[8192];
        this.cbufPos = 0;
        this.cbufEnd = 0;
        this.eofReached = false;
        this.sawCR = false;
        this.oneCharBuf = new char[1];
        reset(reader, z4);
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        super.resetInput();
        this.in.reset();
        this.cbufEnd = 0;
        this.cbufPos = 0;
        this.sawCR = false;
        this.eofReached = false;
    }
}
