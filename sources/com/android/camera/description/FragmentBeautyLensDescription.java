package com.android.camera.description;

import android.view.View;
import com.android.camera.R;
import com.android.camera.description.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBeautyLensDescription extends BaseDescriptionFragment {
    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        this.f12847a = "beautyLens_user_guide";
        this.b.addItemDecoration(new DescriptionItemDecoration(getContext()));
        ArrayList arrayList = new ArrayList();
        a.C0203a c0203a = new a.C0203a();
        c0203a.f12888a = R.string.f24;
        c0203a.f12890f = R.drawable.beauty_description_img1;
        c0203a.d = R.string.f29;
        c0203a.f12894j = true;
        arrayList.add(new a(c0203a));
        a.C0203a c0203a2 = new a.C0203a();
        c0203a2.f12888a = R.string.f25;
        c0203a2.f12890f = R.drawable.beauty_description_img2;
        c0203a2.d = R.string.f2_;
        c0203a2.f12894j = true;
        arrayList.add(new a(c0203a2));
        a.C0203a c0203a3 = new a.C0203a();
        c0203a3.f12888a = R.string.f26;
        c0203a3.f12890f = R.drawable.beauty_description_img3;
        c0203a3.d = R.string.f2a;
        c0203a3.f12894j = true;
        arrayList.add(new a(c0203a3));
        a.C0203a c0203a4 = new a.C0203a();
        c0203a4.f12888a = R.string.f27;
        c0203a4.f12890f = R.drawable.beauty_description_img4;
        c0203a4.d = R.string.f2b;
        c0203a4.f12894j = true;
        arrayList.add(new a(c0203a4));
        this.b.setAdapter(new DescriptionAdapter(arrayList));
    }
}
