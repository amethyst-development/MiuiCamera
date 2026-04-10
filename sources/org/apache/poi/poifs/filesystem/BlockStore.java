package org.apache.poi.poifs.filesystem;

import K2.j;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.apache.poi.poifs.storage.BATBlock;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BlockStore {

    public class ChainLoopDetector {
        private boolean[] used_blocks;

        public ChainLoopDetector(long j10) {
            this.used_blocks = new boolean[(int) Math.ceil(j10 / ((long) BlockStore.this.getBlockStoreBlockSize()))];
        }

        public void claim(int i10) {
            boolean[] zArr = this.used_blocks;
            if (i10 >= zArr.length) {
                return;
            }
            if (zArr[i10]) {
                throw new IllegalStateException(j.g(i10, "Potential loop detected - Block ", " was already claimed but was just requested again"));
            }
            zArr[i10] = true;
        }
    }

    public abstract ByteBuffer createBlockIfNeeded(int i10) throws IOException;

    public abstract BATBlock.BATBlockAndIndex getBATBlockAndIndex(int i10);

    public abstract ByteBuffer getBlockAt(int i10) throws IOException;

    public abstract int getBlockStoreBlockSize();

    public abstract ChainLoopDetector getChainLoopDetector() throws IOException;

    public abstract int getFreeBlock() throws IOException;

    public abstract int getNextBlock(int i10);

    public abstract void setNextBlock(int i10, int i11);
}
