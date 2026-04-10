package com.google.firebase.encoders;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class EncodingException extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EncodingException(@NonNull String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public EncodingException(@NonNull String str, @NonNull Exception exc) {
        super(str, exc);
    }
}
