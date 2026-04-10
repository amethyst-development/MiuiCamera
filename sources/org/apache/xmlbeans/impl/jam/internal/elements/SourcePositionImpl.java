package org.apache.xmlbeans.impl.jam.internal.elements;

import java.net.URI;
import org.apache.xmlbeans.impl.jam.mutable.MSourcePosition;

/* JADX INFO: loaded from: classes7.dex */
public final class SourcePositionImpl implements MSourcePosition {
    private int mColumn = -1;
    private int mLine = -1;
    private URI mURI = null;

    @Override // org.apache.xmlbeans.impl.jam.JSourcePosition
    public int getColumn() {
        return this.mColumn;
    }

    @Override // org.apache.xmlbeans.impl.jam.JSourcePosition
    public int getLine() {
        return this.mLine;
    }

    @Override // org.apache.xmlbeans.impl.jam.JSourcePosition
    public URI getSourceURI() {
        return this.mURI;
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MSourcePosition
    public void setColumn(int i10) {
        this.mColumn = i10;
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MSourcePosition
    public void setLine(int i10) {
        this.mLine = i10;
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MSourcePosition
    public void setSourceURI(URI uri) {
        this.mURI = uri;
    }
}
