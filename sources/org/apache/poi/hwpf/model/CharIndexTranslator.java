package org.apache.poi.hwpf.model;

import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public interface CharIndexTranslator {
    int getByteIndex(int i10);

    @Deprecated
    int getCharIndex(int i10);

    @Deprecated
    int getCharIndex(int i10, int i11);

    int[][] getCharIndexRanges(int i10, int i11);

    boolean isIndexInTable(int i10);

    int lookIndexBackward(int i10);

    int lookIndexForward(int i10);
}
