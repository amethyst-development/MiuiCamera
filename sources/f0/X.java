package f0;

import com.xiaomi.camera.basic.Global;
import f0.w0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class X extends com.android.camera.data.data.e implements w0 {
    public static final String g() {
        String str = null;
        for (com.android.camera.data.data.d dVar : ((d0) Z.a.i().v(d0.class)).E()) {
            if (dVar.f12799k == O9.f.beauty_fragment_tab_name_3d_beauty) {
                str = dVar.f12804p;
            }
        }
        return str;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        Global.getApplication();
        ArrayList arrayList = this.f12815a;
        if (arrayList != null) {
            arrayList.clear();
        }
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        String str = null;
        String str2 = null;
        for (com.android.camera.data.data.d dVar : d0Var.E()) {
            int i10 = dVar.f12799k;
            if (i10 == O9.f.beauty_fragment_tab_name_3d_beauty) {
                str2 = dVar.f12804p;
            } else if (i10 == O9.f.beauty_fragment_tab_name_makeups) {
                str = dVar.f12804p;
            }
        }
        if (str == null && str2 == null) {
            return;
        }
        ArrayList arrayListH = d0Var.f21800f0.h(d0Var.C(str2), aVar2.f12822c, str2);
        if (this.f12815a == null) {
            this.f12815a = new ArrayList();
        }
        this.f12815a.addAll(arrayListH);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.camera_guide_animation_portrait_star_new;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "multiplePortraitStar";
    }
}
