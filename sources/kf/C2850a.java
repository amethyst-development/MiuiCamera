package kf;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: kf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2850a extends Error {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2850a() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2850a(String message) {
        super(message);
        l.f(message, "message");
    }
}
