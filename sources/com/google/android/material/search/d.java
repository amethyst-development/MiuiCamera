package com.google.android.material.search;

import android.animation.Animator;
import android.os.IInterface;
import android.os.ResultReceiver;
import b0.C1302i;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.X0;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.animation.AnimatableView;
import com.xiaomi.continuity.netbus.d;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import lc.C2901c;
import lc.InterfaceC2902d;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements AnimatableView.Listener, C2901c.a, d.e, FlowableOnSubscribe, g.b, OnSuccessListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f17848a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [X0.d.subscribe(io.reactivex.MaybeEmitter):void, com.android.camera.litegallery.GalleryContainerManager.onStart():void, com.google.android.material.search.SearchBarAnimationHelper.startOnLoadAnimation(com.google.android.material.search.SearchBar):void, com.xiaomi.continuity.netbus.NetBusManager.<init>(android.content.Context):void, lc.e.b(lc.d):void] */
    public /* synthetic */ d(Object obj) {
        this.f17848a = obj;
    }

    @Override // com.xiaomi.continuity.netbus.d.e
    public void a(IInterface iInterface) {
        ((com.xiaomi.continuity.netbus.c) iInterface).j((ResultReceiver) this.f17848a);
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        ((InterfaceC2902d) this.f17848a).b(i10, str);
    }

    @Override // com.google.android.material.animation.AnimatableView.Listener
    public void onAnimationEnd() {
        ((Animator) this.f17848a).start();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((X0) this.f17848a).invoke(obj);
    }

    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter flowableEmitter) {
        ((m3.n) this.f17848a).f24039a = flowableEmitter;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // r2.g.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3211a updateResource(int i10) {
        boolean z4;
        C1302i c1302i = (C1302i) this.f17848a;
        if (!(c1302i.h() != 0)) {
            e0.q qVarF = Z.a.f();
            z4 = com.android.camera.data.data.j.G(qVarF.B(qVarF.f21573r));
        }
        boolean z7 = c1302i.h() != 0;
        C3211a c3211a = new C3211a();
        c3211a.f27802a = R.drawable.ic_video_cclock_menu;
        c3211a.b = 0;
        c3211a.f27803c = R.string.f7i;
        c3211a.f27804f = null;
        c3211a.f27805g = z4;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = R.string.f7i;
        c3211a.e = null;
        c3211a.f27808j = z7;
        c3211a.f27809k = true;
        return c3211a;
    }
}
