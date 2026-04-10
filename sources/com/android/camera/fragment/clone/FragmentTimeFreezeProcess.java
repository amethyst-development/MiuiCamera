package com.android.camera.fragment.clone;

import A.C0589l2;
import A.C0622s1;
import A.C0628t2;
import A.RunnableC0556f;
import A.RunnableC0621s0;
import A.RunnableC0650y;
import Ib.g;
import Ib.i;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.InterfaceC1105y;
import V3.e1;
import W1.k;
import Xb.C1111a;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.clone.DoubleSlideSeekBar;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.clone.FragmentTimeFreezeProcess;
import com.android.camera.fragment.clone.FragmentTimeFreezeProcess.a;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.fenshen.FenShenCam;
import e0.q;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import l5.C2882b;
import r5.c;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTimeFreezeProcess extends FragmentCloneProcess {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f13907p0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f13909r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f13910s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public TextureVideoView f13911t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public FrameLayout f13912u0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public DoubleSlideSeekBar f13914w0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f13908q0 = false;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final ImageView[] f13913v0 = new ImageView[6];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentTimeFreezeProcess fragmentTimeFreezeProcess = FragmentTimeFreezeProcess.this;
            fragmentTimeFreezeProcess.f13898r = false;
            fragmentTimeFreezeProcess.Na();
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void Bi() {
        FragmentCloneProcess.yi(false);
        if (this.f13912u0.getVisibility() == 0) {
            this.f13912u0.setVisibility(8);
        }
        this.f13866W.setText(R.string.gpj);
        xi();
        if (this.f13898r) {
            return;
        }
        this.f13904y.setVisibility(8);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void Cf(FenShenCam.Mode mode) {
        Log.d("FragmentTimeFreezeProcess", "initShutterButton " + mode, new Object[0]);
        this.mCurrentMode = 213;
        this.f13875e0 = mode;
        if (mode == FenShenCam.Mode.TIMEFREEZE) {
            this.f13878g.setVisibility(0);
            ui(this.mCurrentMode);
            c.p(this.f13878g.getCameraSnapAnimateDrawable(), false, false);
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final boolean Eg() {
        return this.f13875e0 == FenShenCam.Mode.TIMEFREEZE;
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void Ei() {
        this.f13907p0 = false;
        p4(true);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void Fh(InterfaceC1088p interfaceC1088p) {
        interfaceC1088p.onShutterButtonClick(10);
    }

    @JacocoForceIgnore
    public final void Gi() {
        InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
        if (interfaceC1105yA == null) {
            Log.w("FragmentTimeFreezeProcess", "onTimeFreezeClicked: no clone action", new Object[0]);
            return;
        }
        Log.d("FragmentTimeFreezeProcess", "onTimeFreezeClicked", new Object[0]);
        this.f13907p0 = !this.f13907p0;
        interfaceC1105yA.onTimeFreezeClicked();
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void H7(String str, boolean z4) {
        if (this.f13908q0) {
            return;
        }
        super.H7(str, z4);
        if (this.f13912u0.getVisibility() == 0) {
            this.f13912u0.setVisibility(8);
        }
        if (this.f13909r0 || this.f13911t0.c()) {
            this.f13909r0 = false;
            this.f13911t0.j();
            this.f13911t0.setVisibility(4);
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void H8(float f10) {
        this.f13914w0.setPlayPos(f10);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void I(final int i10, final boolean z4) {
        this.f13904y.post(new Runnable() { // from class: W1.i
            @Override // java.lang.Runnable
            public final void run() {
                FragmentTimeFreezeProcess fragmentTimeFreezeProcess = this.f9768a;
                boolean z7 = fragmentTimeFreezeProcess.f13902w;
                int i11 = i10;
                if ((z7 && i11 == R.string.fak) || !fragmentTimeFreezeProcess.isAdded() || fragmentTimeFreezeProcess.f13898r) {
                    Log.w("FragmentTimeFreezeProcess", "ignore updateCaptureMessage", new Object[0]);
                    return;
                }
                if (i11 == R.string.fao) {
                    fragmentTimeFreezeProcess.f13898r = true;
                    fragmentTimeFreezeProcess.f13904y.postDelayed(fragmentTimeFreezeProcess.new a(), 2000L);
                }
                boolean zYf = fragmentTimeFreezeProcess.Yf(false);
                boolean z10 = z4;
                if (!zYf) {
                    fragmentTimeFreezeProcess.f13904y.setTag(Boolean.valueOf(z10));
                    fragmentTimeFreezeProcess.f13904y.setText(i11);
                    return;
                }
                fragmentTimeFreezeProcess.f13904y.setTag(Boolean.valueOf(z10));
                fragmentTimeFreezeProcess.Di();
                fragmentTimeFreezeProcess.Af();
                fragmentTimeFreezeProcess.f13904y.setText(i11);
                fragmentTimeFreezeProcess.zi();
            }
        });
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void Na() {
        this.f13904y.post(new RunnableC0556f(this, 11));
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void Q8() {
        this.f13896p.post(new RunnableC0650y(this, 12));
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    @JacocoForceIgnore
    public final void Td() {
        if (this.mCurrentMode != 213) {
            y();
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void V6() {
        int iHeight;
        Context context = getContext();
        if (context != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13903x.getLayoutParams();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.dvs);
            layoutParams.width = C3294f.f28101g;
            this.f13903x.setGravity(1);
            layoutParams.gravity = 1;
            Rect rectF = v.f();
            if (C3294f.z()) {
                iHeight = rectF.height() / 2;
            } else {
                iHeight = (rectF.height() / 2) + rectF.top;
            }
            layoutParams.topMargin = iHeight - (dimensionPixelOffset / 2);
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final int We() {
        return 15000;
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void Zh() {
        if (this.f13908q0) {
            return;
        }
        this.f13903x.setVisibility(8);
        this.f13890m.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ah(View view) {
        String str;
        boolean z4 = true;
        String str2 = null;
        switch (view.getId()) {
            case R.id.f_y /* 2131427711 */:
                LogU.i("FragmentTimeFreezeProcess", "onClick: clone_adjust");
                this.f13878g.b();
                this.f13878g.c();
                C2882b c2882b = this.f13878g.d;
                c2882b.f23658f.e = 8;
                c2882b.invalidateSelf();
                this.f13878g.setVisibility(4);
                this.f13866W.setVisibility(4);
                this.f13914w0.setVisibility(4);
                FragmentCloneProcess.yi(false);
                this.f13890m.setEnabled(false);
                this.f13880h.setEnabled(false);
                this.f13882i.setEnabled(false);
                InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
                if (interfaceC1105yA != null) {
                    interfaceC1105yA.onAdjustClicked();
                }
                str2 = "value_adjust_click";
                break;
            case R.id.clone_give_up_to_preview /* 2131427715 */:
                LogU.i("FragmentTimeFreezeProcess", "onClick: clone_give_up_to_preview, sIsEdit=" + FenShenCam.sIsEdit);
                if (this.f13912u0.getVisibility() == 0) {
                    p4(false);
                    InterfaceC1105y interfaceC1105yA2 = InterfaceC1105y.a();
                    if (interfaceC1105yA2 != null) {
                        interfaceC1105yA2.onGiveUpEditClicked();
                    }
                    str = "value_cancel_edit_click";
                } else {
                    vc(true);
                    str = "value_clone_click_giveup";
                }
                str2 = str;
                break;
            case R.id.clone_reset_edit /* 2131427734 */:
                LogU.i("FragmentTimeFreezeProcess", "onClick: clone_reset_edit");
                InterfaceC1105y interfaceC1105yA3 = InterfaceC1105y.a();
                if (interfaceC1105yA3 != null) {
                    interfaceC1105yA3.onResetEditClicked();
                }
                str2 = "value_reset_edit_click";
                break;
            case R.id.clone_resume_play /* 2131427735 */:
                if (this.f13911t0.getVisibility() == 0) {
                    if (this.f13910s0) {
                        if (!this.f13909r0) {
                            this.f13909r0 = true;
                            this.f13911t0.setClearSurface(false);
                            this.f13911t0.f16651m.obtainMessage(1, "fromResume").sendToTarget();
                            mf();
                        }
                    } else if (this.f13909r0) {
                        this.f13909r0 = false;
                        this.f13911t0.e();
                        L7();
                    }
                    this.f13910s0 = !this.f13910s0;
                } else {
                    z4 = false;
                }
                break;
            case R.id.clone_save_button /* 2131427738 */:
                LogU.i("FragmentTimeFreezeProcess", "onClick: clone_save_edit: " + FenShenCam.sIsEdit);
                if (this.f13912u0.getVisibility() == 0) {
                    InterfaceC1105y interfaceC1105yA4 = InterfaceC1105y.a();
                    if (interfaceC1105yA4 != null) {
                        interfaceC1105yA4.onSaveEditClicked();
                    }
                    p4(true);
                    str2 = "value_save_edit_click";
                } else {
                    yh(false);
                }
                break;
            case R.id.clone_texture_video /* 2131427743 */:
                break;
            case R.id.live_share_item /* 2131428511 */:
                sf();
                this.f13877f0 = false;
                this.f13908q0 = true;
                this.f13887k0 = k.e;
                ResolveInfo resolveInfo = (ResolveInfo) view.getTag();
                FragmentCloneProcess.yi(false);
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                C1111a.e(activityInfo.packageName, activityInfo.name, getContext(), this.f13901u, this.f13900t, Eg());
                break;
        }
        i iVar = new i();
        iVar.f3746a = "key_clone";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str2, "attr_operate_state");
        iVar.d();
        return z4;
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void b() {
        Log.d("FragmentTimeFreezeProcess", "processingResume", new Object[0]);
        this.f13903x.setVisibility(8);
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        bVarB.d(15000);
        this.f13878g.t(bVarB);
        if (C0628t2.f402f.d && Eg()) {
            this.f13878g.setContentDescription(getString(R.string.eu_));
        }
        Camera camera = (Camera) getContext();
        if (camera != null) {
            boolean z4 = Z.a.g().f20607j;
            Rect rectF = v.f();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13911t0.getLayoutParams();
            int i10 = camera.f11995o;
            if (i10 % 180 == 0) {
                marginLayoutParams.width = rectF.width();
                marginLayoutParams.height = rectF.height();
                marginLayoutParams.topMargin = rectF.top;
                marginLayoutParams.leftMargin = rectF.left;
                this.f13911t0.setLayoutParams(marginLayoutParams);
                this.f13911t0.setRotation(i10);
                return;
            }
            if (C3294f.f28108n) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    marginLayoutParams.width = rectF.width();
                    marginLayoutParams.height = (rectF.width() / 16) * 9;
                    this.f13911t0.setLayoutParams(marginLayoutParams);
                    return;
                }
            }
            marginLayoutParams.width = rectF.height();
            if (z4) {
                marginLayoutParams.height = C3294f.f28101g;
            } else {
                marginLayoutParams.height = rectF.width();
            }
            int i11 = rectF.top;
            int i12 = marginLayoutParams.width;
            int i13 = marginLayoutParams.height;
            marginLayoutParams.topMargin = androidx.appcompat.widget.a.b(i12, i13, 2, i11);
            marginLayoutParams.leftMargin = (i13 - i12) / 2;
            this.f13911t0.setLayoutParams(marginLayoutParams);
            this.f13911t0.setRotation((i10 + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void c() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f13878g.t(bVarB);
        if (C0628t2.f402f.d && isAdded()) {
            this.f13878g.announceForAccessibility(getString(R.string.eqg));
            this.f13878g.setContentDescription(getString(R.string.eu4));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(1, 241);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    @JacocoForceIgnore
    public final void d2() {
        Gi();
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void e6() {
        this.f13896p.post(new RunnableC0621s0(this, 12));
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777209;
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void ie(boolean z4) {
        e1 e1VarA = e1.a();
        if (e1VarA != null) {
            e1VarA.enableTopBarItem(z4, 164);
            e1VarA.enableTopBarItem(z4, 251);
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        this.f13911t0 = (TextureVideoView) view.findViewById(R.id.clone_texture_video);
        this.f13912u0 = (FrameLayout) view.findViewById(R.id.thumbnails);
        ImageView imageView = (ImageView) view.findViewById(R.id.thumbnail_0);
        ImageView[] imageViewArr = this.f13913v0;
        imageViewArr[0] = imageView;
        imageViewArr[1] = (ImageView) view.findViewById(R.id.thumbnail_1);
        imageViewArr[2] = (ImageView) view.findViewById(R.id.thumbnail_2);
        imageViewArr[3] = (ImageView) view.findViewById(R.id.thumbnail_3);
        imageViewArr[4] = (ImageView) view.findViewById(R.id.thumbnail_4);
        imageViewArr[5] = (ImageView) view.findViewById(R.id.thumbnail_5);
        this.f13914w0 = (DoubleSlideSeekBar) view.findViewById(R.id.double_slide);
        this.f13911t0.setVisibility(4);
        this.f13911t0.setOnClickListener(this);
        this.f13911t0.setLoop(true);
        super.initView(view);
        this.f13903x.setText(R.string.fkv);
        this.f13903x.setTypeface(Typeface.create("mipro-medium", 0));
        Context context = getContext();
        TextView textView = this.f13904y;
        if (context != null) {
            textView.setTextSize(0, context.getResources().getDimension(R.dimen.b8m));
            textView.setLetterSpacing(0.03f);
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void kb(float f10, float f11) {
        this.f13914w0.b(f10, f11);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void m3(DoubleSlideSeekBar.a aVar) {
        this.f13914w0.setOnRangeListener(aVar);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (this.f13875e0 == FenShenCam.Mode.TIMEFREEZE && Z.a.f().g("first_show_time_freeze", true)) {
            InterfaceC1065d0.impl().ifPresent(new C0622s1(25));
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("first_show_time_freeze", false);
            qVarF.b();
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.f13907p0) {
            Gi();
        }
        if (this.f13909r0 || this.f13911t0.c()) {
            this.f13909r0 = false;
            this.f13911t0.j();
            this.f13911t0.setVisibility(4);
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void onThumbnailResult(byte[] bArr, final int i10, int i11, int i12) {
        StringBuilder sbB = C0589l2.b(i10, i11, "onThumbnailResult: index ", ", width ", ", height ");
        sbB.append(i12);
        Log.i("FragmentTimeFreezeProcess", sbB.toString(), new Object[0]);
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.rewind();
        byteBufferWrap.position(0);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
        this.f13912u0.post(new Runnable() { // from class: W1.h
            @Override // java.lang.Runnable
            public final void run() {
                FragmentTimeFreezeProcess fragmentTimeFreezeProcess = this.f9766a;
                int i13 = i10;
                if (i13 == 0) {
                    fragmentTimeFreezeProcess.getClass();
                    if (FenShenCam.sIsEdit) {
                        Context context = fragmentTimeFreezeProcess.getContext();
                        if (context != null) {
                            Resources resources = context.getResources();
                            fragmentTimeFreezeProcess.Ai(fragmentTimeFreezeProcess.f13912u0, resources.getDimensionPixelOffset(R.dimen.dla), resources.getDimensionPixelOffset(R.dimen.dl_), Z.a.g().f20607j ? resources.getDimensionPixelOffset(R.dimen.dl6) : resources.getDimensionPixelOffset(R.dimen.dl5));
                        }
                        if (fragmentTimeFreezeProcess.f13887k0 != k.d) {
                            Log.w("FragmentTimeFreezeProcess", "showResetAndSaveEdit ignore, not stop", new Object[0]);
                        } else {
                            Log.d("FragmentTimeFreezeProcess", "showResetAndSaveEdit", new Object[0]);
                            fragmentTimeFreezeProcess.f13887k0 = k.f9776c;
                            fragmentTimeFreezeProcess.f13882i.setVisibility(4);
                            FragmentCloneProcess.Gd(fragmentTimeFreezeProcess.f13888l);
                            FragmentCloneProcess.Gd(fragmentTimeFreezeProcess.f13880h);
                            FragmentCloneProcess.Gd(fragmentTimeFreezeProcess.f13914w0);
                            FragmentCloneProcess.Gd(fragmentTimeFreezeProcess.f13896p);
                            fragmentTimeFreezeProcess.f13890m.setEnabled(true);
                            fragmentTimeFreezeProcess.f13882i.setEnabled(true);
                            fragmentTimeFreezeProcess.f13880h.setEnabled(true);
                        }
                        fragmentTimeFreezeProcess.H8(-1.0f);
                    }
                }
                fragmentTimeFreezeProcess.f13913v0[i13].setImageBitmap(bitmapCreateBitmap);
            }
        });
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final boolean sf() {
        return rf("tag_dialog_fragment_share");
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void si() {
        FragmentCloneProcess.yi(true);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void ti() {
        if (this.f13908q0) {
            String str = this.f13900t;
            if (str == null || this.f13909r0) {
                return;
            }
            this.f13909r0 = true;
            this.f13910s0 = false;
            this.f13911t0.setClearSurface(true);
            this.f13911t0.setVideoPath(str);
            this.f13911t0.setVisibility(0);
            this.f13911t0.i();
            mf();
            return;
        }
        this.f13907p0 = false;
        boolean z4 = Z.a.g().f20607j;
        V6();
        FenShenCam.Mode mode = W1.c.f9761a;
        if (mode != null && this.mCurrentMode == 213) {
            H7(mode.name(), true);
        }
        InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
        if (interfaceC1105yA != null) {
            interfaceC1105yA.onFragmentResume();
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void u7(int i10) {
        if (i10 == 2) {
            this.f13878g.u(R.drawable.ic_layer_drawable_freeze_start_cv);
            return;
        }
        if (i10 == 4) {
            this.f13878g.u(R.drawable.ic_layer_drawable_freeze_end_cv);
            return;
        }
        C2882b c2882b = this.f13878g.d;
        if (c2882b != null) {
            l5.q qVar = c2882b.f23659g;
            qVar.i(0);
            qVar.e = 8;
            c2882b.d.f23786Q = false;
        }
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        this.f13912u0.setRotation(C3294f.f28108n ? 0.0f : 90.0f);
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess, V3.A
    public final void x3() {
        ie(true);
        InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
        if (interfaceC1105yA != null) {
            interfaceC1105yA.onExitClicked();
        }
        ri();
    }

    @Override // com.android.camera.fragment.clone.FragmentCloneProcess
    public final void zh(FenShenCam.Mode mode, Uri uri) {
        this.f13907p0 = false;
        if (this.f13897q) {
            this.f13866W.setVisibility(8);
        }
        ContentValues contentValues = this.f13899s;
        if (contentValues != null) {
            this.f13900t = contentValues.getAsString("_data");
        }
    }
}
