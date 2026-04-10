package com.google.android.exoplayer2.database;

import android.database.SQLException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class DatabaseIOException extends IOException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DatabaseIOException(SQLException sQLException) {
        super(sQLException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DatabaseIOException(SQLException sQLException, String str) {
        super(str, sQLException);
    }
}
