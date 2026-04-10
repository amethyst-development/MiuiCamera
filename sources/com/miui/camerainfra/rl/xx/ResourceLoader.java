package com.miui.camerainfra.rl.xx;

import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/miui/camerainfra/rl/xx/ResourceLoader;", "", "<init>", "()V", "", "encryptedBytes", "LWe/s;", "nativeDT", "([B)V", "Ljava/io/InputStream;", "inputStream", "nativeDR", "(Ljava/io/InputStream;)Ljava/io/InputStream;", "resgurad-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ResourceLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ResourceLoader f18086a = new ResourceLoader();

    static {
        System.loadLibrary("resource_loader");
    }

    public static final InputStream a(InputStream inputStream) {
        return f18086a.nativeDR(inputStream);
    }

    public static final void b(byte[] bArr) {
        f18086a.nativeDT(bArr);
    }

    private final native InputStream nativeDR(InputStream inputStream);

    private final native void nativeDT(byte[] encryptedBytes);
}
