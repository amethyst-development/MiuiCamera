package com.android.camera.fragment.softlight;

import A.C0627t1;
import A.G;
import A.InterfaceC0634u3;
import A3.C0676e;
import M.i;
import O.b;
import S3.g;
import V3.B;
import V3.G0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import X3.f;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.log.LogU;
import com.android.camera.ui.NoScrollViewPager;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import com.android.camera2.compat.theme.custom.mm.filter.IFilterNameChanger;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import f0.C2288A;
import f0.f0;
import f0.u0;
import gd.h;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import l5.C2883c;
import q2.InterfaceC3174b;
import r5.c;
import s0.C3290b;
import x3.C3617c;
import z2.e;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSoftlight extends BasePanelFragment implements f, ViewPager.OnPageChangeListener, IFilterNameChanger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f14637a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseFragmentPagerAdapter f14638c;
    public NoScrollViewPager e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f0 f14639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TopAlertSlideSwitchButton f14640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f14641h;
    public final Handler b = new Handler(Looper.getMainLooper());
    public int d = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f14642i = new h(this, 9);

    public class a implements InterfaceC3174b {
        public a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
        @Override // q2.InterfaceC3174b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(int i10, String str) {
            byte b;
            FragmentSoftlight fragmentSoftlight = FragmentSoftlight.this;
            LogU.i(((BaseFragmentV2) fragmentSoftlight).TAG, "toSlideSwitch: parentKey: " + i10 + ", child: " + str);
            List<d> items = fragmentSoftlight.f14639f.getItems();
            O.a aVar = new O.a(fragmentSoftlight.e);
            aVar.f5913i = 0.1f;
            aVar.f5917f = new e(this, 0);
            Completable.create(aVar).subscribe();
            for (int i11 = 0; i11 < items.size(); i11++) {
                if (items.get(i11).f12804p.equals(str)) {
                    fragmentSoftlight.e.setCurrentItem(i11, false);
                    fragmentSoftlight.f14639f.setComponentValue(160, str);
                    switch (str.hashCode()) {
                        case 49:
                            b = str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) 1 : (byte) -1;
                            break;
                        case 50:
                            if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                                b = 2;
                                break;
                            }
                            break;
                        case 51:
                            if (str.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                                b = 3;
                                break;
                            }
                            break;
                    }
                    G4.a.f(b != 2 ? b != 3 ? "click_bright" : "click_loop" : "click_temp", null, null, "none");
                    B.impl().ifPresent(new C1615j(20));
                    return;
                }
            }
        }

        @Override // q2.InterfaceC3174b
        public final boolean s() {
            return true;
        }
    }

    @Override // X3.f
    public final void Dh(boolean z4) {
        Fragment item = this.f14638c.getItem(this.e.getCurrentItem());
        if (item instanceof FragmentSoftlightBrightness) {
            FragmentSoftlightBrightness fragmentSoftlightBrightness = (FragmentSoftlightBrightness) item;
            fragmentSoftlightBrightness.b.i(2, z4);
            fragmentSoftlightBrightness.Cf();
        }
    }

    public final void Eg() {
        this.f14640g = (TopAlertSlideSwitchButton) this.f14637a.findViewById(R.id.softlight_mode);
        this.f14641h = (TextView) this.f14637a.findViewById(R.id.softlight_tip);
        this.f14640g.setIndicatorColor(o.x());
        this.f14640g.setBackgroundColor(Y.d.f10231c.a(R.color.vector_picker_cv, true));
        this.f14640g.setNormalColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_normal_color, true));
        this.f14640g.setSelectColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_select_color, true));
        this.f14640g.getBackgroundPaint().setAlpha(51);
        Paint backgroundPaint = this.f14640g.getBackgroundPaint();
        backgroundPaint.setStyle(Paint.Style.STROKE);
        backgroundPaint.setStrokeWidth(5.0f);
        this.f14640g.setSlideSwitchListener(new a());
        int dimension = (int) (getResources().getDimension(R.dimen.dj7) / this.f14639f.getItems().size());
        this.f14640g.setChildWidth(dimension);
        this.f14640g.setMaxTextWidth(dimension);
        this.f14640g.k(this.f14639f, 522, true);
    }

    public final void Yf() {
        if (isAdded()) {
            c.b(this.f14637a);
            View view = this.f14637a;
            if (view == null) {
                return;
            }
            this.d = 1;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) getActivity().findViewById(((Integer) InterfaceC1065d0.impl().map(new C0627t1(29)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue());
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dd_);
            if ((j.T() || j.P()) && !C3290b.b()) {
                viewGroup.setClipChildren(false);
            } else {
                marginLayoutParams.bottomMargin = C3290b.i();
                if (((u0) Z.a.i().v(u0.class)).b() == 0 || C3290b.b()) {
                    viewGroup.setClipChildren(true);
                } else {
                    viewGroup.setClipChildren(false);
                }
            }
            marginLayoutParams2.height = dimensionPixelSize;
            if ((j.T() || j.P()) && !C3290b.b()) {
                marginLayoutParams.bottomMargin -= getResources().getDimensionPixelSize(R.dimen.bcq);
            }
            ArrayList arrayList = new ArrayList();
            List<d> items = this.f14639f.getItems();
            String componentValue = this.f14639f.getComponentValue(160);
            int i10 = 0;
            for (int i11 = 0; i11 < items.size(); i11++) {
                String str = items.get(i11).f12804p;
                str.getClass();
                switch (str) {
                    case "1":
                        arrayList.add(new FragmentSoftlightBrightness());
                        break;
                    case "2":
                        arrayList.add(new FragmentColorTemp());
                        break;
                    case "3":
                        arrayList.add(new FragmentLightingMode());
                        break;
                }
                if (componentValue.equals(str)) {
                    i10 = i11;
                }
            }
            this.f14638c = new BaseFragmentPagerAdapter(getChildFragmentManager(), arrayList);
            this.e.clearOnPageChangeListeners();
            this.e.addOnPageChangeListener(this);
            this.e.setAdapter(this.f14638c);
            this.e.setOffscreenPageLimit(2);
            this.e.setFocusable(false);
            this.e.setOnTouchListener(new G1.d());
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof InterfaceC0634u3)) {
                ((InterfaceC0634u3) arrayList.get(0)).Q5(true);
            }
            this.f14640g.l(i10, false);
            this.e.setCurrentItem(i10);
        }
    }

    @Override // X3.a
    public final boolean dismiss(int i10, int i11) {
        if (this.f14637a == null || this.d == -1) {
            return false;
        }
        this.d = -1;
        InterfaceC1065d0.impl().ifPresent(new C2288A(12));
        b.d(this.f14637a);
        InterfaceC1086o.impl().ifPresent(new Vc.a(10));
        a4.d.impl().ifPresent(new G(27));
        S3.j.impl().ifPresent(new C3617c(1));
        G0.impl().ifPresent(new C0676e(false, 6));
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return -5;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edb;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSoftlight";
    }

    @Override // V3.InterfaceC1102w0
    public final void h8(String str) {
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14637a = view;
        this.e = (NoScrollViewPager) view.findViewById(R.id.softlight_viewPager);
        this.f14639f = (f0) Z.a.i().v(f0.class);
        Eg();
        Yf();
        G0.impl().ifPresent(new C0676e(true, 6));
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        return this.d == 1;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        return dismiss(2, 6);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        dismiss(2, 6);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.IFilterNameChanger
    public final void onMasterFilterNameChanged(String str) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i10, float f10, int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        int i11 = 0;
        while (i11 < this.f14638c.getCount()) {
            if (this.f14638c.getItem(i11) instanceof InterfaceC0634u3) {
                ((InterfaceC0634u3) this.f14638c.getItem(i11)).Q5(i11 == i10);
            }
            i11++;
        }
        Fragment item = this.f14638c.getItem(i10);
        if (item.getView() != null && this.f14637a.getVisibility() == 0 && this.f14637a.getAlpha() == 1.0f) {
            i.a(item.getView());
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.b.removeCallbacks(this.f14642i);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (this.d == -1) {
            return;
        }
        onBackEvent(4);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.f14638c == null || this.e == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f14638c.getCount(); i11++) {
            Fragment item = this.f14638c.getItem(i11);
            if (item instanceof BaseViewPagerFragment) {
                ((BaseViewPagerFragment) item).provideRotateItem(list, i10);
            }
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(f.class, this);
    }

    @Override // X3.a
    public final void show() {
        if (this.d != 1) {
            i.d(this.f14637a);
            Eg();
            Yf();
            G0.impl().ifPresent(new C0676e(true, 6));
            View view = this.f14637a;
            if (view != null) {
                i.c(view, 3, 60, 150);
            }
            S3.j.impl().ifPresent(new C2883c(7));
        }
    }

    @Override // X3.f
    public final void tf(String str) {
        Handler handler = this.b;
        h hVar = this.f14642i;
        handler.removeCallbacks(hVar);
        this.f14641h.setVisibility(0);
        this.f14641h.setText(str);
        handler.postDelayed(hVar, 1000L);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(f.class, this);
    }
}
