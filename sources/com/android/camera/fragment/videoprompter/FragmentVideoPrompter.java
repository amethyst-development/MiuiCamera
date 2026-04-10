package com.android.camera.fragment.videoprompter;

import A.A;
import A.C0587l0;
import A.C0593m1;
import A.C0622s1;
import A.C0628t2;
import A.C0644w3;
import A.E2;
import A.J;
import A.K3;
import A3.C0693i0;
import A3.C0697j0;
import A3.H;
import A3.W;
import E2.e;
import E2.f;
import E2.x;
import H4.d;
import Ib.g;
import Ib.i;
import S3.g;
import S3.j;
import V3.InterfaceC1065d0;
import V3.e1;
import V3.j1;
import Xb.C1111a;
import Xb.I;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.videoprompter.ArbitraryRectLayout;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.fragment.videoprompter.b;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.o0;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentVideoPrompter extends BaseFragment implements j, View.OnTouchListener, View.OnClickListener {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static int[] f14991k0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f14992V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f14993W;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f14995Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArbitraryRectLayout f14996a;
    public ScrollView b;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public View f15001d0;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f15003f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f15004f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Layout f15005g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f15006g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f15007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f15009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Disposable f15011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Disposable f15013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f15014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LottieAnimationView f15015m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView f15016n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LottieAnimationView f15017o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f15018p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.android.camera.fragment.videoprompter.b f15019q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SpannableStringBuilder f15020r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextAppearanceSpan f15021s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f15022t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f15023u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f15024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f15025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f15026y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f14999c = new PointF();
    public final int[] d = {0, 0};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f14994Y = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f14997a0 = false;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f14998b0 = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f15000c0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f15002e0 = true;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public c f15008h0 = c.f15029a;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f15010i0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f15012j0 = 0;

    public class a extends TransitionListener {
        public a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            super.onBegin(obj);
            FragmentVideoPrompter.this.b.setVerticalScrollBarEnabled(false);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            FragmentVideoPrompter.this.b.setVerticalScrollBarEnabled(true);
        }
    }

    public class b extends ViewPropertyAnimatorListenerAdapter {
        public b() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationStart(View view) {
            super.onAnimationStart(view);
            FragmentVideoPrompter.this.f15014l.setVisibility(0);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f15029a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f15030c;
        public static final c d;
        public static final /* synthetic */ c[] e;

        static {
            c cVar = new c("RECORDING_STATE_IDLE", 0);
            f15029a = cVar;
            c cVar2 = new c("RECORDING_STATE_ON_GOING", 1);
            b = cVar2;
            c cVar3 = new c("RECORDING_STATE_PAUSE", 2);
            f15030c = cVar3;
            c cVar4 = new c("RECORDING_STATE_STOP", 3);
            d = cVar4;
            e = new c[]{cVar, cVar2, cVar3, cVar4};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) e.clone();
        }
    }

    public static void Af(String str, String str2) {
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str2, "attr_in_recording");
        iVar.a(new d(str, null, "click", null));
        iVar.d();
    }

    public static /* synthetic */ void wc(FragmentVideoPrompter fragmentVideoPrompter, int i10) {
        int[] iArr = fragmentVideoPrompter.d;
        iArr[0] = i10;
        fragmentVideoPrompter.Yf();
        int i11 = iArr[1];
        if (i11 > 0 && !fragmentVideoPrompter.f15000c0) {
            int i12 = i10 / i11;
            fragmentVideoPrompter.f15022t = i12;
            if (fragmentVideoPrompter.f15024w != i12) {
                fragmentVideoPrompter.ah();
                fragmentVideoPrompter.f15024w = fragmentVideoPrompter.f15022t;
            }
        }
        if ((fragmentVideoPrompter.f15003f.getHeight() + fragmentVideoPrompter.f15025x) - fragmentVideoPrompter.b.getHeight() != i10) {
            fragmentVideoPrompter.f14995Z = false;
        } else {
            fragmentVideoPrompter.f14995Z = true;
            Log.d(fragmentVideoPrompter.TAG, "initView: mIsBottomReached is true ", new Object[0]);
        }
    }

    public final void Ac() {
        Disposable disposable = this.f15013k;
        if (disposable != null && !disposable.isDisposed()) {
            this.f15013k.dispose();
            this.f15013k = null;
        }
        this.f15013k = Flowable.timer(200L, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new E2.g(this, 0));
    }

    @Override // S3.j
    @SuppressLint({"CheckResult"})
    public final void C0(int i10) {
        int i11 = this.f15012j0;
        if ((i11 & i10) != 0) {
            this.f15012j0 = i10 ^ i11;
        }
        if (!((Boolean) InterfaceC1065d0.impl().map(new J(4)).orElse(Boolean.FALSE)).booleanValue()) {
            int i12 = this.f15012j0;
            if ((i12 & 2) != 0) {
                this.f15012j0 = i12 ^ 2;
            }
        }
        if (this.f14996a != null && this.f15004f0 && this.f15012j0 == 0 && v.h0(this.mCurrentMode) && this.f14996a.getVisibility() != 0) {
            ie();
            this.f15019q.c();
            ud();
            ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
            ie();
            arbitraryRectLayout.f14970o = this.f15019q.a(getDegree());
            this.f14996a.x(getDegree(), Rect.unflattenFromString(Z.a.f().l("pref_video_prompter_location_key", "")), true);
            rf(true);
            if (this.f15008h0 == c.b) {
                this.f15014l.setVisibility(8);
                this.f15015m.setVisibility(0);
                LottieAnimationView lottieAnimationView = this.f15015m;
                lottieAnimationView.setContentDescription(lottieAnimationView.getContext().getString(R.string.gw2));
                Eg(true, false);
            } else {
                this.f15014l.setVisibility(0);
                this.f15015m.setVisibility(8);
                this.f15015m.setImageResource(R.drawable.video_prompter_zoom_in);
                Eg(true, true);
            }
            this.f14993W = false;
            this.f15020r.clearSpans();
            this.f15003f.setText(this.f15020r);
            this.f15024w = -1;
            this.f14997a0 = false;
        }
    }

    public final void Cf(boolean z4) {
        this.f15026y = z4;
        if (z4) {
            this.f15018p.setAlpha(1.0f);
            this.f15018p.setColorFilter(o.x());
        } else {
            this.f15018p.setAlpha(0.7f);
            this.f15018p.setColorFilter(getContext().getColor(R.color.white));
        }
    }

    public final void Eg(boolean z4, boolean z7) {
        if (!z7) {
            if (z4) {
                this.f15016n.setAlpha(0.3f);
            }
            this.f15016n.setClickable(false);
        } else {
            if (z4) {
                this.f15016n.setAlpha(1.0f);
            } else {
                ViewCompat.animate(this.f15016n).setDuration(200L).alpha(1.0f).setInterpolator(new Ui.g()).start();
            }
            this.f15016n.setClickable(true);
        }
    }

    @Override // S3.j
    public final void G9() {
        if (v.h0(this.mCurrentMode)) {
            this.f15008h0 = c.b;
            this.f15014l.setVisibility(8);
            this.f15015m.setVisibility(0);
            LottieAnimationView lottieAnimationView = this.f15015m;
            lottieAnimationView.setContentDescription(lottieAnimationView.getContext().getString(R.string.gw2));
            Eg(true, false);
            if (this.f14992V) {
                return;
            }
            ke(true, true);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void Gd() {
        if (C3290b.P()) {
            EnumMap enumMap = this.f15019q.f15063a;
            boolean zIsEmpty = enumMap.isEmpty();
            b.EnumC0212b enumC0212b = b.EnumC0212b.f15068c;
            if (zIsEmpty ? false : enumMap.containsKey(enumC0212b)) {
                pg(enumC0212b);
                return;
            }
            K3 k3V = h.V(this.mCurrentMode, Z.a.f().K());
            if (k3V.f92a && !k3V.b && h.h1()) {
                ai(enumC0212b, getResources().getDimensionPixelSize(R.dimen.drj));
            }
        }
    }

    @Override // S3.j
    public final void Ja() {
        if (v.h0(this.mCurrentMode)) {
            this.f15008h0 = c.b;
            if (this.f14992V) {
                return;
            }
            ke(true, true);
        }
    }

    @Override // S3.j
    public final void Pg(float f10) {
        this.f15003f.setTextSize(0, f10);
        this.f14997a0 = false;
    }

    @Override // S3.j
    public final void Sb() {
        Log.d(this.TAG, "onChangeTextSizeAfter: mIsPlayingText =" + this.f14992V, new Object[0]);
        this.f15003f.post(new E2(this, 5));
        this.f15000c0 = false;
    }

    @Override // S3.j
    public final void T1() {
        ie();
        if (this.f15019q.f15063a.isEmpty()) {
            ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
            if (arbitraryRectLayout.f14973r) {
                return;
            }
            ie();
            arbitraryRectLayout.f14970o = this.f15019q.a(getDegree());
            ArbitraryRectLayout arbitraryRectLayout2 = this.f14996a;
            if (arbitraryRectLayout2.e == null) {
                return;
            }
            AnimState animState = arbitraryRectLayout2.b;
            ArbitraryRectLayout.b bVar = arbitraryRectLayout2.f14957V;
            if (animState.contains(bVar)) {
                Folme.clean(arbitraryRectLayout2);
                float rotation = arbitraryRectLayout2.getRotation();
                float f10 = arbitraryRectLayout2.f14972q;
                if (rotation != f10) {
                    arbitraryRectLayout2.setRotation(f10);
                }
            }
            if (arbitraryRectLayout2.f14977w || arbitraryRectLayout2.e.topMargin <= arbitraryRectLayout2.f14970o.top || arbitraryRectLayout2.f14972q != 0) {
                return;
            }
            arbitraryRectLayout2.b.clear();
            arbitraryRectLayout2.b.add(bVar, arbitraryRectLayout2.f14970o.top);
            arbitraryRectLayout2.q(500L);
            Folme.useAt(arbitraryRectLayout2).state().to(arbitraryRectLayout2.b, arbitraryRectLayout2.f14959a);
        }
    }

    @Override // S3.j
    public final void Tc() {
        Log.d(this.TAG, "onChangeTextSizeBefore: mIsPlayingText =" + this.f14992V, new Object[0]);
        this.f15000c0 = true;
        if (this.f14992V) {
            sf();
        }
    }

    public final int Td() {
        int lineCount = this.f15003f.getLineCount();
        if (lineCount == 0) {
            return 0;
        }
        return this.f15003f.getHeight() / lineCount;
    }

    @Override // S3.j
    public final void Th(int i10) {
        Log.d(this.TAG, C0644w3.i("onTextSpeedChanged: textSpeed = ", i10), new Object[0]);
        this.e = i10;
        if (this.f14992V) {
            Ac();
        } else {
            ke(true, true);
        }
    }

    @SuppressLint({"CheckResult"})
    public final void We() {
        int i10;
        sf();
        if (this.f14995Z) {
            this.d[0] = 0;
            this.f14995Z = false;
        }
        Yf();
        this.f15011j = Observable.interval((Td() == 0 || (i10 = this.e) == 0) ? 50 : (60000 / i10) / r0, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new e(this, 0));
    }

    @Override // S3.j
    public final void Y1(boolean z4) {
        if (v.h0(this.mCurrentMode)) {
            this.f15008h0 = c.d;
            if (z4) {
                this.f14996a.setVisibility(8);
                return;
            }
            boolean z7 = this.f14993W;
            if (z7) {
                yh(z7);
            }
            ViewCompat.setAlpha(this.f15014l, 0.0f);
            ViewCompat.animate(this.f15014l).setDuration(200L).alpha(1.0f).setInterpolator(new Ui.g()).setListener(new b()).start();
            this.f15015m.setVisibility(8);
            Eg(false, true);
            if (this.f14992V) {
                ke(false, true);
            }
            if (this.f14995Z) {
                this.b.smoothScrollTo(0, 0);
                this.f14995Z = false;
            }
        }
    }

    public final void Yf() {
        if (this.f14997a0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.f14996a.findViewById(R.id.top_container);
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f14996a.findViewById(R.id.bottom_container);
        ViewGroup.LayoutParams layoutParams = this.f15009i.getLayoutParams();
        int iTd = Td();
        int height = (this.f14996a.getHeight() - linearLayout.getHeight()) - constraintLayout.getHeight();
        if (iTd != 0) {
            int i10 = height / iTd;
            if (height != i10 * iTd) {
                i10++;
            }
            if (this.f15003f.getHeight() > height) {
                this.f15025x = (i10 - 3) * iTd;
            } else if (this.f15003f.getLineCount() > 3) {
                this.f15025x = (((this.f15003f.getLineCount() - 3) * iTd) + height) - this.f15003f.getHeight();
            }
            int i11 = this.f15025x;
            if (i11 != 0) {
                layoutParams.height = i11;
                this.f15009i.setLayoutParams(layoutParams);
            }
            this.d[1] = Td();
            this.f14997a0 = true;
            this.f15022t = 0;
        }
    }

    public final void Zc() {
        Folme.clean(this.f14996a);
        this.f14996a.setAnimating(false);
        ie();
        this.f15019q.c();
        ud();
        this.f14996a.setCurrentOrientation(getDegree());
        this.f14996a.setRotation(getDegree());
        ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
        ie();
        arbitraryRectLayout.f14970o = this.f15019q.a(getDegree());
        if (!this.f14993W) {
            this.f14996a.b(Rect.unflattenFromString(Z.a.f().l("pref_video_prompter_location_key", "")), true);
        } else {
            ArbitraryRectLayout arbitraryRectLayout2 = this.f14996a;
            arbitraryRectLayout2.b(arbitraryRectLayout2.getCurrentLocationByDisplay(), false);
        }
    }

    public final void ah() {
        Layout layout = this.f15005g;
        if (layout == null || this.f15020r == null) {
            return;
        }
        try {
            this.f15023u = layout.getLineStart(this.f15022t + 1);
            this.f15020r.setSpan(this.f15021s, this.f15023u, this.f15005g.getLineEnd(this.f15022t + 2), 33);
            this.f15003f.setText(this.f15020r);
        } catch (IndexOutOfBoundsException unused) {
            Log.w(this.TAG, "updateTextHeightLight: change text size so quickly caused", new Object[0]);
        }
    }

    @Override // S3.j
    public final void ai(b.EnumC0212b enumC0212b, int i10) {
        boolean z4;
        Rect rect = new Rect();
        ie();
        com.android.camera.fragment.videoprompter.b bVar = this.f15019q;
        int degree = getDegree();
        bVar.e = degree;
        EnumMap enumMap = bVar.f15063a;
        if (enumMap.containsKey(enumC0212b)) {
            z4 = false;
        } else {
            b.a aVar = new b.a();
            Rect rect2 = new Rect();
            aVar.f15065a = rect2;
            aVar.b = new Rect();
            int iOrdinal = enumC0212b.ordinal();
            z4 = true;
            if (iOrdinal == 0) {
                rect2.top = bVar.d + i10;
                aVar.f15066c = true;
            } else if (iOrdinal == 1) {
                rect2.bottom = bVar.d + i10;
                aVar.f15066c = true;
            } else if (iOrdinal == 2) {
                int i11 = bVar.d + i10;
                rect2.left = i11;
                rect2.right = i11;
            }
            enumMap.put(enumC0212b, aVar);
            Log.d("TipLocationManager", "getCurrentLimitRect: add tip, type = " + enumC0212b + ", orientation = " + degree + ", location =" + i10, new Object[0]);
            bVar.b();
        }
        Log.d("TipLocationManager", "getCurrentLimitRect: mCurrentLimitRect = " + bVar.f15064c.toString(), new Object[0]);
        rect.set(bVar.f15064c);
        if (z4 && v.h0(this.mCurrentMode)) {
            ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
            arbitraryRectLayout.f14970o = rect;
            arbitraryRectLayout.p();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 236;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edw;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVideoPrompter";
    }

    public final void ie() {
        if (this.f15019q == null) {
            Global.getApplication();
            I.b(Global.getApplication());
            com.android.camera.fragment.videoprompter.b bVar = new com.android.camera.fragment.videoprompter.b();
            bVar.f15063a = new EnumMap(b.EnumC0212b.class);
            bVar.c();
            this.f15019q = bVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0129  */
    /* JADX WARN: Type inference failed for: r1v4, types: [E2.f] */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initView(@NonNull View view) {
        int i10 = 0;
        super.initView(view);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        this.f15006g0 = C3593b.G();
        if (f14991k0 == null) {
            if (C3290b.b()) {
                f14991k0 = new int[]{0, 4, 13, 2, 6, 7};
            } else {
                f14991k0 = new int[]{0, 4, 13, 1, 2, 6, 7};
            }
        }
        ArbitraryRectLayout arbitraryRectLayout = (ArbitraryRectLayout) view;
        this.f14996a = arbitraryRectLayout;
        ie();
        arbitraryRectLayout.f14970o = this.f15019q.a(getDegree());
        this.f15021s = new TextAppearanceSpan(null, Typeface.create("sans-serif-medium", 1).getStyle(), 0, ColorStateList.valueOf(-1), null);
        TextView textView = (TextView) view.findViewById(R.id.video_prompt_text_view);
        this.f15003f = textView;
        this.f15007h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: E2.f
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                FragmentVideoPrompter fragmentVideoPrompter = this.f2111a;
                fragmentVideoPrompter.f15005g = fragmentVideoPrompter.f15003f.getLayout();
            }
        };
        textView.addOnAttachStateChangeListener(new E2.h(this));
        TextView textView2 = this.f15003f;
        float f10 = ((o0) Z.a.i().v(o0.class)).b;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dra);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dr_);
        float f11 = dimensionPixelSize;
        if (f11 <= f10) {
            f11 = dimensionPixelSize2;
            if (f11 < f10) {
                ((o0) Z.a.i().v(o0.class)).b = f11;
            }
            textView2.setTextSize(0, f10);
            this.e = ((o0) Z.a.i().v(o0.class)).f21907c;
            this.f15009i = (LinearLayout) view.findViewById(R.id.blankArea);
            ScrollView scrollView = (ScrollView) view.findViewById(R.id.video_prompt_text_container);
            this.b = scrollView;
            scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: E2.c
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view2, int i11, int i12, int i13, int i14) {
                    FragmentVideoPrompter.wc(this.f2108a, i12);
                }
            });
            this.b.setOnTouchListener(new E2.d(this, i10));
            ImageView imageView = (ImageView) view.findViewById(R.id.close_btn);
            this.f15014l = imageView;
            imageView.setOnClickListener(this);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.zoom_btn);
            this.f15015m = lottieAnimationView;
            if (C0628t2.f402f.d) {
                lottieAnimationView.setOnTouchListener(this);
            } else {
                lottieAnimationView.setOnClickListener(this);
            }
            if (I.b(getContext())) {
                this.f15015m.setScaleX(-1.0f);
                InterfaceC1065d0.impl().ifPresent(new C0693i0(this, 3));
                this.f14996a.setNeedReversal(this.f15010i0);
            }
            ImageView imageView2 = (ImageView) view.findViewById(R.id.edit_text_btn);
            this.f15016n = imageView2;
            imageView2.setOnClickListener(this);
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) view.findViewById(R.id.play_text_btn);
            this.f15017o = lottieAnimationView2;
            lottieAnimationView2.setOnClickListener(this);
            this.f15018p = (ImageView) view.findViewById(R.id.adjust_text_btn);
            Cf(false);
            this.f15018p.setOnClickListener(this);
            view.findViewById(R.id.move_container).setOnTouchListener(this);
            view.findViewById(R.id.zoom_left).setOnTouchListener(this);
            view.findViewById(R.id.zoom_right).setOnTouchListener(this);
            if ((!c3593b.e.h5() && h.b1()) || h.t0() || com.android.camera.data.data.j.H()) {
                ai(b.EnumC0212b.f15067a, getContext().getResources().getDimensionPixelSize(R.dimen.drj));
            }
            return;
        }
        ((o0) Z.a.i().v(o0.class)).b = f11;
        f10 = f11;
        textView2.setTextSize(0, f10);
        this.e = ((o0) Z.a.i().v(o0.class)).f21907c;
        this.f15009i = (LinearLayout) view.findViewById(R.id.blankArea);
        ScrollView scrollView2 = (ScrollView) view.findViewById(R.id.video_prompt_text_container);
        this.b = scrollView2;
        scrollView2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: E2.c
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view2, int i11, int i12, int i13, int i14) {
                FragmentVideoPrompter.wc(this.f2108a, i12);
            }
        });
        this.b.setOnTouchListener(new E2.d(this, i10));
        ImageView imageView3 = (ImageView) view.findViewById(R.id.close_btn);
        this.f15014l = imageView3;
        imageView3.setOnClickListener(this);
        LottieAnimationView lottieAnimationView3 = (LottieAnimationView) view.findViewById(R.id.zoom_btn);
        this.f15015m = lottieAnimationView3;
        if (C0628t2.f402f.d) {
        }
        if (I.b(getContext())) {
        }
        ImageView imageView22 = (ImageView) view.findViewById(R.id.edit_text_btn);
        this.f15016n = imageView22;
        imageView22.setOnClickListener(this);
        LottieAnimationView lottieAnimationView22 = (LottieAnimationView) view.findViewById(R.id.play_text_btn);
        this.f15017o = lottieAnimationView22;
        lottieAnimationView22.setOnClickListener(this);
        this.f15018p = (ImageView) view.findViewById(R.id.adjust_text_btn);
        Cf(false);
        this.f15018p.setOnClickListener(this);
        view.findViewById(R.id.move_container).setOnTouchListener(this);
        view.findViewById(R.id.zoom_left).setOnTouchListener(this);
        view.findViewById(R.id.zoom_right).setOnTouchListener(this);
        if (!c3593b.e.h5()) {
            return;
        } else {
            return;
        }
        ai(b.EnumC0212b.f15067a, getContext().getResources().getDimensionPixelSize(R.dimen.drj));
    }

    public final void ke(boolean z4, boolean z7) {
        if (this.f15017o.isAnimating()) {
            return;
        }
        this.f14992V = z4;
        if (z7) {
            this.f15017o.setAnimation(z4 ? R.raw.video_prompter_play : R.raw.video_prompter_stop);
            this.f15017o.playAnimation();
        } else if (!z4) {
            this.f15017o.setImageResource(R.drawable.ic_video_prompter_play);
        }
        if (z4) {
            LottieAnimationView lottieAnimationView = this.f15017o;
            lottieAnimationView.setContentDescription(lottieAnimationView.getContext().getString(R.string.fr_));
            We();
        } else {
            LottieAnimationView lottieAnimationView2 = this.f15017o;
            lottieAnimationView2.setContentDescription(lottieAnimationView2.getContext().getString(R.string.gw0));
            sf();
        }
    }

    @Override // S3.j
    public final void lb() {
        if (v.h0(this.mCurrentMode)) {
            this.f15008h0 = c.f15030c;
            if (this.f14992V) {
                ke(false, true);
            }
        }
    }

    public final void mf() {
        if (this.f14992V) {
            ke(false, false);
        }
        Disposable disposable = this.f15013k;
        if (disposable != null && !disposable.isDisposed()) {
            this.f15013k.dispose();
            this.f15013k = null;
        }
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.scrollTo(0, 0);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        ArbitraryRectLayout arbitraryRectLayout;
        super.notifyAfterFrameAvailable(i10);
        if (!v.h0(this.mCurrentMode)) {
            z7(0);
            this.f15012j0 = 0;
        } else {
            if (this.f15012j0 != 0 || (arbitraryRectLayout = this.f14996a) == null || arbitraryRectLayout.f14974s) {
                return;
            }
            C0(0);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        if (this.f15006g0) {
            if (oVar == k3.o.f23227a) {
                ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
                if (!arbitraryRectLayout.f14974s) {
                    if (arbitraryRectLayout.getVisibility() == 0) {
                        this.f14996a.setVisibility(4);
                    }
                    this.f14996a.setAlphaAnimating(true);
                    return;
                }
            }
            if (oVar == k3.o.f23228c) {
                if (!v.h0(this.mCurrentMode)) {
                    this.f14996a.setAlphaAnimating(false);
                } else {
                    if (this.f15012j0 != 0 || this.f14996a.getVisibility() == 0) {
                        return;
                    }
                    Folme.clean(this.f14996a);
                    Zc();
                    this.f14996a.w();
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId", "ClickableViewAccessibility"})
    public final void onClick(View view) {
        if (this.f15004f0) {
            ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
            if (!arbitraryRectLayout.f14973r && arbitraryRectLayout.getVisibility() == 0 && !this.f15017o.isAnimating() && !((Boolean) g.a.f8386a.d(S3.i.class).map(new H(3)).orElse(Boolean.FALSE)).booleanValue()) {
                if (this.f15001d0 != null) {
                    LogU.i(this.TAG, "onClick: is touching");
                    return;
                }
                switch (view.getId()) {
                    case R.id.adjust_text_btn /* 2131427433 */:
                        LogU.i(this.TAG, "onClick: adjust_text_btn");
                        M.i.n(this.f15018p);
                        if (this.f15026y) {
                            wf(false);
                        } else {
                            Cf(true);
                            f14991k0[0] = 0;
                            InterfaceC1065d0.impl().ifPresent(new A(21));
                        }
                        Af("prompter_scrolling_edit", r5());
                        break;
                    case R.id.close_btn /* 2131427752 */:
                        LogU.i(this.TAG, "onClick: close_btn");
                        v.x0(this.mCurrentMode, false);
                        e1.impl().ifPresent(new C0622s1(16));
                        j1.impl().ifPresent(new C0587l0(25));
                        this.f14996a.setVisibility(8);
                        z7(0);
                        G4.a.g("video_prompter_close");
                        break;
                    case R.id.edit_text_btn /* 2131427993 */:
                        LogU.i(this.TAG, "onClick: edit_text_btn");
                        C1111a.b((ActivityBase) requireActivity(), VideoPrompterEditActivity.class);
                        G4.a.g("prompter_text_edit");
                        break;
                    case R.id.play_text_btn /* 2131428988 */:
                        LogU.i(this.TAG, "onClick: play_text_btn");
                        M.i.n(this.f15017o);
                        ke(!this.f14992V, true);
                        if (!this.f14992V) {
                            Af("prompter_pause", r5());
                        } else {
                            Af("prompter_play", r5());
                        }
                        break;
                    case R.id.zoom_btn /* 2131429936 */:
                        LogU.i(this.TAG, "onClick: zoom_btn");
                        M.i.n(this.f15015m);
                        if (!C0628t2.f402f.d) {
                            this.f15015m.setOnTouchListener(this);
                        }
                        yh(this.f14993W);
                        break;
                }
                return;
            }
        }
        LogU.i(this.TAG, "onClick: two clicks time interval too short for video prompter");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f15004f0 = false;
        if (this.f15026y) {
            wf(true);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Log.d(this.TAG, "onResume: ", new Object[0]);
        super.onResume();
        ie();
        String strN = x.n(getActivity(), true);
        TextView textView = this.f15003f;
        if (textView != null) {
            if (strN != null) {
                textView.setText(strN);
            }
            this.f15020r = new SpannableStringBuilder(this.f15003f.getText());
        }
        wf(true);
        Gd();
        this.f14997a0 = false;
        this.f15024w = -1;
        this.f15022t = 0;
        this.f15004f0 = true;
        C0(0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        mf();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001c  */
    @Override // android.view.View.OnTouchListener
    @SuppressLint({"NonConstantResourceId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            View view2 = this.f15001d0;
            if (view2 != null && view2 != view) {
                return false;
            }
            ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
            ie();
            arbitraryRectLayout.f14970o = this.f15019q.a(getDegree());
            this.f15001d0 = view;
        } else if (action == 1) {
            View view3 = this.f15001d0;
            if (view3 != view) {
                return true;
            }
            if (view3 != null) {
                this.f15001d0 = null;
            }
            if (!this.f15002e0) {
                this.f15002e0 = true;
                return false;
            }
        } else if (action == 2) {
            if (this.f15001d0 != view) {
                return false;
            }
        } else if (action != 3 && action != 6) {
            if (action == 7) {
            }
        }
        if (!this.f15002e0) {
            return false;
        }
        switch (view.getId()) {
            case R.id.move_container /* 2131428799 */:
                Log.d(this.TAG, "onTouch: move", new Object[0]);
                this.f14996a.o(motionEvent);
                break;
            case R.id.zoom_btn /* 2131429936 */:
                if (!this.f14993W || !this.f14996a.o(motionEvent)) {
                    onClick(view);
                }
                break;
            case R.id.zoom_left /* 2131429938 */:
                Log.d(this.TAG, "onTouch: zoom left", new Object[0]);
                this.f14996a.C(motionEvent);
                if (this.f14997a0) {
                    ah();
                }
                this.f14997a0 = false;
                break;
            case R.id.zoom_right /* 2131429946 */:
                Log.d(this.TAG, "onTouch: zoom right", new Object[0]);
                this.f14996a.C(motionEvent);
                if (this.f14997a0) {
                    ah();
                }
                this.f14997a0 = false;
                break;
        }
        if (motionEvent.getAction() == 1) {
            int id2 = view.getId();
            if (id2 == R.id.move_container) {
                Af("prompter_position_adjust", r5());
            } else if (id2 == R.id.zoom_left || id2 == R.id.zoom_right) {
                Af("prompter_size_adjust", r5());
            }
        }
        return true;
    }

    @Override // S3.j
    public final void pg(b.EnumC0212b enumC0212b) {
        ie();
        boolean z4 = this.f15019q.f15063a.remove(enumC0212b) != null;
        if (v.h0(this.mCurrentMode) && !((Boolean) e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue() && z4) {
            T1();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 == 16 || i11 == 64) && this.f15026y) {
            wf(true);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        Log.d(this.TAG, C0644w3.i("provideRotateItem: newDegree = ", i10), new Object[0]);
        this.f14996a.setCurrentOrientation(i10);
        if (!v.h0(this.mCurrentMode)) {
            this.f14994Y = i10;
            return;
        }
        if (this.f15001d0 != null) {
            this.f15002e0 = false;
        }
        ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
        ie();
        arbitraryRectLayout.f14970o = this.f15019q.a(i10);
        this.f14996a.s(this.f14994Y, i10);
        this.f14994Y = i10;
    }

    @Override // S3.j
    public final String r5() {
        int iOrdinal = this.f15008h0.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? "false" : "pause" : com.xiaomi.onetrack.util.a.f20365i;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        Log.d(this.TAG, "register: ", new Object[0]);
        super.register(fVar);
        ((S3.g) fVar).a(j.class, this);
    }

    public final void rf(boolean z4) {
        int childCount = this.f14996a.getChildCount();
        if (z4) {
            for (int i10 = 0; i10 < childCount - 1; i10++) {
                View childAt = this.f14996a.getChildAt(i10);
                childAt.setAlpha(1.0f);
                childAt.setVisibility(0);
            }
            return;
        }
        for (int i11 = 0; i11 < childCount - 1; i11++) {
            View childAt2 = this.f14996a.getChildAt(i11);
            childAt2.setAlpha(0.0f);
            childAt2.setVisibility(0);
        }
        IStateStyle iStateStyleState = Folme.useAt(this.b).state();
        AnimState animState = new AnimState("alpha");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        iStateStyleState.to(animState.add(viewProperty, 1.0d), new AnimConfig().setEase(18, 200.0f));
        Folme.useAt(this.f14996a.getChildAt(0), this.f14996a.getChildAt(2), this.f14996a.getChildAt(3), this.f14996a.getChildAt(4)).state().to(K2.j.k("alpha", viewProperty, 1.0d), new AnimConfig().setEase(6, 200.0f).setDelay(100L));
    }

    public final void sf() {
        Disposable disposable = this.f15011j;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f15011j.dispose();
        this.f15011j = null;
    }

    public final void ud() {
        boolean zU = C3290b.U();
        b.EnumC0212b enumC0212b = b.EnumC0212b.b;
        if (zU || !v.O(this.mCurrentMode)) {
            pg(enumC0212b);
        } else {
            ai(enumC0212b, getResources().getDimensionPixelSize(R.dimen.dsf));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        Log.d(this.TAG, "unRegister: ", new Object[0]);
        super.unRegister(fVar);
        ((S3.g) fVar).b(j.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        if (v.h0(this.mCurrentMode)) {
            Gd();
            if (this.f15012j0 == 0) {
                Zc();
            }
        }
    }

    @Override // S3.j
    public final void wf(boolean z4) {
        c cVar = this.f15008h0;
        c cVar2 = c.b;
        if (cVar != cVar2 && this.f14992V) {
            ke(false, !z4);
        }
        Cf(false);
        f14991k0[0] = 8;
        c cVar3 = this.f15008h0;
        boolean z7 = cVar3 == cVar2 || cVar3 == c.f15030c;
        if (z4) {
            InterfaceC1065d0.impl().ifPresent(new C0697j0(z7, 1));
        } else {
            g.a.f8386a.d(S3.i.class).ifPresent(new W(z7, 2));
        }
    }

    public final void yh(boolean z4) {
        if (this.f15015m.isAnimating() || this.f14996a.f14973r) {
            return;
        }
        this.f15015m.setAnimation(this.f14993W ? R.raw.video_prompter_zoom_out : R.raw.video_prompter_zoom_in);
        this.f15015m.playAnimation();
        this.f14996a.t();
        this.f14996a.setAnimating(true);
        if (z4) {
            rf(false);
            ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
            a aVar = new a();
            arbitraryRectLayout.getClass();
            AnimState animState = new AnimState("zoomOut");
            int i10 = arbitraryRectLayout.f14968m;
            int i11 = arbitraryRectLayout.f14969n;
            if (arbitraryRectLayout.n()) {
                arbitraryRectLayout.f14968m = Math.min(i10, arbitraryRectLayout.f14970o.height());
                arbitraryRectLayout.f14969n = Math.min(i11, arbitraryRectLayout.f14970o.width());
            } else {
                arbitraryRectLayout.f14968m = Math.min(i10, arbitraryRectLayout.f14970o.width());
                arbitraryRectLayout.f14969n = Math.min(i11, arbitraryRectLayout.f14970o.height());
            }
            animState.add(ViewProperty.WIDTH, arbitraryRectLayout.f14968m).add(ViewProperty.HEIGHT, arbitraryRectLayout.f14969n);
            Log.d("ArbitraryRectLayout", "zoomOutLayout: mZoomOutTargetWidth = " + arbitraryRectLayout.f14968m + ", mZoomOutTargetHeight = " + arbitraryRectLayout.f14969n, new Object[0]);
            if (arbitraryRectLayout.n()) {
                arbitraryRectLayout.v(animState, arbitraryRectLayout.f14969n, arbitraryRectLayout.f14968m);
            } else {
                arbitraryRectLayout.v(animState, arbitraryRectLayout.f14968m, arbitraryRectLayout.f14969n);
            }
            arbitraryRectLayout.q(0L);
            arbitraryRectLayout.f14959a.addListeners(arbitraryRectLayout.f14958W, aVar);
            Folme.useAt(arbitraryRectLayout).state().to(animState, arbitraryRectLayout.f14959a);
            LottieAnimationView lottieAnimationView = this.f15015m;
            lottieAnimationView.setContentDescription(lottieAnimationView.getContext().getString(R.string.gw2));
            G4.a.g("prompter_expand");
        } else {
            if (this.f14992V) {
                ke(false, true);
            }
            int childCount = this.f14996a.getChildCount();
            for (int i12 = 0; i12 < childCount - 1; i12++) {
                View childAt = this.f14996a.getChildAt(i12);
                if (childAt instanceof ScrollView) {
                    Folme.useAt(childAt).state().to(new AnimState("alpha").add(ViewProperty.ALPHA, 0.0d), new AnimConfig().setEase(18, 200.0f).addListeners(new E2.i((ScrollView) childAt)));
                } else {
                    childAt.setVisibility(4);
                }
            }
            this.f14996a.B();
            LottieAnimationView lottieAnimationView2 = this.f15015m;
            lottieAnimationView2.setContentDescription(lottieAnimationView2.getContext().getString(R.string.gvz));
            G4.a.g("prompter_shrink");
        }
        this.f14993W = !this.f14993W;
    }

    @Override // S3.j
    public final void z7(int i10) {
        this.f15012j0 = i10 | this.f15012j0;
        if (this.f15026y) {
            wf(true);
        }
        ArbitraryRectLayout arbitraryRectLayout = this.f14996a;
        if (arbitraryRectLayout != null && arbitraryRectLayout.getVisibility() != 8) {
            this.f14996a.x(getDegree(), null, false);
        }
        mf();
    }
}
