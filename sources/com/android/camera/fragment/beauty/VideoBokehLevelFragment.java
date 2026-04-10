package com.android.camera.fragment.beauty;

import A3.X;
import V3.R0;
import V3.e1;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.MiThemeCompat;
import f0.C2292E;
import f0.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import org.apache.poi.hssf.record.UnknownRecord;
import r5.C3226a;
import s0.C3290b;
import s5.C3316a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class VideoBokehLevelFragment extends BaseSlideViewPagerFragment implements View.OnClickListener {

    public class a implements C3316a.b {
        @Override // s5.C3316a.b
        public final void a(View view) {
            M.i.f(view, null);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return UnknownRecord.PHONETICPR_00EF;
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment
    public final C3316a[] getButtons() {
        ArrayList arrayList = new ArrayList();
        C3316a.C0399a c0399a = new C3316a.C0399a(3);
        c0399a.e = true;
        c0399a.f28250f = !com.android.camera.data.data.h.e1();
        c0399a.f28256l = com.android.camera.features.mode.capture.A.a();
        c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        c0399a.f28253i = 1;
        c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(3);
        c0399a.f28249c = R.string.f3o;
        c0399a.f28257m = Y.a.f10219f.h();
        c0399a.f28252h = getDegree();
        c0399a.f28258n = new a();
        c0399a.f28248a = this;
        arrayList.add(new C3316a(c0399a));
        return (C3316a[]) arrayList.toArray(new C3316a[0]);
    }

    @Override // com.android.camera.fragment.beauty.s
    public final String getCurrentType() {
        return getString(R.string.fmr);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4018;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "VideoBokehLevelFragment";
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        String strI0 = com.android.camera.data.data.v.i0();
        C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
        com.android.camera.ui.J fnumberSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getFnumberSeekbarAdapter(requireContext(), this.mCurrentMode, c2292e, strI0, this);
        this.mSlidingAdapter = fnumberSeekbarAdapter;
        s5.d dVar = new s5.d();
        dVar.f28267a = null;
        dVar.b = R.string.glu;
        dVar.f28268c = null;
        dVar.d = -1;
        dVar.f28269f = null;
        dVar.e = 0;
        fnumberSeekbarAdapter.initDataList(dVar, Arrays.asList(c2292e.b), ((C2292E) Z.a.i().v(C2292E.class)).f21756c);
        boolean zE1 = com.android.camera.data.data.h.e1();
        this.mCombineSlideView.b(this.mSlidingAdapter, (int) r3.mapValueToPosition(strI0), getButtons());
        this.mCombineSlideView.setLayoutType(C3290b.U() ? AbstractC1571c.b.b : AbstractC1571c.b.f16843a);
        if (!zE1) {
            this.mCombineSlideView.k(-2.0f, false);
        }
        this.mCombineSlideView.l(Y.a.f10219f.h());
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final boolean isOnlySlideBar() {
        return true;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        int i11;
        if (isHidden()) {
            return false;
        }
        if (3 == i10 && (i11 = this.mCurrentMode) != 162 && i11 != 161 && i11 != 183 && i11 != 190 && i11 != 176 && i11 != 180 && i11 != 164 && i11 != 169) {
            return false;
        }
        unloadFragment();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Optional<R0> optionalImpl = R0.impl();
        if (!optionalImpl.isPresent() || optionalImpl.get().isDoingAction()) {
            return;
        }
        boolean zE1 = com.android.camera.data.data.h.e1();
        boolean z4 = !zE1;
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.J4()) {
            ((d0) Z.a.i().v(d0.class)).N(162, z4);
        }
        V1.A.i("click ShowVideoBohekButton ", this.TAG, z4);
        if (zE1) {
            V3.B.impl().ifPresent(new P(-1.0f, 0));
            this.mCombineSlideView.h(3, true);
            this.mCombineSlideView.k(-2.0f, true);
            V3.B.impl().ifPresent(new X(false, 3));
        } else {
            V3.B.impl().ifPresent(new P(Float.valueOf(com.android.camera.data.data.v.i0()).floatValue(), 0));
            this.mCombineSlideView.h(3, false);
            this.mCombineSlideView.k(-3.0f, true);
            showSlideTip();
            V3.B.impl().ifPresent(new X(true, 3));
        }
        e1.impl().ifPresent(new Qc.c(16));
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        com.android.camera.data.data.v.y0(str);
        LogU.i(this.TAG, "onManuallyDataChanged: zoomValue=" + str + ", action=" + i10);
        if (com.android.camera.data.data.h.e1()) {
            V3.B.impl().ifPresent(new P(Float.valueOf(str).floatValue(), 0));
            showSlideTip();
            return;
        }
        this.mCombineSlideView.h(3, false);
        V3.B.impl().ifPresent(new P(Float.valueOf(str).floatValue(), 0));
        V3.B.impl().ifPresent(new X(true, 3));
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.J4()) {
            ((d0) Z.a.i().v(d0.class)).N(162, true);
        }
        e1.impl().ifPresent(new V1.v(14));
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C3290b.l();
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dhr);
            layoutParams.leftMargin = 0;
        }
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C3290b.l();
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dhr);
            layoutParams.leftMargin = 0;
        }
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C3290b.l();
        }
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mCombineSlideView.getLayoutParams();
        marginLayoutParams.height = getResources().getDimensionPixelSize(R.dimen.d69);
        marginLayoutParams.width = getResources().getDimensionPixelSize(R.dimen.d6d);
        Context context = view.getContext();
        kotlin.jvm.internal.l.f(context, "context");
        marginLayoutParams.leftMargin = Math.max(0, C3226a.d(C3226a.f(context, true)) - getResources().getDimensionPixelSize(R.dimen.d6c));
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.b);
    }
}
