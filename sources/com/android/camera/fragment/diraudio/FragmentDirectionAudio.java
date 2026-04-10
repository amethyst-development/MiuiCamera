package com.android.camera.fragment.diraudio;

import A.C0628t2;
import A.N3;
import Ib.g;
import Ib.i;
import V3.B;
import Z.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1292d;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface;
import e0.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentDirectionAudio extends FragmentAudioGain {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f14050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f14051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DirectionAudioItemAdapter f14052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BaseImageTextAdapter.ImageTextItemPadding f14053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C1292d f14054l;

    public static void ah(FragmentDirectionAudio fragmentDirectionAudio, int i10, boolean z4) {
        C1292d c1292d;
        fragmentDirectionAudio.getClass();
        StringBuilder sb2 = new StringBuilder("onItemSelected: index = ");
        sb2.append(i10);
        sb2.append(", DataRepository.dataItemGlobal().getCurrentMode() = ");
        q qVarF = a.f();
        sb2.append(qVarF.B(qVarF.f21573r));
        LogU.i("FragmentDirectionAudio", sb2.toString());
        B bA = B.a();
        if (bA == null) {
            Log.e("FragmentDirectionAudio", "onItemSelected: configChanges = null", new Object[0]);
            return;
        }
        if (z4) {
            return;
        }
        if (i10 == 0 || !v.A()) {
            fragmentDirectionAudio.f14054l.h();
            fragmentDirectionAudio.f14054l.l(i10);
            bA.pf();
            if (i10 == 0) {
                fragmentDirectionAudio.d.setVisibility(0);
                fragmentDirectionAudio.getActivity().getApplicationContext();
                N3.c(fragmentDirectionAudio.mCurrentMode, false);
            } else {
                fragmentDirectionAudio.f14048g.removeMessages(1);
                fragmentDirectionAudio.d.setVisibility(4);
                fragmentDirectionAudio.getActivity().getApplicationContext();
                N3.c(fragmentDirectionAudio.mCurrentMode, true);
            }
            if (C0628t2.f402f.d && (c1292d = fragmentDirectionAudio.f14054l) != null && fragmentDirectionAudio.f14052j != null) {
                c1292d.getItems();
                throw null;
            }
            i iVar = new i();
            iVar.f3746a = "key_common";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            String str = C1426a.f11683a;
            iVar.c(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "pickup_type_entry" : "audio_zoom" : "forward_backward_pickup" : "backward_pickup" : "forward_pickup" : "surround_pickup", "attr_ai_audio_pickup_type");
            iVar.b(new A4.a(1));
            iVar.d();
        }
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain
    public final void Yf(int i10) {
        if (i10 == 64 || (i10 & 256) == 256) {
            return;
        }
        onBackEvent(4);
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        return 3810;
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 200;
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14045a = view;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.direction_audio_type_list);
        this.f14051i = recyclerView;
        recyclerView.setContentDescription(getString(R.string.gdo));
        if (this.f14054l == null) {
            C1292d c1292d = (C1292d) a.a().v(C1292d.class);
            this.f14054l = c1292d;
            if (c1292d != null) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.c0();
                Collections.emptyList();
            }
        }
        this.f14054l.h();
        MiThemeOperationPopUpNewStyleInterface operationPopUpNewStyle = MiThemeCompat.getImpl().getOperationPopUpNewStyle();
        Context context = getContext();
        this.f14054l.getItems();
        this.f14052j = operationPopUpNewStyle.getDirectionAudioAdapter(context, 0, null, new G3.a(this, 4));
        this.f14051i.setVisibility(0);
        this.f14051i.setAdapter(this.f14052j);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(250L);
        defaultItemAnimator.setMoveDuration(250L);
        defaultItemAnimator.setAddDuration(250L);
        this.f14051i.setItemAnimator(defaultItemAnimator);
        this.f14050h = (FrameLayout) view.findViewById(R.id.audio_gain_slider_parent);
        this.d = (LinearLayout) view.findViewById(R.id.audio_gain_slider_view_parent);
        this.f14048g.removeMessages(1);
        this.d.setVisibility(0);
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final List<String> mapItemsToStringList() {
        if (this.f14054l == null) {
            C1292d c1292d = (C1292d) a.a().v(C1292d.class);
            this.f14054l = c1292d;
            if (c1292d != null) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.c0();
                Collections.emptyList();
            }
        }
        new ArrayList();
        this.f14054l.getItems();
        throw null;
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        this.d.setVisibility(0);
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.f14051i != null) {
            for (int i11 = 0; i11 < this.f14051i.getChildCount(); i11++) {
                list.add(this.f14051i.getChildAt(i11).findViewById(R.id.diraudio_parent));
            }
        }
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportLaptopMode", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14051i.getLayoutParams();
        layoutParams.gravity = 81;
        layoutParams.leftMargin = 0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14050h.getLayoutParams();
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.boj);
        layoutParams2.leftMargin = 0;
        super.updateLayout4LaptopMode(view, bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "direction_audio_type_list");
        linearLayoutManagerWrapper.setOrientation(C3290b.U() ? 1 : 0);
        linearLayoutManagerWrapper.setScrollEnabled(false);
        this.f14051i.setLayoutManager(linearLayoutManagerWrapper);
        this.f14051i.removeItemDecoration(this.f14053k);
        BaseImageTextAdapter.ImageTextItemPadding imageTextItemPadding = new BaseImageTextAdapter.ImageTextItemPadding(getContext());
        this.f14053k = imageTextItemPadding;
        this.f14051i.addItemDecoration(imageTextItemPadding);
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14051i.getLayoutParams();
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dhr);
        layoutParams.leftMargin = 0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14050h.getLayoutParams();
        layoutParams2.leftMargin = 0;
        layoutParams2.gravity = 81;
        super.updateView4Normal(view, bundle);
    }

    @Override // com.android.camera.fragment.diraudio.FragmentAudioGain, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14045a.getLayoutParams();
        layoutParams.bottomMargin = 0;
        layoutParams.gravity = 19;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14051i.getLayoutParams();
        layoutParams2.gravity = 19;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.boj);
        layoutParams2.leftMargin = (((C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.d5f)) - getResources().getDimensionPixelSize(R.dimen.d5e)) - getResources().getDimensionPixelSize(R.dimen.cuy)) - (dimensionPixelSize / 2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14050h.getLayoutParams();
        layoutParams3.bottomMargin = 0;
        layoutParams3.leftMargin = layoutParams2.leftMargin + dimensionPixelSize;
        this.d.setOrientation(1);
        this.d.setGravity(16);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams4.gravity = 19;
        layoutParams4.width = getResources().getDimensionPixelSize(R.dimen.bcd);
        layoutParams4.height = getResources().getDimensionPixelSize(R.dimen.bcc);
        layoutParams4.leftMargin = 0;
        this.b.c(AbstractC1571c.b.b);
        ((LinearLayout.LayoutParams) this.f14046c.getLayoutParams()).height = getContext().getResources().getDimensionPixelSize(R.dimen.bcc) - (getContext().getResources().getDimensionPixelSize(R.dimen.dih) * 2);
        MiThemeCompat.getImpl().getOperationSeekbar().setSlideViewPadding(this.f14046c, 0, getContext().getResources().getDimensionPixelSize(R.dimen.dih), 0, getContext().getResources().getDimensionPixelSize(R.dimen.dih));
        Eg();
    }
}
