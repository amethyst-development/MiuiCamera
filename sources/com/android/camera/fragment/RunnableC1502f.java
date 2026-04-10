package com.android.camera.fragment;

import V3.InterfaceC1064d;
import android.view.View;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: renamed from: com.android.camera.fragment.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1502f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14141a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14142c;

    public /* synthetic */ RunnableC1502f(Object obj, boolean z4, int i10) {
        this.f14141a = i10;
        this.f14142c = obj;
        this.b = z4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.internal.ViewUtils.a(android.view.View, boolean):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14141a) {
            case 0:
                ((BaseFragment) this.f14142c).lambda$exclusiveRequest$1(this.b);
                break;
            case 1:
                ViewUtils.showKeyboard((View) this.f14142c, this.b);
                break;
            default:
                ((InterfaceC1064d) this.f14142c).switchThumbnailFunction(this.b);
                break;
        }
    }
}
