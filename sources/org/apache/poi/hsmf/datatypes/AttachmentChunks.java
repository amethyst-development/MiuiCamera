package org.apache.poi.hsmf.datatypes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.apache.poi.hsmf.MAPIMessage;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public class AttachmentChunks implements ChunkGroup {
    public static final String PREFIX = "__attach_version1.0_#";
    private static POILogger logger = POILogFactory.getLogger(AttachmentChunks.class);
    private List<Chunk> allChunks = new ArrayList();
    public ByteChunk attachData;
    public StringChunk attachExtension;
    public StringChunk attachFileName;
    public StringChunk attachLongFileName;
    public StringChunk attachMimeTag;
    public ByteChunk attachRenderingWMF;
    public DirectoryChunk attachmentDirectory;
    private String poifsName;

    public static class AttachmentChunksSorter implements Comparator<AttachmentChunks> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
        @Override // java.util.Comparator
        public int compare(AttachmentChunks attachmentChunks, AttachmentChunks attachmentChunks2) {
            return attachmentChunks.poifsName.compareTo(attachmentChunks2.poifsName);
        }
    }

    public AttachmentChunks(String str) {
        this.poifsName = str;
    }

    public Chunk[] getAll() {
        List<Chunk> list = this.allChunks;
        return (Chunk[]) list.toArray(new Chunk[list.size()]);
    }

    @Override // org.apache.poi.hsmf.datatypes.ChunkGroup
    public Chunk[] getChunks() {
        return getAll();
    }

    public byte[] getEmbeddedAttachmentObject() {
        ByteChunk byteChunk = this.attachData;
        if (byteChunk != null) {
            return byteChunk.getValue();
        }
        return null;
    }

    public MAPIMessage getEmbeddedMessage() throws IOException {
        DirectoryChunk directoryChunk = this.attachmentDirectory;
        if (directoryChunk != null) {
            return directoryChunk.getAsEmbededMessage();
        }
        return null;
    }

    public String getPOIFSName() {
        return this.poifsName;
    }

    public boolean isEmbeddedMessage() {
        return this.attachmentDirectory != null;
    }

    @Override // org.apache.poi.hsmf.datatypes.ChunkGroup
    public void record(Chunk chunk) {
        if (chunk.getChunkId() != MAPIProperty.ATTACH_ADDITIONAL_INFO.f27278id && chunk.getChunkId() != MAPIProperty.ATTACH_CONTENT_BASE.f27278id && chunk.getChunkId() != MAPIProperty.ATTACH_CONTENT_LOCATION.f27278id) {
            if (chunk.getChunkId() == MAPIProperty.ATTACH_DATA.f27278id) {
                if (chunk instanceof ByteChunk) {
                    this.attachData = (ByteChunk) chunk;
                } else if (chunk instanceof DirectoryChunk) {
                    this.attachmentDirectory = (DirectoryChunk) chunk;
                } else {
                    logger.log(7, "Unexpected data chunk of type " + chunk);
                }
            } else if (chunk.getChunkId() != MAPIProperty.ATTACH_DISPOSITION.f27278id && chunk.getChunkId() != MAPIProperty.ATTACH_ENCODING.f27278id) {
                if (chunk.getChunkId() == MAPIProperty.ATTACH_EXTENSION.f27278id) {
                    this.attachExtension = (StringChunk) chunk;
                } else if (chunk.getChunkId() == MAPIProperty.ATTACH_FILENAME.f27278id) {
                    this.attachFileName = (StringChunk) chunk;
                } else if (chunk.getChunkId() != MAPIProperty.ATTACH_FLAGS.f27278id) {
                    if (chunk.getChunkId() == MAPIProperty.ATTACH_LONG_FILENAME.f27278id) {
                        this.attachLongFileName = (StringChunk) chunk;
                    } else if (chunk.getChunkId() != MAPIProperty.ATTACH_LONG_PATHNAME.f27278id) {
                        if (chunk.getChunkId() == MAPIProperty.ATTACH_MIME_TAG.f27278id) {
                            this.attachMimeTag = (StringChunk) chunk;
                        } else if (chunk.getChunkId() == MAPIProperty.ATTACH_RENDERING.f27278id) {
                            this.attachRenderingWMF = (ByteChunk) chunk;
                        } else {
                            chunk.getChunkId();
                            int i10 = MAPIProperty.ATTACH_SIZE.f27278id;
                        }
                    }
                }
            }
        }
        this.allChunks.add(chunk);
    }
}
