package hf;

import java.io.File;

/* JADX INFO: renamed from: hf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2703a extends C2707e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2703a(File file) {
        super(file, null, "Cannot list files in a directory");
        kotlin.jvm.internal.l.f(file, "file");
    }
}
