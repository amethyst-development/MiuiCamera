package com.android.camera.features.mode.capture;

import V3.j1;
import android.view.MotionEvent;
import android.view.View;
import b0.F;
import com.android.camera.guide.Banner;
import f0.d0;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13061a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13062c;

    public /* synthetic */ w(int i10, Object obj, Object obj2) {
        this.f13061a = i10;
        this.b = obj;
        this.f13062c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13061a) {
            case 0:
                V3.B b = (V3.B) obj;
                d0 d0Var = (d0) this.b;
                String str = d0Var.b.get(4);
                String strB = d0Var.B(4);
                List<com.android.camera.data.data.d> list = (List) this.f13062c;
                Iterator<com.android.camera.data.data.d> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().f12804p.equals(strB)) {
                            str = strB;
                        }
                    }
                }
                b.lh(list, 4, str);
                break;
            case 1:
                Banner.a((Banner) this.b, (MotionEvent) this.f13062c, (d3.m) obj);
                break;
            default:
                ((j1) obj).xa((F) this.b, (View) this.f13062c, 194);
                break;
        }
    }
}
