package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class DecoderException extends Exception {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DecoderException(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DecoderException(@Nullable Throwable th2) {
        super(th2);
    }

    public DecoderException(String str, @Nullable Throwable th2) {
        super(str, th2);
    }
}
