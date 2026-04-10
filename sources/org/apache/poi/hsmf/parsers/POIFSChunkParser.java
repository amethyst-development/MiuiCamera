package org.apache.poi.hsmf.parsers;

import java.io.IOException;
import java.util.ArrayList;
import org.apache.poi.hsmf.datatypes.AttachmentChunks;
import org.apache.poi.hsmf.datatypes.ByteChunk;
import org.apache.poi.hsmf.datatypes.Chunk;
import org.apache.poi.hsmf.datatypes.ChunkGroup;
import org.apache.poi.hsmf.datatypes.Chunks;
import org.apache.poi.hsmf.datatypes.DirectoryChunk;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.hsmf.datatypes.MessagePropertiesChunk;
import org.apache.poi.hsmf.datatypes.MessageSubmissionChunk;
import org.apache.poi.hsmf.datatypes.NameIdChunks;
import org.apache.poi.hsmf.datatypes.PropertiesChunk;
import org.apache.poi.hsmf.datatypes.RecipientChunks;
import org.apache.poi.hsmf.datatypes.StoragePropertiesChunk;
import org.apache.poi.hsmf.datatypes.StringChunk;
import org.apache.poi.hsmf.datatypes.Types;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.apache.poi.poifs.filesystem.DocumentNode;
import org.apache.poi.poifs.filesystem.Entry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class POIFSChunkParser {
    private static POILogger logger = POILogFactory.getLogger(POIFSChunkParser.class);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ChunkGroup[] parse(POIFSFileSystem pOIFSFileSystem) throws IOException {
        return parse(pOIFSFileSystem.getRoot());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void process(Entry entry, ChunkGroup chunkGroup) {
        Chunk stringChunk;
        String name = entry.getName();
        if (name.equals(PropertiesChunk.NAME)) {
            stringChunk = chunkGroup instanceof Chunks ? new MessagePropertiesChunk() : new StoragePropertiesChunk();
        } else {
            if (name.length() < 9 || name.indexOf(95) == -1) {
                return;
            }
            int iLastIndexOf = name.lastIndexOf(95);
            int i10 = iLastIndexOf + 1;
            String strSubstring = name.substring(0, i10);
            String strSubstring2 = name.substring(i10);
            if (strSubstring.equals("Olk10SideProps") || strSubstring.equals("Olk10SideProps_")) {
                return;
            }
            if (iLastIndexOf > name.length() - 8) {
                throw new IllegalArgumentException("Invalid chunk name ".concat(name));
            }
            try {
                int i11 = Integer.parseInt(strSubstring2.substring(0, 4), 16);
                int i12 = Integer.parseInt(strSubstring2.substring(4, 8), 16);
                Types.MAPIType byId = Types.getById(i12);
                if (byId == null) {
                    byId = Types.createCustom(i12);
                }
                if (i11 == MAPIProperty.MESSAGE_SUBMISSION_ID.f27278id) {
                    stringChunk = new MessageSubmissionChunk(strSubstring, i11, byId);
                } else if (byId == Types.BINARY) {
                    stringChunk = new ByteChunk(strSubstring, i11, byId);
                } else if (byId == Types.DIRECTORY) {
                    stringChunk = entry instanceof DirectoryNode ? new DirectoryChunk((DirectoryNode) entry, strSubstring, i11, byId) : null;
                } else if (byId == Types.ASCII_STRING || byId == Types.UNICODE_STRING) {
                    stringChunk = new StringChunk(strSubstring, i11, byId);
                }
            } catch (NumberFormatException unused) {
                return;
            }
        }
        if (stringChunk != null) {
            if (!(entry instanceof DocumentNode)) {
                chunkGroup.record(stringChunk);
                return;
            }
            try {
                stringChunk.readValue(new DocumentInputStream((DocumentNode) entry));
                chunkGroup.record(stringChunk);
            } catch (IOException e) {
                logger.log(7, "Error reading from part " + entry.getName() + " - " + e.toString());
            }
        }
    }

    public static void processChunks(DirectoryNode directoryNode, ChunkGroup chunkGroup) {
        for (Entry entry : directoryNode) {
            if (entry instanceof DocumentNode) {
                process(entry, chunkGroup);
            } else if ((entry instanceof DirectoryNode) && entry.getName().endsWith(Types.DIRECTORY.asFileEnding())) {
                process(entry, chunkGroup);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static ChunkGroup[] parse(DirectoryNode directoryNode) throws IOException {
        Chunks chunks = new Chunks();
        ArrayList arrayList = new ArrayList();
        arrayList.add(chunks);
        for (Entry entry : directoryNode) {
            if (entry instanceof DirectoryNode) {
                DirectoryNode directoryNode2 = (DirectoryNode) entry;
                ChunkGroup attachmentChunks = directoryNode2.getName().startsWith(AttachmentChunks.PREFIX) ? new AttachmentChunks(directoryNode2.getName()) : null;
                if (directoryNode2.getName().startsWith(NameIdChunks.NAME)) {
                    attachmentChunks = new NameIdChunks();
                }
                if (directoryNode2.getName().startsWith(RecipientChunks.PREFIX)) {
                    attachmentChunks = new RecipientChunks(directoryNode2.getName());
                }
                if (attachmentChunks != null) {
                    processChunks(directoryNode2, attachmentChunks);
                    arrayList.add(attachmentChunks);
                }
            }
        }
        processChunks(directoryNode, chunks);
        return (ChunkGroup[]) arrayList.toArray(new ChunkGroup[arrayList.size()]);
    }
}
