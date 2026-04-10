package defpackage;

import Z.a;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.xiaomi.camera.basic.Global;
import h3.AbstractC2681a;

/* JADX INFO: renamed from: 嘣嘯嘭噮嘡嘮嘤嘲嘯嘩嘤噮嘣嘡嘭嘥嘲嘡噮嘩嘮嘰嘵嘴嘤嘥嘶嘩嘣嘥噮嘤嘥嘶嘩嘣嘥嘳噮嘎噱嘇, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public class C0482 extends AbstractC2681a {
    @Override // h3.AbstractC2681a
    public final boolean a() {
        return o.e().equals(Global.getContext().getString(R.string.f65));
    }

    @Override // h3.AbstractC2681a
    public final int b() {
        return 3;
    }

    @Override // h3.AbstractC2681a
    public final int c() {
        return 1;
    }

    @Override // h3.AbstractC2681a
    public int d() {
        return 20611;
    }

    @Override // h3.AbstractC2681a
    public int e() {
        return 10007;
    }

    @Override // h3.AbstractC2681a
    public final boolean f() {
        String strL = a.f().l("pref_camera_handle_zoom", Global.getApplication().getResources().getStringArray(O9.a.pref_camera_handle_function_customize_zoom_entryvalues)[0]);
        return strL.equals(Global.getContext().getString(R.string.f6r)) || strL.equals(Global.getContext().getString(R.string.f6q));
    }

    @Override // h3.AbstractC2681a
    public final boolean g() {
        String strL = a.f().l("pref_camera_handle_zoom", Global.getApplication().getResources().getStringArray(O9.a.pref_camera_handle_function_customize_zoom_entryvalues)[0]);
        return strL.equals(Global.getContext().getString(R.string.f6p)) || strL.equals(Global.getContext().getString(R.string.f6q));
    }

    @Override // h3.AbstractC2681a
    public final boolean h() {
        return true;
    }
}
