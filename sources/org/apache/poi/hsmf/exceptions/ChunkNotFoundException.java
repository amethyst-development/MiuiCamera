package org.apache.poi.hsmf.exceptions;

import androidx.concurrent.futures.a;

/* JADX INFO: loaded from: classes7.dex */
public final class ChunkNotFoundException extends Exception {
    private static final long serialVersionUID = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ChunkNotFoundException() {
        super("Chunk not found");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ChunkNotFoundException(String str) {
        super(a.g(str, " was named, but not found in POIFS object"));
    }
}
