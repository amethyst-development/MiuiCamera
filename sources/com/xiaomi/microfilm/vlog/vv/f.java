package com.xiaomi.microfilm.vlog.vv;

import A.X;
import androidx.viewpager.widget.ViewPager;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVVPreview f18988a;

    public f(FragmentVVPreview fragmentVVPreview) {
        this.f18988a = fragmentVVPreview;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i10, float f10, int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        FragmentVVPreview fragmentVVPreview = this.f18988a;
        X.k(i10, "onPageSelected position=", ((BaseFragmentV2) fragmentVVPreview).TAG);
        Nf.j jVar = fragmentVVPreview.f18883f;
        if (jVar != null) {
            VVItem vVItemB = fragmentVVPreview.e.b(i10);
            ((FragmentVVGallery) jVar.f5872a).f18879n = vVItemB;
            FragmentVVGallery.ah(vVItemB);
            VVItem vVItemB2 = fragmentVVPreview.e.b(i10);
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_vlog";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("value_vv_click_play_template: " + vVItemB2.f18951a, "attr_vv_template_name_click");
            iVar.d();
        }
    }
}
