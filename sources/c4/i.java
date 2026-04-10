package c4;

import android.text.TextUtils;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f11670a;

    static {
        String strA = Wb.f.a("res_type_debug");
        if (TextUtils.isEmpty(strA)) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            strA = (c3593b.v1() && c3593b.e.V1()) ? "leica" : c3593b.v1() ? "oxanium" : "normal";
        }
        strA.getClass();
        if (strA.equals("oxanium")) {
            f11670a = new m();
            return;
        }
        if (!strA.equals("leica")) {
            f11670a = new l();
            return;
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        j kVar = null;
        String str = C3593b.J() ? "lc.resource.MiTopConfigResourcesCompatLeicaSp" : null;
        if (TextUtils.isEmpty(str)) {
            kVar = new k();
        } else {
            try {
                kVar = (j) Class.forName("com.android.camera.data.data.compat." + str).newInstance();
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                Log.w("ResourceCompat", e);
            }
        }
        f11670a = kVar;
    }
}
