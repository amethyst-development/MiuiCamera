package com.android.camera.fragment;

import A.C0628t2;
import V3.j1;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13266a;
    public final /* synthetic */ Object b;

    public /* synthetic */ A(Object obj, int i10) {
        this.f13266a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f13266a) {
            case 0:
                FragmentMainContent fragmentMainContent = (FragmentMainContent) this.b;
                fragmentMainContent.getClass();
                j1 j1VarA = j1.a();
                if (C0628t2.f402f.d && j1VarA != null && j1VarA.isShowing() && fragmentMainContent.isAdded()) {
                    j1VarA.dismiss(2, 6);
                    break;
                }
                break;
            default:
                rh.h hVar = (rh.h) this.b;
                if (hVar.f28052p) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        qh.e eVar = hVar.f28046j;
                        if (eVar != null) {
                            eVar.c();
                        }
                        float rawY = motionEvent.getRawY();
                        hVar.f28048l = rawY;
                        hVar.f28049m = rawY;
                        hVar.f28050n = 0.0f;
                        hVar.u();
                    } else if (action == 1) {
                        if (motionEvent.getRawY() - hVar.f28048l <= hVar.d.getHeight() * 0.5f) {
                            hVar.r(1, false);
                        } else {
                            hVar.s();
                            qh.e eVar2 = hVar.f28046j;
                            if (eVar2 != null) {
                                eVar2.a(1);
                            }
                            hVar.r(1, true);
                        }
                    } else if (action == 2) {
                        float rawY2 = motionEvent.getRawY();
                        float f10 = (rawY2 - hVar.f28049m) + hVar.f28050n;
                        hVar.f28050n = f10;
                        if (f10 >= 0.0f) {
                            View view2 = hVar.e;
                            if (view2 == null) {
                                view2 = hVar.d;
                            }
                            view2.setTranslationY(f10);
                            hVar.f28041c.setAlpha((1.0f - Math.max(0.0f, Math.min(hVar.f28050n / hVar.f28053q, 1.0f))) * hVar.f28047k);
                        }
                        hVar.f28049m = rawY2;
                    }
                }
                break;
        }
        return true;
    }
}
