package com.android.camera.fragment.top;

import C3.C0774b;
import android.view.MotionEvent;
import b0.C1327v;
import com.android.camera2.compat.theme.custom.mm.top.F0;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import java.util.function.Function;

/* JADX INFO: renamed from: com.android.camera.fragment.top.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1537y implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14950a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1537y(Object obj, int i10) {
        this.f14950a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f14950a) {
            case 0:
                C1327v c1327v = (C1327v) obj;
                return Boolean.valueOf(c1327v.B(c1327v.getKey(((FragmentTopMenu) this.b).mCurrentMode)));
            case 1:
                return FragmentTopEditor.initConfirmBar$lambda$19$lambda$9$lambda$6((F0) this.b, obj);
            case 2:
                MotionEvent motionEvent = (MotionEvent) this.b;
                return Integer.valueOf(((a4.d) obj).kh((int) motionEvent.getX(), (int) motionEvent.getY()));
            default:
                return (Boolean) ((C0774b) this.b).invoke(obj);
        }
    }
}
