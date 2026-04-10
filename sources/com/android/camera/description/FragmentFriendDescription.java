package com.android.camera.description;

import android.view.View;
import com.android.camera.R;
import com.android.camera.description.a;
import java.util.ArrayList;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFriendDescription extends BaseDescriptionFragment {
    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        this.b.addItemDecoration(new DescriptionItemDecoration(getContext()));
        ArrayList arrayList = new ArrayList();
        a.C0203a c0203a = new a.C0203a();
        c0203a.d = R.string.fmy;
        arrayList.add(new a(c0203a));
        a.C0203a c0203a2 = new a.C0203a();
        c0203a2.b = getResources().getString(R.string.fn0, 1);
        c0203a2.f12890f = R.drawable.ic_friend_mode_description_1;
        c0203a2.e = getResources().getString(R.string.fn3, "5");
        c0203a2.f12894j = true;
        arrayList.add(new a(c0203a2));
        a.C0203a c0203a3 = new a.C0203a();
        c0203a3.b = getResources().getString(R.string.fn1, 2);
        c0203a3.f12890f = R.drawable.ic_friend_mode_description_2;
        c0203a3.d = C3594c.f29867m ? R.string.fn5 : R.string.fn4;
        c0203a3.f12894j = true;
        arrayList.add(new a(c0203a3));
        a.C0203a c0203a4 = new a.C0203a();
        c0203a4.b = getResources().getString(R.string.fn2, 3);
        c0203a4.f12890f = R.drawable.ic_friend_mode_description_3;
        c0203a4.e = getResources().getString(R.string.fn6, "5", "5");
        c0203a4.f12894j = true;
        arrayList.add(new a(c0203a4));
        this.b.setAdapter(new DescriptionAdapter(arrayList));
    }
}
