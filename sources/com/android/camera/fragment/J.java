package com.android.camera.fragment;

import V3.InterfaceC1082m;
import V3.O0;
import android.view.ViewGroup;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13486a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFragment f13487c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ J(FragmentTimerCapture fragmentTimerCapture, int i10, BaseModule baseModule) {
        this.f13487c = fragmentTimerCapture;
        this.b = i10;
        this.d = baseModule;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13486a) {
            case 0:
                O0 o02 = (O0) obj;
                FragmentTimerCapture fragmentTimerCapture = (FragmentTimerCapture) this.f13487c;
                fragmentTimerCapture.f13448k = this.b;
                Z.a.i().f21957x = true;
                fragmentTimerCapture.b.setVisibility(0);
                o02.le((BaseModule) this.d);
                o02.onStart();
                break;
            default:
                ((FragmentMiShotTopAlert) this.f13487c).lambda$initRightPartConfigs$2((ViewGroup) this.d, this.b, (InterfaceC1082m) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ J(FragmentMiShotTopAlert fragmentMiShotTopAlert, ViewGroup viewGroup, int i10) {
        this.f13487c = fragmentMiShotTopAlert;
        this.d = viewGroup;
        this.b = i10;
    }
}
