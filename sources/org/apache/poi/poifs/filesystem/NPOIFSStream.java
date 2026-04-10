package org.apache.poi.poifs.filesystem;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import org.apache.poi.poifs.filesystem.BlockStore;

/* JADX INFO: loaded from: classes7.dex */
public class NPOIFSStream implements Iterable<ByteBuffer> {
    private BlockStore blockStore;
    private int startBlock;

    public class StreamBlockByteBufferIterator implements Iterator<ByteBuffer> {
        private BlockStore.ChainLoopDetector loopDetector;
        private int nextBlock;

        public StreamBlockByteBufferIterator(int i10) {
            this.nextBlock = i10;
            try {
                this.loopDetector = NPOIFSStream.this.blockStore.getChainLoopDetector();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextBlock != -2;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
        @Override // java.util.Iterator
        public ByteBuffer next() {
            int i10 = this.nextBlock;
            if (i10 == -2) {
                throw new IndexOutOfBoundsException("Can't read past the end of the stream");
            }
            try {
                this.loopDetector.claim(i10);
                ByteBuffer blockAt = NPOIFSStream.this.blockStore.getBlockAt(this.nextBlock);
                this.nextBlock = NPOIFSStream.this.blockStore.getNextBlock(this.nextBlock);
                return blockAt;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public NPOIFSStream(BlockStore blockStore, int i10) {
        this.blockStore = blockStore;
        this.startBlock = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void free() throws IOException {
        free(this.blockStore.getChainLoopDetector());
    }

    public Iterator<ByteBuffer> getBlockIterator() {
        int i10 = this.startBlock;
        if (i10 != -2) {
            return new StreamBlockByteBufferIterator(i10);
        }
        throw new IllegalStateException("Can't read from a new stream before it has been written to");
    }

    public int getStartBlock() {
        return this.startBlock;
    }

    @Override // java.lang.Iterable
    public Iterator<ByteBuffer> iterator() {
        return getBlockIterator();
    }

    public void updateContents(byte[] bArr) throws IOException {
        int blockStoreBlockSize = this.blockStore.getBlockStoreBlockSize();
        int iCeil = (int) Math.ceil(((double) bArr.length) / ((double) blockStoreBlockSize));
        BlockStore.ChainLoopDetector chainLoopDetector = this.blockStore.getChainLoopDetector();
        int nextBlock = this.startBlock;
        int i10 = -2;
        for (int i11 = 0; i11 < iCeil; i11++) {
            if (nextBlock == -2) {
                int freeBlock = this.blockStore.getFreeBlock();
                chainLoopDetector.claim(freeBlock);
                if (i10 != -2) {
                    this.blockStore.setNextBlock(i10, freeBlock);
                }
                this.blockStore.setNextBlock(freeBlock, -2);
                if (this.startBlock == -2) {
                    this.startBlock = freeBlock;
                }
                i10 = freeBlock;
                nextBlock = -2;
            } else {
                chainLoopDetector.claim(nextBlock);
                i10 = nextBlock;
                nextBlock = this.blockStore.getNextBlock(nextBlock);
            }
            int i12 = i11 * blockStoreBlockSize;
            this.blockStore.createBlockIfNeeded(i10).put(bArr, i12, Math.min(bArr.length - i12, blockStoreBlockSize));
        }
        new NPOIFSStream(this.blockStore, nextBlock).free(chainLoopDetector);
        this.blockStore.setNextBlock(i10, -2);
    }

    private void free(BlockStore.ChainLoopDetector chainLoopDetector) {
        int i10 = this.startBlock;
        while (i10 != -2) {
            chainLoopDetector.claim(i10);
            int nextBlock = this.blockStore.getNextBlock(i10);
            this.blockStore.setNextBlock(i10, -1);
            i10 = nextBlock;
        }
        this.startBlock = -2;
    }

    public NPOIFSStream(BlockStore blockStore) {
        this.blockStore = blockStore;
        this.startBlock = -2;
    }
}
