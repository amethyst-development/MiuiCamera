package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark;

import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.CacheControl;
import z8.C3764d;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2.a f15325a;
    public static final CacheControl b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CacheControl f15326c;

    static {
        C3764d.a.C0460a c0460a = new C3764d.a.C0460a(new File(androidx.concurrent.futures.a.g(Global.getApplication().getCacheDir().getAbsolutePath(), "/photo_editor"), "text"));
        b = new CacheControl.Builder().noTransform().maxAge(5, TimeUnit.DAYS).build();
        f15326c = CacheControl.FORCE_CACHE;
        Object objB = C3764d.a(new C3764d.a("https://thm.market.xiaomi.com", c0460a, null, null, null, 1006)).b(V2.a.class);
        l.e(objB, "create(...)");
        f15325a = (V2.a) objB;
    }
}
