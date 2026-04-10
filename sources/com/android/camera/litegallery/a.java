package com.android.camera.litegallery;

import Mf.f;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Size;
import com.android.camera.log.Log;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f15536j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f15537a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f15538c;
    public Bitmap d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Size f15539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CompletableFuture f15541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerBaseItemHolder f15542i;

    /* JADX INFO: renamed from: com.android.camera.litegallery.a$a, reason: collision with other inner class name */
    public interface InterfaceC0215a {
        void a();

        void b();

        boolean isPlaying();
    }

    static {
        String str = b.f15543a;
        f15536j = "LGal_".concat("GalleryInnerItemPara");
    }

    public final synchronized Bitmap a() {
        if (c()) {
            Log.w(f15536j, "getBitmap return null；isInactive is true", new Object[0]);
            return null;
        }
        Bitmap bitmap = this.d;
        if (bitmap == null || bitmap.isRecycled()) {
            Log.w(f15536j, "getBitmap return null", new Object[0]);
            return null;
        }
        return this.d;
    }

    public final boolean b() {
        return (this.f15537a & 2) == 2;
    }

    public final boolean c() {
        return (this.f15537a & 1) != 1;
    }

    public final void d(boolean z4) {
        int i10 = this.f15537a;
        if (z4) {
            this.f15537a |= 4;
        } else {
            this.f15537a &= -5;
        }
        String str = f15536j;
        StringBuilder sbG = f.g(i10, "setFakeUri: oldState: ", ", newState: ");
        sbG.append(this.f15537a);
        Log.d(str, sbG.toString(), new Object[0]);
    }

    public final void e(CompletableFuture completableFuture) {
        CompletableFuture completableFuture2;
        if (completableFuture == null && (completableFuture2 = this.f15541h) != null && !completableFuture2.isCancelled()) {
            this.f15541h.cancel(true);
        }
        this.f15541h = completableFuture;
    }

    public final void f(boolean z4) {
        int i10 = this.f15537a;
        if (z4) {
            this.f15537a &= -2;
        } else {
            this.f15537a |= 1;
        }
        String str = f15536j;
        StringBuilder sbG = f.g(i10, "setInactive: oldState: ", ", newState: ");
        sbG.append(this.f15537a);
        Log.d(str, sbG.toString(), new Object[0]);
    }

    public final void g(boolean z4) {
        int i10 = this.f15537a;
        if (z4) {
            this.f15537a |= 8;
        } else {
            this.f15537a &= -9;
        }
        String str = f15536j;
        StringBuilder sbG = f.g(i10, "setNeedWaitActive: oldState: ", ", newState: ");
        sbG.append(this.f15537a);
        Log.d(str, sbG.toString(), new Object[0]);
    }

    public final void h(Bitmap bitmap) {
        this.d = c() ? null : bitmap;
        if (bitmap != null) {
            synchronized (this) {
            }
        }
    }
}
