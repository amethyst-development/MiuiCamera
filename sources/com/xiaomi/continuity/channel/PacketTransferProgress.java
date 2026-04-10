package com.xiaomi.continuity.channel;

/* JADX INFO: loaded from: classes5.dex */
public class PacketTransferProgress {
    private long totalLength;
    private int transferState;
    private long transferredLength;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PacketTransferProgress() {
        this.transferState = 1;
        this.totalLength = -1L;
        this.transferredLength = 0L;
    }

    public long getTotalLength() {
        return this.totalLength;
    }

    public int getTransferState() {
        return this.transferState;
    }

    public long getTransferredLength() {
        return this.transferredLength;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PacketTransferProgress(int i10) {
        this.totalLength = -1L;
        this.transferredLength = 0L;
        this.transferState = i10;
    }
}
