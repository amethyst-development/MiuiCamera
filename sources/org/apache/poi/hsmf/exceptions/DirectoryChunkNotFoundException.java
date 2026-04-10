package org.apache.poi.hsmf.exceptions;

import A.Q;

/* JADX INFO: loaded from: classes7.dex */
public final class DirectoryChunkNotFoundException extends Exception {
    private static final long serialVersionUID = 1;

    public DirectoryChunkNotFoundException(String str) {
        super(Q.e("Directory Chunk ", str, " was not found!"));
    }
}
