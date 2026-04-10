package com.xiaomi.continuity.channel;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SendResultCallback f18627a;
    public final Executor b;

    public f(SendResultCallback sendResultCallback, Executor executor) {
        attachInterface(this, "com.xiaomi.continuity.channel.ISendResultCallback");
        Objects.requireNonNull(sendResultCallback, "invalid null lListener");
        this.f18627a = sendResultCallback;
        this.b = executor;
    }
}
