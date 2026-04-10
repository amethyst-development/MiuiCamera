package org.apache.poi.hsmf.datatypes;

import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.poi.hsmf.datatypes.Types;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Chunk {
    public static final String DEFAULT_NAME_PREFIX = "__substg1.0_";
    protected int chunkId;
    protected String namePrefix;
    protected Types.MAPIType type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Chunk(String str, int i10, Types.MAPIType mAPIType) {
        this.namePrefix = str;
        this.chunkId = i10;
        this.type = mAPIType;
    }

    public int getChunkId() {
        return this.chunkId;
    }

    public String getEntryName() {
        String strAsFileEnding = this.type.asFileEnding();
        String hexString = Integer.toHexString(this.chunkId);
        while (hexString.length() < 4) {
            hexString = SessionDescription.SUPPORTED_SDP_VERSION.concat(hexString);
        }
        return this.namePrefix + hexString.toUpperCase() + strAsFileEnding.toUpperCase();
    }

    public Types.MAPIType getType() {
        return this.type;
    }

    public abstract void readValue(InputStream inputStream) throws IOException;

    public abstract void writeValue(OutputStream outputStream) throws IOException;

    public Chunk(int i10, Types.MAPIType mAPIType) {
        this(DEFAULT_NAME_PREFIX, i10, mAPIType);
    }
}
