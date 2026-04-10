package com.android.camera.ui;

import java.io.FileDescriptor;

/* JADX INFO: renamed from: com.android.camera.ui.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1589u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileDescriptor f17071a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17072c;

    public C1589u(FileDescriptor fileDescriptor, long j10, long j11) {
        this.f17071a = fileDescriptor;
        this.b = j10;
        this.f17072c = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1589u)) {
            return false;
        }
        C1589u c1589u = (C1589u) obj;
        return kotlin.jvm.internal.l.a(this.f17071a, c1589u.f17071a) && this.b == c1589u.b && this.f17072c == c1589u.f17072c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17072c) + K2.j.d(this.f17071a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "FDParams(fd=" + this.f17071a + ", offset=" + this.b + ", length=" + this.f17072c + ")";
    }
}
