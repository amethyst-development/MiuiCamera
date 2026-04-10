package com.android.camera.fragment.subtitle;

import A.C0586l;
import A.C0611q;
import A.E;
import A.F;
import A.N1;
import A.RunnableC0571i;
import A.T0;
import B2.c;
import Ib.i;
import P9.B;
import S3.f;
import S3.g;
import V3.X0;
import V3.c1;
import Y.d;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.data.data.j;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.android.camera.module.video.z;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.WavUtil;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.h0;
import io.reactivex.Completable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.TimeUnit;
import na.C3025a;
import na.C3026b;
import na.C3027c;
import na.C3028d;
import na.e;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSubtitle extends BaseFragment implements X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f14651a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f14652c;
    public View d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SoundWaveView f14653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SoundWaveView f14654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SoundWaveView f14655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    public a f14658k = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f14659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public B2.b f14660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14661n;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i10 = message.what;
            FragmentSubtitle fragmentSubtitle = FragmentSubtitle.this;
            switch (i10) {
                case 100:
                    fragmentSubtitle.b.setText("");
                    fragmentSubtitle.f14652c.setText("");
                    fragmentSubtitle.f14651a.setText("");
                    break;
                case 101:
                    if (fragmentSubtitle.isAdded()) {
                        fragmentSubtitle.f14659l.a(fragmentSubtitle.getResources().getString(C3028d.hint_subtitle_prompt));
                    }
                    break;
                case 102:
                    fragmentSubtitle.oa();
                    break;
            }
        }
    }

    public class b {
        public b() {
        }

        public final void a(String str) {
            FragmentSubtitle fragmentSubtitle = FragmentSubtitle.this;
            fragmentSubtitle.f14658k.removeCallbacksAndMessages(null);
            fragmentSubtitle.b.setText(str);
            fragmentSubtitle.f14652c.setText(str);
            fragmentSubtitle.f14651a.setText(str);
            if (((Boolean) T3.a.impl().map(new C0586l(7)).orElse(Boolean.FALSE)).booleanValue()) {
                TextView textView = fragmentSubtitle.b;
                int i10 = e.NoShadowStyle_light;
                d.e(textView, i10);
                d.e(fragmentSubtitle.f14652c, i10);
                d.e(fragmentSubtitle.f14651a, i10);
            } else {
                TextView textView2 = fragmentSubtitle.b;
                int i11 = e.NoShadowStyle;
                d.e(textView2, i11);
                d.e(fragmentSubtitle.f14652c, i11);
                d.e(fragmentSubtitle.f14651a, i11);
            }
            if (fragmentSubtitle.isAdded() && fragmentSubtitle.getResources().getString(C3028d.hint_subtitle_prompt).equals(str)) {
                fragmentSubtitle.b.setLetterSpacing(0.0f);
                fragmentSubtitle.f14652c.setLetterSpacing(0.0f);
                fragmentSubtitle.f14651a.setLetterSpacing(0.0f);
                fragmentSubtitle.f14658k.sendEmptyMessageDelayed(100, 5000L);
                return;
            }
            fragmentSubtitle.b.setLetterSpacing(0.05f);
            fragmentSubtitle.f14652c.setLetterSpacing(0.05f);
            fragmentSubtitle.f14651a.setLetterSpacing(0.05f);
            fragmentSubtitle.f14658k.sendEmptyMessageDelayed(100, 2000L);
        }
    }

    public final void Ac() {
        this.f14652c.setVisibility(8);
        this.b.setVisibility(8);
        this.f14651a.setVisibility(8);
        this.f14654g.setVisibility(8);
        this.f14653f.setVisibility(8);
        this.f14655h.setVisibility(8);
        this.f14654g.d = false;
        this.f14655h.d = false;
        this.f14653f.d = false;
    }

    @Override // V3.X0
    public final void F0() {
        oa();
        i iVarA = i.a.a("key_common");
        iVarA.a("subtitle_start_recording");
        iVarA.d();
        Log.d(this.TAG, "handleSubtitleRecordingStart: ", new Object[0]);
        c1.impl().ifPresent(new T0(this, 1));
        this.e = true;
        this.d.setVisibility(0);
        Zc();
        c1.impl().ifPresent(new E(2));
        if (!this.f14656i) {
            i iVarA2 = i.a.a("key_common");
            iVarA2.a("subtitle_start_no_network");
            iVarA2.d();
            return;
        }
        a aVar = this.f14658k;
        if (aVar != null) {
            aVar.sendEmptyMessageDelayed(101, 2000L);
        }
        B2.b bVar = this.f14660m;
        bVar.getClass();
        Z.a.g().f20608k = null;
        bVar.f1050p = System.currentTimeMillis();
        bVar.f1048n = false;
        bVar.f1049o = false;
        bVar.f1047m = 0L;
        if (bVar.f1044j.length() != 0) {
            StringBuilder sb2 = bVar.f1044j;
            sb2.delete(0, sb2.length());
        }
        bVar.f1045k = 1;
        if (bVar.f1038a) {
            try {
                if (bVar.f1054t) {
                    bVar.d();
                }
                bVar.c();
                C2.a aVar2 = new C2.a();
                aVar2.f1302a = null;
                aVar2.b = null;
                aVar2.f1303c = null;
                aVar2.d = null;
                aVar2.e = false;
                aVar2.f1304f = 0.0d;
                aVar2.f1305g = 0.0d;
                aVar2.f1309k = 1;
                aVar2.f1306h = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
                aVar2.f1307i = 40;
                aVar2.f1308j = 10;
                bVar.b = aVar2;
                aVar2.f1303c = new WeakReference<>(bVar.f1056v);
                aVar2.setPriority(10);
                aVar2.start();
                bVar.f1054t = true;
            } catch (Exception e) {
                Log.w(B.g(-1898253120, "\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7"), e);
            }
        }
    }

    @Override // V3.X0
    public final void V7(z zVar) {
        if (isAdded()) {
            B2.b bVar = this.f14660m;
            bVar.getClass();
            Log.d(B.g(-1898253120, "\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7"), B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf493\uf4b5\uf4a2\uf4b4\uf4a9\uf4b4\uf4ac\uf4a5\uf483\uf4af\uf4ae\uf4b4\uf4a5\uf4ae\uf4b4\uf481\uf4b3\uf4b9\uf4ae\uf4a3\uf4e0") + bVar.f1054t, new Object[0]);
            if (bVar.f1054t) {
                Completable.create(new N1(bVar)).timeout(500L, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new c(bVar, zVar));
            } else {
                zVar.a(bVar.b());
            }
        }
    }

    public final void Zc() {
        Ac();
        int dimensionPixelSize = getResources().getDimensionPixelSize(C3025a.subtitle_view_width);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C3025a.subtitle_landscape_margin);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(C3025a.subtitle_cinematic_aspect_ratio_margin);
        if (!isLandScape() || C3290b.L()) {
            Ac();
            ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).bottomMargin = C3290b.i() + this.f14661n + (j.V() ? getResources().getDimensionPixelSize(C3025a.zoom_ratio_dot_gap) + getResources().getDimensionPixelSize(C3025a.zoom_ratio_dot_text_width) : 0);
            this.f14651a.setVisibility(0);
            j3(this.f14657j);
            this.f14651a.setRotation(isFlipRotate() ? 180.0f : 0.0f);
            this.f14653f.a();
            return;
        }
        Rect rectP = C3290b.p(1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        int i10 = rectP.top;
        int iHeight = rectP.height();
        int i11 = C3294f.f28100f;
        int iCenterY = rectP.centerY();
        int i12 = (i11 - i10) - iHeight;
        if (isLeftLandScape()) {
            this.b.setVisibility(0);
            this.f14654g.setVisibility(0);
            this.f14654g.a();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14654g.getLayoutParams();
            marginLayoutParams.bottomMargin = (((this.f14654g.getHeight() / 2) + ((iCenterY + i12) - iHeight)) - dimensionPixelSize) - dimensionPixelSize2;
            marginLayoutParams2.leftMargin = dimensionPixelSize3;
            return;
        }
        if (isRightLandScape()) {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f14655h.getLayoutParams();
            marginLayoutParams.bottomMargin = (((this.f14655h.getHeight() / 2) + ((iCenterY + i12) - iHeight)) - dimensionPixelSize) - dimensionPixelSize2;
            marginLayoutParams3.rightMargin = dimensionPixelSize3;
            this.f14652c.setVisibility(0);
            this.f14655h.setVisibility(0);
            this.f14655h.a();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C3027c.fragment_subtitle;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSubtitle";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.d = view.findViewById(C3026b.subtitle_view_menu);
        this.b = (TextView) view.findViewById(C3026b.voice_value_left);
        this.f14652c = (TextView) view.findViewById(C3026b.voice_value_right);
        this.f14651a = (TextView) view.findViewById(C3026b.voice_value_vertical);
        this.f14653f = (SoundWaveView) view.findViewById(C3026b.speed_sw_view);
        this.f14654g = (SoundWaveView) view.findViewById(C3026b.speed_sw_view_left);
        this.f14655h = (SoundWaveView) view.findViewById(C3026b.speed_sw_view_right);
        registerProtocol();
        this.f14659l = new b();
        B2.b bVar = new B2.b(getContext());
        this.f14660m = bVar;
        bVar.f1043i = this.f14659l;
    }

    @Override // V3.X0
    public final void j3(boolean z4) {
        this.f14657j = z4;
        if (z4) {
            this.f14653f.setVisibility(8);
        } else if (this.e) {
            if (!isLandScape() || C3290b.L()) {
                this.f14653f.setVisibility(0);
            }
        }
    }

    @Override // V3.X0
    public final void mb() {
        Log.d(this.TAG, "handleSubtitleRecordingResume: ", new Object[0]);
        this.e = true;
        if (!((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue()) {
            this.d.setVisibility(0);
        }
        c1.impl().ifPresent(new E(2));
        Zc();
        B2.b bVar = this.f14660m;
        bVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        bVar.f1051q = jCurrentTimeMillis;
        bVar.f1047m = (jCurrentTimeMillis - bVar.f1046l) + bVar.f1047m;
        bVar.f1048n = false;
    }

    @Override // V3.X0
    public final void oa() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) activity.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                this.f14656i = true;
                Log.d(this.TAG, "checkNetWorkStatus: netWork is available ", new Object[0]);
            } else {
                this.f14656i = false;
                Log.d(this.TAG, "checkNetWorkStatus: netWork is unavailable", new Object[0]);
                activity.runOnUiThread(new RunnableC0571i(this, 1));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Log.d(this.TAG, "onDestroy", new Object[0]);
        super.onDestroy();
        a aVar = this.f14658k;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
            this.f14658k = null;
        }
        if (this.f14659l != null) {
            this.f14659l = null;
        }
        B2.b bVar = this.f14660m;
        bVar.f1043i = null;
        Z.a.g().f20608k = bVar.f1044j.toString();
        if (bVar.f1054t) {
            bVar.d();
        }
        bVar.f1048n = true;
        c1.impl().ifPresent(new A.B(3));
    }

    @Override // V3.X0
    public final String p7() {
        return this.f14660m.b();
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        return M.j.a(-1, -1);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (((Boolean) Z.a.i().t(h0.class).map(new A2.a(this, 0)).orElse(Boolean.FALSE)).booleanValue() && this.e) {
            Zc();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(X0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(X0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        this.f14661n = getResources().getDimensionPixelSize(C3025a.subtitle_vertical_normal_margin);
        Rect rectP = C3290b.p(1);
        int i10 = rectP.top;
        int iHeight = rectP.height();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        marginLayoutParams.topMargin = i10;
        marginLayoutParams.height = iHeight;
        if (C3290b.U()) {
            this.f14661n = getResources().getDimensionPixelSize(C3025a.subtitle_vertical_margin);
        }
        if (C3290b.P()) {
            this.f14661n = getResources().getDimensionPixelSize(C3025a.subtitle_vertical_laptop_margin);
        }
        if (this.e) {
            Zc();
        }
    }

    @Override // V3.X0
    public final void w4() {
        Log.d(this.TAG, "handleSubtitleRecordingPause: ", new Object[0]);
        this.e = false;
        Ac();
        this.d.setVisibility(8);
        c1.impl().ifPresent(new E(2));
        b bVar = this.f14659l;
        if (bVar != null) {
            bVar.a("");
        }
        B2.b bVar2 = this.f14660m;
        bVar2.getClass();
        bVar2.f1046l = System.currentTimeMillis();
        bVar2.f1048n = true;
    }

    @Override // V3.X0
    public final void z5() {
        Log.d(this.TAG, "handleSubtitleRecordingStop: ", new Object[0]);
        c1.impl().ifPresent(new F(4));
        this.e = false;
        this.d.setVisibility(0);
        b bVar = this.f14659l;
        if (bVar != null) {
            bVar.a("");
        }
        B2.b bVar2 = this.f14660m;
        bVar2.f1038a = true;
        bVar2.f1049o = true;
        Log.d(B.g(-1898253120, "\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7"), B.g(-1898253120, "\uf4b3\uf4b4\uf4af\uf4b0\uf492\uf4a5\uf4a3\uf4af\uf4b2\uf4a4\uf4a9\uf4ae\uf4a7\uf4fa\uf4a3\uf4b5\uf4b2\uf4b2\uf4a5\uf4ae\uf4b4\uf4e0\uf4b3\uf4b5\uf4a2\uf4b4\uf4a9\uf4b4\uf4ac\uf4a5\uf4e0\uf4b4\uf4b9\uf4b0\uf4a5\uf4e0\uf4fa\uf4e0") + bVar2.f1041g, new Object[0]);
        if (B.g(-1898253120, "\uf4f0").equals(bVar2.f1041g) && bVar2.f1054t) {
            bVar2.d();
        }
        bVar2.f1053s = bVar2.f1052r;
        Ac();
    }
}
