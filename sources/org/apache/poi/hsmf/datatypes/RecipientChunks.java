package org.apache.poi.hsmf.datatypes;

import A.S;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class RecipientChunks implements ChunkGroup {
    public static final String PREFIX = "__recip_version1.0_#";
    private List<Chunk> allChunks = new ArrayList();
    public StringChunk deliveryTypeChunk;
    public StringChunk recipientDisplayNameChunk;
    public StringChunk recipientEmailChunk;
    public StringChunk recipientNameChunk;
    public int recipientNumber;
    public StringChunk recipientSMTPChunk;
    public ByteChunk recipientSearchChunk;
    private static POILogger logger = POILogFactory.getLogger(RecipientChunks.class);
    public static final MAPIProperty RECIPIENT_NAME = MAPIProperty.DISPLAY_NAME;
    public static final MAPIProperty DELIVERY_TYPE = MAPIProperty.ADDRTYPE;
    public static final MAPIProperty RECIPIENT_EMAIL_ADDRESS = MAPIProperty.EMAIL_ADDRESS;
    public static final MAPIProperty RECIPIENT_SEARCH = MAPIProperty.SEARCH_KEY;
    public static final MAPIProperty RECIPIENT_SMTP_ADDRESS = MAPIProperty.SMTP_ADDRESS;
    public static final MAPIProperty RECIPIENT_DISPLAY_NAME = MAPIProperty.RECIPIENT_DISPLAY_NAME;

    public static class RecipientChunksSorter implements Comparator<RecipientChunks> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
        @Override // java.util.Comparator
        public int compare(RecipientChunks recipientChunks, RecipientChunks recipientChunks2) {
            int i10 = recipientChunks.recipientNumber;
            int i11 = recipientChunks2.recipientNumber;
            if (i10 < i11) {
                return -1;
            }
            return i10 > i11 ? 1 : 0;
        }
    }

    public RecipientChunks(String str) {
        this.recipientNumber = -1;
        int iLastIndexOf = str.lastIndexOf(35);
        if (iLastIndexOf > -1) {
            try {
                this.recipientNumber = Integer.parseInt(str.substring(iLastIndexOf + 1), 16);
            } catch (NumberFormatException unused) {
                logger.log(7, "Invalid recipient number in name ".concat(str));
            }
        }
    }

    public Chunk[] getAll() {
        List<Chunk> list = this.allChunks;
        return (Chunk[]) list.toArray(new Chunk[list.size()]);
    }

    @Override // org.apache.poi.hsmf.datatypes.ChunkGroup
    public Chunk[] getChunks() {
        return getAll();
    }

    public String getRecipientEmailAddress() {
        StringChunk stringChunk = this.recipientSMTPChunk;
        if (stringChunk != null) {
            return stringChunk.getValue();
        }
        StringChunk stringChunk2 = this.recipientEmailChunk;
        if (stringChunk2 != null) {
            String value = stringChunk2.getValue();
            int iIndexOf = value.indexOf("/CN=");
            return iIndexOf == -1 ? value : value.substring(iIndexOf + 4);
        }
        StringChunk stringChunk3 = this.recipientNameChunk;
        if (stringChunk3 != null) {
            String value2 = stringChunk3.getValue();
            if (value2.indexOf(64) > -1) {
                return (value2.startsWith("'") && value2.endsWith("'")) ? S.i(value2, 1, 1) : value2;
            }
        }
        ByteChunk byteChunk = this.recipientSearchChunk;
        if (byteChunk == null) {
            return null;
        }
        String as7bitString = byteChunk.getAs7bitString();
        if (as7bitString.indexOf("SMTP:") != -1) {
            return as7bitString.substring(as7bitString.indexOf("SMTP:") + 5);
        }
        return null;
    }

    public String getRecipientName() {
        StringChunk stringChunk = this.recipientNameChunk;
        if (stringChunk != null) {
            return stringChunk.getValue();
        }
        StringChunk stringChunk2 = this.recipientDisplayNameChunk;
        if (stringChunk2 != null) {
            return stringChunk2.getValue();
        }
        return null;
    }

    @Override // org.apache.poi.hsmf.datatypes.ChunkGroup
    public void record(Chunk chunk) {
        if (chunk.getChunkId() == RECIPIENT_SEARCH.f27278id) {
            this.recipientSearchChunk = (ByteChunk) chunk;
        } else if (chunk.getChunkId() == RECIPIENT_NAME.f27278id) {
            this.recipientDisplayNameChunk = (StringChunk) chunk;
        } else if (chunk.getChunkId() == RECIPIENT_DISPLAY_NAME.f27278id) {
            this.recipientNameChunk = (StringChunk) chunk;
        } else if (chunk.getChunkId() == RECIPIENT_EMAIL_ADDRESS.f27278id) {
            this.recipientEmailChunk = (StringChunk) chunk;
        } else if (chunk.getChunkId() == RECIPIENT_SMTP_ADDRESS.f27278id) {
            this.recipientSMTPChunk = (StringChunk) chunk;
        } else if (chunk.getChunkId() == DELIVERY_TYPE.f27278id) {
            this.deliveryTypeChunk = (StringChunk) chunk;
        }
        this.allChunks.add(chunk);
    }
}
