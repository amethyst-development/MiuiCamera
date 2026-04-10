package me;

import java.io.IOException;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: me.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2978c extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IOException f24146a;
    public final AbstractC2977b b;

    public C2978c(IOException ioe, AbstractC2977b causeReason) {
        l.f(ioe, "ioe");
        l.f(causeReason, "causeReason");
        this.f24146a = ioe;
        this.b = causeReason;
    }
}
