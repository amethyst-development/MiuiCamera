package org.apache.poi.hdgf.streams;

import java.util.ArrayList;
import org.apache.poi.hdgf.chunks.Chunk;
import org.apache.poi.hdgf.chunks.ChunkFactory;
import org.apache.poi.hdgf.chunks.ChunkHeader;
import org.apache.poi.hdgf.pointers.Pointer;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkStream extends Stream {
    private static POILogger logger = POILogFactory.getLogger(ChunkStream.class);
    private ChunkFactory chunkFactory;
    private Chunk[] chunks;

    public ChunkStream(Pointer pointer, StreamStore streamStore, ChunkFactory chunkFactory) {
        super(pointer, streamStore);
        this.chunkFactory = chunkFactory;
        streamStore.copyBlockHeaderToContents();
    }

    public void findChunks() {
        ArrayList arrayList = new ArrayList();
        getPointer().getOffset();
        byte[] contents = getStore().getContents();
        int onDiskSize = 0;
        while (onDiskSize < contents.length) {
            try {
                int headerSize = ChunkHeader.getHeaderSize(this.chunkFactory.getVersion());
                if (onDiskSize + headerSize <= contents.length) {
                    Chunk chunkCreateChunk = this.chunkFactory.createChunk(contents, onDiskSize);
                    arrayList.add(chunkCreateChunk);
                    onDiskSize += chunkCreateChunk.getOnDiskSize();
                } else {
                    logger.log(5, "Needed " + headerSize + " bytes to create the next chunk header, but only found " + (contents.length - onDiskSize) + " bytes, ignoring rest of data");
                    onDiskSize = contents.length;
                }
            } catch (Exception e) {
                logger.log(7, "Failed to create chunk at " + onDiskSize + ", ignoring rest of data." + e);
            }
        }
        this.chunks = (Chunk[]) arrayList.toArray(new Chunk[arrayList.size()]);
    }

    public Chunk[] getChunks() {
        return this.chunks;
    }
}
