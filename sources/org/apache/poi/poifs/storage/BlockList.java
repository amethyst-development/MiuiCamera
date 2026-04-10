package org.apache.poi.poifs.storage;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface BlockList {
    int blockCount();

    ListManagedBlock[] fetchBlocks(int i10, int i11) throws IOException;

    ListManagedBlock remove(int i10) throws IOException;

    void setBAT(BlockAllocationTableReader blockAllocationTableReader) throws IOException;

    void zap(int i10);
}
