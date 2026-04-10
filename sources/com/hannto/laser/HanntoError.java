package com.hannto.laser;

import g.C2616b;

/* JADX INFO: loaded from: classes3.dex */
public class HanntoError extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18055a;
    public final C2616b networkResponse;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HanntoError() {
        this.networkResponse = null;
    }

    public long getNetworkTimeMs() {
        return this.f18055a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HanntoError(C2616b c2616b) {
        this.networkResponse = c2616b;
    }

    public HanntoError(String str) {
        super(str);
        this.networkResponse = null;
    }

    public HanntoError(String str, Throwable th2) {
        super(str, th2);
        this.networkResponse = null;
    }

    public HanntoError(Throwable th2) {
        super(th2);
        this.networkResponse = null;
    }
}
