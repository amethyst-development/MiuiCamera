package com.android.camera.ui;

import android.os.HandlerThread;
import qb.c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16978a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16979c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p0(Object obj, int i10, int i11, int i12) {
        this.f16978a = i12;
        this.d = obj;
        this.b = i10;
        this.f16979c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        switch (this.f16978a) {
            case 0:
                HandlerThread handlerThread = TextureVideoView.f16641s;
                TextureVideoView textureVideoView = (TextureVideoView) this.d;
                textureVideoView.getClass();
                int i11 = this.b;
                if (i11 <= 0 || (i10 = this.f16979c) <= 0) {
                    return;
                }
                textureVideoView.h(i11, i10);
                return;
            default:
                c.i iVar = (c.i) this.d;
                int i12 = this.b;
                int i13 = this.f16979c;
                synchronized (iVar.f27701a.f27684l) {
                    try {
                        for (qb.b bVar : iVar.f27701a.f27684l) {
                            if (bVar != null) {
                                bVar.onDisconnection(i12, i13);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
