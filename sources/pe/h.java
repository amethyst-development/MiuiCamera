package pe;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends IOException {
    public h(int i10, long j10) {
        super("Response code can't handled on internal " + i10 + " with current offset " + j10);
    }
}
