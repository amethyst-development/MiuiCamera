package com.android.camera.description;

import F3.f;
import P5.C0996g;
import P5.C0998h;
import android.view.View;
import com.android.camera.R;
import com.android.camera.description.a;
import java.util.ArrayList;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class FragmentStreetDescription extends BaseDescriptionFragment {
    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        this.f12847a = "street_user_guide";
        this.b.addItemDecoration(new DescriptionItemDecoration(getContext()));
        ArrayList arrayList = new ArrayList();
        C0996g c0996gY = f.T().Y();
        if (C0998h.R2(c0996gY)) {
            a.C0203a c0203a = new a.C0203a();
            c0203a.f12888a = R.string.gno;
            c0203a.d = R.string.gnn;
            c0203a.f12890f = R.drawable.desc_street_image_super_viewfinder;
            arrayList.add(new a(c0203a));
        }
        C3593b.C0436b.f29857a.W();
        if (c0996gY != null && c0996gY.q0()) {
            a.C0203a c0203a2 = new a.C0203a();
            c0203a2.f12888a = R.string.f_u;
            c0203a2.d = R.string.f_v;
            c0203a2.f12890f = R.drawable.clear_subject_capture_image_res;
            arrayList.add(new a(c0203a2));
        }
        if (c0996gY == null || (c0996gY.R() & 64) == 0) {
            a.C0203a c0203a3 = new a.C0203a();
            c0203a3.f12888a = R.string.gnr;
            c0203a3.d = R.string.gnq;
            arrayList.add(new a(c0203a3));
        }
        this.b.setAdapter(new DescriptionAdapter(arrayList));
    }
}
