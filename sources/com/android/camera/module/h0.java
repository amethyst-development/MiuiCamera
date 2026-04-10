package com.android.camera.module;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcelable;
import com.xiaomi.milive.mode.MiLiveMasterModule;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15655a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15656c;
    public final /* synthetic */ Parcelable d;

    public /* synthetic */ h0(Object obj, Object obj2, Parcelable parcelable, int i10) {
        this.f15655a = i10;
        this.b = obj;
        this.f15656c = obj2;
        this.d = parcelable;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.WideSelfieModule.K8(android.graphics.Bitmap, android.graphics.Rect, android.graphics.Rect):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.milive.mode.MiLiveMasterModule.fa(com.xiaomi.milive.mode.MiLiveMasterModule, java.lang.String, android.net.Uri):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15655a) {
            case 0:
                WideSelfieModule.lambda$onPreviewUpdate$0((Bitmap) this.b, (Rect) this.f15656c, (Rect) this.d);
                break;
            default:
                ((MiLiveMasterModule) this.b).lambda$onNewUriArrived$14((String) this.f15656c, (Uri) this.d);
                break;
        }
    }
}
