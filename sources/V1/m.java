package V1;

import A.C0594m2;
import P5.C0996g;
import P5.C0998h;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import f0.d0;
import f0.s0;
import io.reactivex.Completable;
import j4.C2792a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r2.g;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8930a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f8931c;
    public LinearLayout d;
    public Af.m e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N2.b f8932f = new N2.b(this, 1);

    public m(ViewGroup viewGroup, boolean z4, Af.m mVar) {
        ArrayList arrayList;
        g.a shineItemBuilder;
        List listEmptyList;
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            listEmptyList = Collections.emptyList();
        } else {
            this.b = new ArrayList();
            s0 s0VarI = Z.a.i();
            ArrayList arrayList2 = this.b;
            TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
            g.a flashItemBuilder = topConfigItemUtil.getFlashItemBuilder();
            flashItemBuilder.getClass();
            arrayList2.add(new r2.g(flashItemBuilder));
            if (C0998h.j3(c0996gP)) {
                arrayList = this.b;
                shineItemBuilder = topConfigItemUtil.getMasterFilterItemBuilder();
            } else {
                if (((d0) s0VarI.v(d0.class)).f21805i == 5) {
                    arrayList = this.b;
                    shineItemBuilder = topConfigItemUtil.getShineItemBuilder();
                }
                ArrayList arrayList3 = this.b;
                g.a useGuideItemBuilder = TopBarUtils.getUseGuideItemBuilder();
                C0594m2.o(useGuideItemBuilder, useGuideItemBuilder, arrayList3);
                C3593b.C0436b.f29857a.c0();
                if (C2792a.c() && D.a.b()) {
                    ArrayList arrayList4 = this.b;
                    g.a aVar = new g.a();
                    aVar.f27827a = 531;
                    aVar.f27828c = new k(0);
                    aVar.e = new H1.e(2);
                    androidx.constraintlayout.core.a.h(aVar, arrayList4);
                }
                ArrayList arrayList5 = this.b;
                g.a aVar2 = new g.a();
                aVar2.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB24_R6G6B6;
                aVar2.f27828c = new i(0);
                aVar2.e = new j(0);
                androidx.constraintlayout.core.a.h(aVar2, arrayList5);
                listEmptyList = this.b;
            }
            C0594m2.o(shineItemBuilder, shineItemBuilder, arrayList);
            ArrayList arrayList32 = this.b;
            g.a useGuideItemBuilder2 = TopBarUtils.getUseGuideItemBuilder();
            C0594m2.o(useGuideItemBuilder2, useGuideItemBuilder2, arrayList32);
            C3593b.C0436b.f29857a.c0();
            if (C2792a.c()) {
                ArrayList arrayList42 = this.b;
                g.a aVar3 = new g.a();
                aVar3.f27827a = 531;
                aVar3.f27828c = new k(0);
                aVar3.e = new H1.e(2);
                androidx.constraintlayout.core.a.h(aVar3, arrayList42);
            }
            ArrayList arrayList52 = this.b;
            g.a aVar22 = new g.a();
            aVar22.f27827a = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB24_R6G6B6;
            aVar22.f27828c = new i(0);
            aVar22.e = new j(0);
            androidx.constraintlayout.core.a.h(aVar22, arrayList52);
            listEmptyList = this.b;
        }
        int size = listEmptyList.size();
        this.f8930a = size;
        if (size > 0) {
            this.e = mVar;
            LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.cine_config_container);
            this.f8931c = linearLayout;
            if (linearLayout == null) {
                LinearLayout linearLayout2 = new LinearLayout(viewGroup.getContext());
                this.f8931c = linearLayout2;
                linearLayout2.setId(R.id.cine_config_container);
                viewGroup.addView(this.f8931c);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f8931c.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.addRule(13);
                int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(R.dimen.cfw);
                int dimensionPixelSize2 = viewGroup.getResources().getDimensionPixelSize(R.dimen.dn9);
                int dimensionPixelSize3 = viewGroup.getResources().getDimensionPixelSize(R.dimen.cfy);
                int i10 = 0;
                while (true) {
                    int i11 = this.f8930a;
                    if (i10 >= i11) {
                        break;
                    }
                    int iMin = i10 == 0 ? (((Math.min(C3290b.g(5).width(), C3290b.g(5).height()) - dimensionPixelSize3) / 2) - (((this.f8930a / 2) - 1) * (dimensionPixelSize + dimensionPixelSize2))) - dimensionPixelSize2 : i10 == i11 / 2 ? dimensionPixelSize3 : dimensionPixelSize;
                    StrikethroughImageView strikethroughImageView = new StrikethroughImageView(viewGroup.getContext());
                    strikethroughImageView.setOnClickListener(this.f8932f);
                    strikethroughImageView.setTag(Integer.valueOf(i10));
                    this.f8931c.addView(strikethroughImageView);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) strikethroughImageView.getLayoutParams();
                    layoutParams2.setMarginStart(iMin);
                    layoutParams2.gravity = 16;
                    M.i.l(855638016, 1.0f, strikethroughImageView);
                    a((r2.g) this.b.get(i10), strikethroughImageView);
                    i10++;
                }
            }
            b(0, z4);
        }
    }

    public static void a(r2.g gVar, ImageView imageView) {
        int i10;
        Context context = imageView.getContext();
        if (gVar.f27820c == 193) {
            gVar.d = !((b0.D) Z.a.a().v(b0.D.class)).y(164);
        }
        g.c cVar = gVar.f27822g;
        r2.h hVarUpdateResource = cVar != null ? cVar.updateResource(164) : null;
        if (hVarUpdateResource == null || (i10 = hVarUpdateResource.f27833a) <= 0) {
            imageView.setImageDrawable(null);
            imageView.setBackground(null);
            return;
        }
        imageView.setImageDrawable(ContextCompat.getDrawable(context, i10));
        boolean z4 = hVarUpdateResource.f27838i;
        boolean z7 = hVarUpdateResource.f27837h;
        if (z4 || !z7) {
            imageView.setColorFilter(z7 ? com.android.camera.data.data.o.x() : ContextCompat.getColor(imageView.getContext(), R.color.top_config_color_mm), PorterDuff.Mode.MULTIPLY);
        } else {
            imageView.setColorFilter(0);
        }
        if (gVar.f27820c == 193 && ((b0.D) Z.a.a().v(b0.D.class)).e) {
            imageView.setColorFilter(0);
        }
        if (hVarUpdateResource.f27841l) {
            imageView.setAlpha(0.4f);
        } else {
            imageView.setAlpha(1.0f);
        }
        int i11 = hVarUpdateResource.f27835f;
        if (i11 > 0) {
            imageView.setContentDescription(context.getString(i11));
        } else {
            if (TextUtils.isEmpty(hVarUpdateResource.f27836g)) {
                return;
            }
            imageView.setContentDescription(hVarUpdateResource.f27836g);
        }
    }

    public final void b(int i10, boolean z4) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (z4) {
            linearLayout = this.d;
            linearLayout2 = this.f8931c;
        } else {
            linearLayout = this.f8931c;
            linearLayout2 = this.d;
        }
        if (linearLayout2 != null && linearLayout2.getVisibility() == 0) {
            linearLayout2.setVisibility(8);
        }
        if (linearLayout == null) {
            return;
        }
        if (linearLayout.getVisibility() != 0) {
            linearLayout.setVisibility(0);
        }
        boolean zK = com.android.camera.data.data.v.K();
        Af.m mVar = this.e;
        if (mVar != null) {
            int i11 = zK ? -1 : 1;
            FragmentBottomAction fragmentBottomAction = (FragmentBottomAction) mVar.b;
            fragmentBottomAction.animateViews(i11, (List<Completable>) null, fragmentBottomAction.f13798h);
        }
        if (i10 == 2) {
            linearLayout.setVisibility(8);
            return;
        }
        if (i10 == 0 && !zK) {
            for (int i12 = 0; i12 < this.f8930a; i12++) {
                linearLayout.getChildAt(i12).setVisibility(0);
            }
            return;
        }
        for (int i13 = 0; i13 < this.f8930a; i13++) {
            ImageView imageView = (ImageView) linearLayout.getChildAt(i13);
            int i14 = 4;
            if (((r2.g) this.b.get(i13)).f27820c != 517) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
            }
            if (((r2.g) this.b.get(i13)).f27820c == 528 || ((r2.g) this.b.get(i13)).f27820c == 531) {
                if (!zK && com.android.camera.data.data.h.P0(164, Z3.a.h())) {
                    i14 = 0;
                }
                imageView.setVisibility(i14);
            }
        }
    }

    public final void c(int i10) {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            ImageView imageView = (ImageView) linearLayout.getChildAt(i10);
            a((r2.g) this.b.get(((Integer) imageView.getTag()).intValue()), imageView);
        }
        ImageView imageView2 = (ImageView) this.f8931c.getChildAt(i10);
        a((r2.g) this.b.get(((Integer) imageView2.getTag()).intValue()), imageView2);
    }
}
