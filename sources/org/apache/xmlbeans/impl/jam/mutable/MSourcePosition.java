package org.apache.xmlbeans.impl.jam.mutable;

import java.net.URI;
import org.apache.xmlbeans.impl.jam.JSourcePosition;

/* JADX INFO: loaded from: classes7.dex */
public interface MSourcePosition extends JSourcePosition {
    void setColumn(int i10);

    void setLine(int i10);

    void setSourceURI(URI uri);
}
