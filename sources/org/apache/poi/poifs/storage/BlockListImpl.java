package org.apache.poi.poifs.storage;

import Mf.f;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
abstract class BlockListImpl implements BlockList {
    private ListManagedBlock[] _blocks = new ListManagedBlock[0];
    private BlockAllocationTableReader _bat = null;

    @Override // org.apache.poi.poifs.storage.BlockList
    public int blockCount() {
        return this._blocks.length;
    }

    @Override // org.apache.poi.poifs.storage.BlockList
    public ListManagedBlock[] fetchBlocks(int i10, int i11) throws IOException {
        BlockAllocationTableReader blockAllocationTableReader = this._bat;
        if (blockAllocationTableReader != null) {
            return blockAllocationTableReader.fetchBlocks(i10, i11, this);
        }
        throw new IOException("Improperly initialized list: no block allocation table provided");
    }

    public ListManagedBlock get(int i10) {
        return this._blocks[i10];
    }

    public int remainingBlocks() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ListManagedBlock[] listManagedBlockArr = this._blocks;
            if (i10 >= listManagedBlockArr.length) {
                return i11;
            }
            if (listManagedBlockArr[i10] != null) {
                i11++;
            }
            i10++;
        }
    }

    @Override // org.apache.poi.poifs.storage.BlockList
    public ListManagedBlock remove(int i10) throws IOException {
        try {
            ListManagedBlock[] listManagedBlockArr = this._blocks;
            ListManagedBlock listManagedBlock = listManagedBlockArr[i10];
            if (listManagedBlock != null) {
                listManagedBlockArr[i10] = null;
                return listManagedBlock;
            }
            throw new IOException("block[ " + i10 + " ] already removed - does your POIFS have circular or duplicate block references?");
        } catch (ArrayIndexOutOfBoundsException unused) {
            StringBuilder sbG = f.g(i10, "Cannot remove block[ ", " ]; out of range[ 0 - ");
            sbG.append(this._blocks.length - 1);
            sbG.append(" ]");
            throw new IOException(sbG.toString());
        }
    }

    @Override // org.apache.poi.poifs.storage.BlockList
    public void setBAT(BlockAllocationTableReader blockAllocationTableReader) throws IOException {
        if (this._bat != null) {
            throw new IOException("Attempt to replace existing BlockAllocationTable");
        }
        this._bat = blockAllocationTableReader;
    }

    public void setBlocks(ListManagedBlock[] listManagedBlockArr) {
        this._blocks = listManagedBlockArr;
    }

    @Override // org.apache.poi.poifs.storage.BlockList
    public void zap(int i10) {
        if (i10 >= 0) {
            ListManagedBlock[] listManagedBlockArr = this._blocks;
            if (i10 < listManagedBlockArr.length) {
                listManagedBlockArr[i10] = null;
            }
        }
    }
}
