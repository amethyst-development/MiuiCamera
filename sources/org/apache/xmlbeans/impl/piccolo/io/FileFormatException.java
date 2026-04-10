package org.apache.xmlbeans.impl.piccolo.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class FileFormatException extends IOException {
    protected int column;
    protected int line;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FileFormatException() {
        this(null);
    }

    public int getColumn() {
        return this.column;
    }

    public int getLine() {
        return this.line;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FileFormatException(String str) {
        this(str, -1, -1);
    }

    public FileFormatException(String str, int i10, int i11) {
        super(str);
        this.line = i10;
        this.column = i11;
    }
}
