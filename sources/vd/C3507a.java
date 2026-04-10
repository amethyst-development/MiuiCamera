package vd;

import A.B2;
import Tc.t;
import java.io.File;

/* JADX INFO: renamed from: vd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3507a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f29375a;
    public static final String b;

    static {
        String str = t.f8590f;
        String str2 = File.separator;
        f29375a = B2.g(str, "program_binary", str2);
        b = B2.g(str, "ai_cache", str2);
    }
}
