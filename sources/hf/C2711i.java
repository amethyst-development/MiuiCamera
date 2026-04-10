package hf;

import java.io.File;
import java.io.IOException;
import lf.p;

/* JADX INFO: renamed from: hf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2711i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2711i f22500a = new C2711i();

    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) {
        IOException exception = (IOException) obj2;
        kotlin.jvm.internal.l.f((File) obj, "<unused var>");
        kotlin.jvm.internal.l.f(exception, "exception");
        throw exception;
    }
}
