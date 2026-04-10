package com.android.camera.description;

import android.view.View;
import com.android.camera.R;
import com.android.camera.description.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFastMotionDescription extends BaseDescriptionFragment {
    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        this.f12847a = "fastmotion_user_guide";
        this.b.addItemDecoration(new DescriptionItemDecoration(getContext()));
        ArrayList arrayList = new ArrayList();
        a.C0203a c0203a = new a.C0203a();
        c0203a.f12888a = R.string.g8s;
        c0203a.d = R.string.g8y;
        arrayList.add(new a(c0203a));
        a.C0203a c0203a2 = new a.C0203a();
        c0203a2.f12889c = getString(R.string.g8v) + " | 4X-30X";
        c0203a2.f12891g = R.raw.fastmotion_30x;
        c0203a2.f12892h = R.drawable.fastmotion_cover_30x;
        c0203a2.f12893i = 1.7777778f;
        c0203a2.f12894j = true;
        arrayList.add(new a(c0203a2));
        a.C0203a c0203a3 = new a.C0203a();
        c0203a3.f12889c = getString(R.string.g8x) + " | 60X-90X";
        c0203a3.f12891g = R.raw.fastmotion_90x;
        c0203a3.f12892h = R.drawable.fastmotion_cover_90x;
        c0203a3.f12893i = 1.7777778f;
        c0203a3.f12894j = true;
        arrayList.add(new a(c0203a3));
        a.C0203a c0203a4 = new a.C0203a();
        c0203a4.f12889c = getString(R.string.g8t) + " | 120X-150X";
        c0203a4.f12891g = R.raw.fastmotion_150x;
        c0203a4.f12892h = R.drawable.fastmotion_cover_150x;
        c0203a4.f12893i = 1.7777778f;
        c0203a4.f12894j = true;
        arrayList.add(new a(c0203a4));
        a.C0203a c0203a5 = new a.C0203a();
        c0203a5.f12889c = getString(R.string.g8w) + " | 300X-600X";
        c0203a5.f12891g = R.raw.fastmotion_750x;
        c0203a5.f12892h = R.drawable.fastmotion_cover_750x;
        c0203a5.f12893i = 1.7777778f;
        c0203a5.f12894j = true;
        arrayList.add(new a(c0203a5));
        a.C0203a c0203a6 = new a.C0203a();
        c0203a6.f12889c = getString(R.string.g8u) + " | 900X-1800X";
        c0203a6.f12891g = R.raw.fastmotion_1800x;
        c0203a6.f12892h = R.drawable.fastmotion_cover_1800x;
        c0203a6.f12893i = 1.7777778f;
        c0203a6.f12894j = true;
        arrayList.add(new a(c0203a6));
        a.C0203a c0203a7 = new a.C0203a();
        c0203a7.f12888a = R.string.g8o;
        c0203a7.d = R.string.g8p;
        arrayList.add(new a(c0203a7));
        this.b.setAdapter(new DescriptionAdapter(arrayList));
    }
}
