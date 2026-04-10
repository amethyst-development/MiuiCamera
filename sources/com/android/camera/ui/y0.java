package com.android.camera.ui;

import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import java.util.function.Function;
import p3.s;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17102a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17103c;

    public /* synthetic */ y0(int i10, Object obj, Object obj2) {
        this.f17102a = i10;
        this.b = obj;
        this.f17103c = obj2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17102a) {
            case 0:
                return Boolean.valueOf(((V3.B) obj).mc((MotionEvent) this.f17103c, w0.this.f17091m));
            default:
                s.a aVar = (s.a) this.b;
                aVar.getClass();
                return p3.s.this.b(((FragmentActivity) this.f17103c).getSupportFragmentManager(), ((T.c) obj).f8495a);
        }
    }
}
