package org.apache.poi.hsmf.datatypes;

/* JADX INFO: loaded from: classes7.dex */
public interface ChunkGroup {
    Chunk[] getChunks();

    void record(Chunk chunk);
}
