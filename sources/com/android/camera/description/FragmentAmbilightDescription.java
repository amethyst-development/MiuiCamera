package com.android.camera.description;

import F3.f;
import P5.C0996g;
import P5.C0998h;
import android.view.View;
import b0.H;
import com.android.camera.R;
import com.android.camera.description.a;
import java.util.ArrayList;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class FragmentAmbilightDescription extends BaseDescriptionFragment {
    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        super.initView(view);
        this.f12847a = "ambilight_user_guide";
        this.b.addItemDecoration(new DescriptionItemDecoration(getContext()));
        C0996g c0996gY = f.T().Y();
        ArrayList arrayList = new ArrayList();
        a.C0203a c0203a = new a.C0203a();
        c0203a.f12888a = R.string.f0p;
        c0203a.d = R.string.f0j;
        c0203a.f12890f = R.drawable.ambilight_intro_crowd_moving_part1;
        c0203a.f12894j = true;
        a aVar = new a(c0203a);
        a.C0203a c0203a2 = new a.C0203a();
        c0203a2.d = R.string.f0k;
        c0203a2.f12890f = R.drawable.ambilight_intro_crowd_moving_part2;
        c0203a2.f12894j = true;
        a aVar2 = new a(c0203a2);
        a.C0203a c0203a3 = new a.C0203a();
        c0203a3.f12888a = R.string.f0u;
        c0203a3.d = R.string.f15;
        c0203a3.f12890f = R.drawable.ambilight_intro_traffic_light;
        c0203a3.f12894j = true;
        a aVar3 = new a(c0203a3);
        a.C0203a c0203a4 = new a.C0203a();
        c0203a4.f12888a = R.string.f0s;
        c0203a4.d = R.string.f0v;
        c0203a4.f12890f = R.drawable.ambilight_intro_silky_water_part1;
        c0203a4.f12894j = true;
        a aVar4 = new a(c0203a4);
        a.C0203a c0203a5 = new a.C0203a();
        c0203a5.d = R.string.f0w;
        c0203a5.f12890f = R.drawable.ambilight_intro_silky_water_part2;
        c0203a5.f12894j = true;
        a aVar5 = new a(c0203a5);
        a.C0203a c0203a6 = new a.C0203a();
        c0203a6.f12888a = R.string.f0q;
        c0203a6.d = R.string.f0m;
        c0203a6.f12890f = R.drawable.ambilight_intro_light_track;
        c0203a6.f12894j = true;
        a aVar6 = new a(c0203a6);
        a.C0203a c0203a7 = new a.C0203a();
        c0203a7.f12888a = R.string.f0r;
        c0203a7.e = getResources().getString(C0998h.s1(c0996gY) ? R.string.f0n : R.string.f0o, 30);
        c0203a7.f12890f = R.drawable.ambilight_intro_magic_star;
        c0203a7.f12894j = true;
        a aVar7 = new a(c0203a7);
        a.C0203a c0203a8 = new a.C0203a();
        c0203a8.f12888a = R.string.f0t;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c0203a8.e = c3593b.w1() ? getResources().getString(R.string.f0y) : getResources().getString(R.string.f0x, 30);
        c0203a8.f12890f = R.drawable.ambilight_intro_star_track;
        c0203a8.f12894j = true;
        a aVar8 = new a(c0203a8);
        if (c3593b.w1()) {
            H h10 = (H) Z.a.a().v(H.class);
            if (h10.isContain(String.valueOf(0), h10.getItems(), false)) {
                arrayList.add(aVar7);
            }
            arrayList.add(aVar8);
            arrayList.add(aVar3);
            arrayList.add(aVar4);
            arrayList.add(aVar5);
            arrayList.add(aVar6);
        } else {
            arrayList.add(aVar);
            arrayList.add(aVar2);
            arrayList.add(aVar3);
            arrayList.add(aVar4);
            arrayList.add(aVar5);
            arrayList.add(aVar6);
            arrayList.add(aVar7);
            arrayList.add(aVar8);
        }
        this.b.setAdapter(new DescriptionAdapter(arrayList));
    }
}
