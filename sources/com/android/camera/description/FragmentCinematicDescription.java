package com.android.camera.description;

import android.view.View;
import com.android.camera.R;
import com.android.camera.description.a;
import java.util.ArrayList;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCinematicDescription extends BaseDescriptionFragment {
    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        this.f12847a = "cinematic_user_guide";
        this.b.addItemDecoration(new DescriptionItemDecoration(getContext()));
        ArrayList arrayList = new ArrayList();
        a.C0203a c0203a = new a.C0203a();
        c0203a.f12888a = R.string.f__;
        c0203a.d = R.string.f_9;
        c0203a.f12890f = R.drawable.cinematic_auto_focus_cover;
        arrayList.add(new a(c0203a));
        a.C0203a c0203a2 = new a.C0203a();
        c0203a2.f12888a = R.string.f_b;
        c0203a2.d = R.string.f_a;
        c0203a2.f12890f = R.drawable.cinematic_image_bokeh;
        arrayList.add(new a(c0203a2));
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.A();
        this.b.setAdapter(new DescriptionAdapter(arrayList));
    }
}
