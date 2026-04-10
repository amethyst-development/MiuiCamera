package com.android.camera.module;

import A.J2;
import A.W3;
import Xb.C1116f;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import com.android.camera.SensorStateManager;
import com.android.camera.module.loader.base.StartControl;
import java.util.ArrayList;
import o5.C3090f;
import q5.InterfaceC3182c;

/* JADX INFO: loaded from: classes2.dex */
public interface K {
    void Aa(Uri uri, boolean z4, String str, boolean z7);

    J2 B();

    boolean C9();

    C3090f Cf();

    boolean E6();

    void E8();

    ArrayList<Uri> E9();

    void Eg(boolean z4);

    ba.d Fb();

    boolean Fh();

    void G(boolean z4);

    void G3();

    void Gd(Bitmap bitmap);

    z3.b H4();

    void H9(Uri uri, boolean z4);

    void K9(Bundle bundle);

    l4.j L2();

    void Ma(float[] fArr);

    void S(L3.a aVar);

    void T(int i10);

    void T6();

    void U7();

    void V2(int i10);

    boolean Yf();

    void Z(int i10, int i11);

    InterfaceC3182c Z5();

    void Z6();

    C1116f Zb();

    void Zc(boolean z4);

    int Zh();

    void a1();

    void ac(StartControl startControl);

    boolean d1();

    c1.l getModeUI();

    int getOrientation();

    Oe.a getSurfaceTexture();

    long h0();

    void h7();

    boolean h8();

    void hb();

    void i1(int i10, boolean z4);

    void i8();

    void ie(W3 w32, boolean z4, boolean z7);

    boolean isActivityPaused();

    void jc(int i10);

    void ke(String str);

    void mf(String str);

    void n();

    void n3(int i10);

    boolean na();

    void notifyDataChanged(int i10, int i11);

    W3 rf();

    k3.k s();

    boolean sc();

    void setClickEnable(boolean z4);

    void sf(J j10, boolean z4);

    int tb();

    void v2();

    void v9(int i10, Rect rect);

    J x0();

    void x2(String str);

    void y7();

    void yh(M9.c cVar);

    SensorStateManager zh();
}
