package com.android.camera.fragment.videoprompter;

import A.E;
import A3.Z1;
import E2.k;
import E2.l;
import H4.d;
import Ib.g;
import S3.f;
import S3.i;
import S3.j;
import V3.Y;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.videoprompter.VideoPrompterAdjustLayout;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface;
import com.xiaomi.camera.basic.Global;
import f0.o0;
import g6.C2634a;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import p5.C3136b;
import p5.InterfaceC3137c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentVideoPrompterAdjust extends BaseFragment implements InterfaceC3137c, Y, i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f15031h = {10, 100};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f15032i = {10, 100};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VideoPrompterAdjustLayout f15033a;
    public TimerBurstSeekBar b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimerBurstSeekBar f15034c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15036g;

    public static int Ac(int[] iArr, int i10, int i11, float f10) {
        return Math.round((((f10 - i10) * (iArr[1] - r0)) / 1.0f) / (i11 - i10)) + iArr[0];
    }

    public static void wc(String str, String str2, String str3) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str3, "attr_in_recording");
        iVar.a(new d(str, str2, "click", null));
        iVar.d();
    }

    @Override // p5.InterfaceC3137c
    @SuppressLint({"NonConstantResourceId"})
    public final void G6(TimerBurstSeekBar timerBurstSeekBar, float f10, int i10, int i11) {
        int id2 = timerBurstSeekBar.getId();
        if (id2 == R.id.adjust_text_size_bar) {
            int[] iArr = f15031h;
            int i12 = this.d;
            float f11 = i12;
            int i13 = this.e - i12;
            int i14 = iArr[0];
            float f12 = ((((i10 - i14) * i13) / 1.0f) / (iArr[1] - i14)) + f11;
            j.impl().ifPresent(new Z1(f12, 1));
            ((o0) Z.a.i().v(o0.class)).b = f12;
            ((o0) Z.a.i().v(o0.class)).d = i10;
            return;
        }
        if (id2 != R.id.adjust_text_speed_bar) {
            return;
        }
        int[] iArr2 = f15032i;
        int i15 = this.f15035f;
        float f13 = i15;
        int i16 = this.f15036g - i15;
        int i17 = iArr2[0];
        int i18 = (int) (((((i10 - i17) * i16) / 1.0f) / (iArr2[1] - i17)) + f13);
        j.impl().ifPresent(new E2.j(i18, 0));
        ((o0) Z.a.i().v(o0.class)).f21907c = i18;
        ((o0) Z.a.i().v(o0.class)).e = i10;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 238;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edx;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVideoPrompterAdjust";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f15033a = (VideoPrompterAdjustLayout) view;
        this.d = getResources().getDimensionPixelSize(R.dimen.dra);
        this.e = getResources().getDimensionPixelSize(R.dimen.dr_);
        TimerBurstSeekBar timerBurstSeekBar = (TimerBurstSeekBar) this.f15033a.findViewById(R.id.adjust_text_size_bar);
        this.b = timerBurstSeekBar;
        timerBurstSeekBar.g(o.x(), true);
        TimerBurstSeekBar timerBurstSeekBar2 = this.b;
        Context context = Global.getContext();
        int i10 = Sb.b.white_alpha_12;
        context.getColor(i10);
        int[] iArr = f15031h;
        int iAc = Ac(iArr, this.d, this.e, ((o0) Z.a.i().v(o0.class)).b);
        int iAc2 = Ac(iArr, this.d, this.e, getResources().getDimensionPixelSize(R.dimen.dr7));
        Y.a aVar = Y.a.f10219f;
        timerBurstSeekBar2.setSeekBarConfig(new C3136b(iArr, iAc, iAc2, 0.0f, 1, null, false, aVar.h() ? R.style.h4g : R.style.h4f, C2634a.b(), o.x(), false, true, new k(), this));
        this.f15035f = getResources().getInteger(R.integer.e5d);
        this.f15036g = getResources().getInteger(R.integer.e5c);
        TimerBurstSeekBar timerBurstSeekBar3 = (TimerBurstSeekBar) this.f15033a.findViewById(R.id.adjust_text_speed_bar);
        this.f15034c = timerBurstSeekBar3;
        timerBurstSeekBar3.g(o.x(), true);
        TimerBurstSeekBar timerBurstSeekBar4 = this.f15034c;
        Global.getContext().getColor(i10);
        int[] iArr2 = f15032i;
        timerBurstSeekBar4.setSeekBarConfig(new C3136b(iArr2, Ac(iArr2, this.f15035f, this.f15036g, ((o0) Z.a.i().v(o0.class)).f21907c), Ac(iArr2, this.f15035f, this.f15036g, 16), 0.0f, 1, null, false, aVar.h() ? R.style.h4g : R.style.h4f, C2634a.b(), o.x(), false, true, new l(), this));
        this.f15033a.d();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        VideoPrompterAdjustLayout videoPrompterAdjustLayout = this.f15033a;
        if (videoPrompterAdjustLayout != null) {
            videoPrompterAdjustLayout.d();
            Y.a aVar = Y.a.f10219f;
            boolean zH = aVar.h();
            MiThemeOperationPopUpNewStyleInterface operationPopUpNewStyle = MiThemeCompat.getImpl().getOperationPopUpNewStyle();
            GradientDrawable gradientDrawable = videoPrompterAdjustLayout.f15051a;
            operationPopUpNewStyle.setPrompterPaintDrawable(gradientDrawable, zH);
            videoPrompterAdjustLayout.setBackground(gradientDrawable);
            TimerBurstSeekBar timerBurstSeekBar = this.b;
            boolean zH2 = aVar.h();
            int i12 = R.style.h4f;
            timerBurstSeekBar.f17029v0 = zH2 ? R.style.h4g : R.style.h4f;
            timerBurstSeekBar.e();
            timerBurstSeekBar.invalidate();
            TimerBurstSeekBar timerBurstSeekBar2 = this.f15034c;
            if (aVar.h()) {
                i12 = R.style.h4g;
            }
            timerBurstSeekBar2.f17029v0 = i12;
            timerBurstSeekBar2.e();
            timerBurstSeekBar2.invalidate();
        }
    }

    @Override // S3.i
    public final boolean oh() {
        VideoPrompterAdjustLayout videoPrompterAdjustLayout = this.f15033a;
        return videoPrompterAdjustLayout != null && videoPrompterAdjustLayout.f15056i;
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if ((i10 != 1 && i10 != 2) || this.f15033a.f15054g != VideoPrompterAdjustLayout.c.f15061c) {
            return false;
        }
        j.impl().ifPresent(new E(17));
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        Log.d(this.TAG, "provideEnterAnimation: ", new Object[0]);
        this.f15033a.c(getDegree());
        return super.provideEnterAnimation(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        VideoPrompterAdjustLayout videoPrompterAdjustLayout = this.f15033a;
        if (videoPrompterAdjustLayout.f15055h == i10) {
            return;
        }
        videoPrompterAdjustLayout.f15055h = i10;
        View childAt = videoPrompterAdjustLayout.getChildAt(0);
        childAt.setRotation(i10);
        Folme.useAt(videoPrompterAdjustLayout).state().to(new AnimState("height").add(ViewProperty.HEIGHT, videoPrompterAdjustLayout.b() ? videoPrompterAdjustLayout.f15052c : videoPrompterAdjustLayout.b), new AnimConfig().setEase(-2, 0.9f, 0.3f));
        Folme.useAt(childAt).state().to(new AnimState().add(ViewProperty.TRANSLATION_Y, videoPrompterAdjustLayout.b() ? videoPrompterAdjustLayout.d : 0.0d), new AnimConfig().setEase(-2, 0.9f, 0.3f));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        Log.d(this.TAG, "register: ", new Object[0]);
        super.register(fVar);
        ((S3.g) fVar).a(i.class, this);
        registerBackStack(this);
    }

    @Override // S3.i
    public final void t9() {
        onBackEvent(2);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        Log.d(this.TAG, "unRegister: ", new Object[0]);
        super.unRegister(fVar);
        ((S3.g) fVar).b(i.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        this.f15033a.a(0);
        this.b.f16996e0 = true;
        this.f15034c.f16996e0 = true;
    }

    @Override // S3.i
    public final void v7(E2.b bVar) {
        VideoPrompterAdjustLayout videoPrompterAdjustLayout = this.f15033a;
        if (videoPrompterAdjustLayout != null) {
            videoPrompterAdjustLayout.f15057j = bVar;
            videoPrompterAdjustLayout.c(getDegree());
        }
    }
}
