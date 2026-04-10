package com.android.camera.fragment.presentation;

import A.O;
import A.W;
import L0.C0926s;
import Xb.u;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.KeyguardManager;
import android.app.KeyguardManager$KeyguardLockedStateListener;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.base.activity.BaseActivity;
import com.android.camera.data.data.j;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import j6.C2799d;
import j6.C2802g;
import java.lang.ref.WeakReference;
import miuix.appcompat.app.x;
import r5.c;
import s0.C3290b;
import u9.a;

/* JADX INFO: loaded from: classes2.dex */
public class MainScreenSelfieActivity extends BaseActivity implements KeyguardManager$KeyguardLockedStateListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f14525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f14526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f14527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f14528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public KeyguardManager f14529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PowerManager f14530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14531q;

    @Override // com.android.camera.base.activity.BaseActivity
    @NonNull
    public final String Li() {
        return "MainScreenSelfieActivity";
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Log.d("MainScreenSelfieActivity", "onBackPressed", new Object[0]);
        if (j.I()) {
            Log.d("MainScreenSelfieActivity", "onBackPressed esp display on return", new Object[0]);
            return;
        }
        this.f14531q = true;
        DualScreenManager.b bVar = DualScreenManager.e;
        bVar.a();
        bVar.a();
        DualScreenManager.i(DualScreenManager.d(this) ? C2799d.a() : 0);
        super.onBackPressed();
    }

    @Override // com.android.camera.base.activity.BaseActivity, miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"InvalidWakeLockTag"})
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DualScreenManager.b bVar = DualScreenManager.e;
        bVar.a();
        if (DualScreenManager.d(this)) {
            getWindow().addFlags(128);
        }
        setContentView(R.layout.e6t);
        if (c.f(this)) {
            bVar.a();
            if (!DualScreenManager.d(this)) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById(R.id.root_view).getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new FrameLayout.LayoutParams(-1, -1);
                }
                layoutParams.leftMargin = C3290b.y() == null ? getResources().getDimensionPixelOffset(R.dimen.dfb) : C3290b.y().right;
            }
            MainScreenSelfieFragment mainScreenSelfieFragment = new MainScreenSelfieFragment();
            mainScreenSelfieFragment.setRegisterAuto(true);
            u.b(getSupportFragmentManager(), R.id.main_screen_selfie_layout, mainScreenSelfieFragment, mainScreenSelfieFragment.getFragmentTag());
            if (!getIntent().getBooleanExtra("isLaunchFromThirdApp", false)) {
                MainScreenSlideFragment mainScreenSlideFragment = new MainScreenSlideFragment();
                mainScreenSlideFragment.setRegisterAuto(true);
                u.b(getSupportFragmentManager(), R.id.main_slide_layout, mainScreenSlideFragment, mainScreenSlideFragment.getFragmentTag());
            }
            x.a(this);
            getWindow().addFlags(134217728);
            a.f28770c.add(new WeakReference<>(this));
            this.f14530p = (PowerManager) getSystemService("power");
            bVar.a();
            if (DualScreenManager.d(this)) {
                KeyguardManager keyguardManager = (KeyguardManager) getSystemService(KeyguardManager.class);
                this.f14529o = keyguardManager;
                try {
                    keyguardManager.addKeyguardLockedStateListener(getMainExecutor(), this);
                } catch (Exception e) {
                    Log.d("MainScreenSelfieActivity", W.d(e, "the exception is : "), new Object[0]);
                }
            }
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        a.f28770c.removeIf(new C0926s(new Za.c(this, 3), 5));
        KeyguardManager keyguardManager = this.f14529o;
        if (keyguardManager != null) {
            try {
                keyguardManager.removeKeyguardLockedStateListener(this);
                this.f14529o = null;
            } catch (Exception e) {
                Log.d("MainScreenSelfieActivity", W.d(e, "the exception is : "), new Object[0]);
            }
        }
        DualScreenManager.e.a();
        if (DualScreenManager.d(this)) {
            getWindow().clearFlags(128);
        }
        super.onDestroy();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        Log.d("MainScreenSelfieActivity", "onKeyDown", new Object[0]);
        if (i10 == 4) {
            if (!getOnBackPressedDispatcher().getHasEnabledCallbacks()) {
                return super.onKeyDown(i10, keyEvent);
            }
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        if (GalleryContainerManager.d().f()) {
            return super.onKeyDown(i10, keyEvent);
        }
        WeakReference<Activity> weakReferenceB = a.b();
        return (weakReferenceB == null || weakReferenceB.get() == null) ? super.onKeyDown(i10, keyEvent) : weakReferenceB.get().onKeyDown(i10, keyEvent);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        Log.d("MainScreenSelfieActivity", "onKeyUp", new Object[0]);
        if (i10 == 4) {
            if (!getOnBackPressedDispatcher().getHasEnabledCallbacks()) {
                return super.onKeyUp(i10, keyEvent);
            }
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        if (GalleryContainerManager.d().f()) {
            return super.onKeyUp(i10, keyEvent);
        }
        WeakReference<Activity> weakReferenceB = a.b();
        return (weakReferenceB == null || weakReferenceB.get() == null) ? super.onKeyUp(i10, keyEvent) : weakReferenceB.get().onKeyUp(i10, keyEvent);
    }

    public final void onKeyguardLockedStateChanged(boolean z4) {
        Log.d("MainScreenSelfieActivity", O.b("the keyguardLockedStateChanged : ", z4), new Object[0]);
        if (z4 || this.f14525k) {
            return;
        }
        DualScreenManager.e.a();
        DualScreenManager.i(C2799d.a());
        finishAndRemoveTask();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        Log.d("MainScreenSelfieActivity", "onPause", new Object[0]);
        super.onPause();
        this.f14526l = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Log.d("MainScreenSelfieActivity", "onResume start", new Object[0]);
        super.onResume();
        this.f14531q = false;
        DualScreenManager.b bVar = DualScreenManager.e;
        bVar.a();
        if (DualScreenManager.d(this)) {
            getWindow().addFlags(128);
        }
        bVar.a();
        if (!DualScreenManager.d(this) || getIntent().getBooleanExtra("isOpenFromCamera", false)) {
            getIntent().removeExtra("isOpenFromCamera");
            Log.d("MainScreenSelfieActivity", "onResume from camera return", new Object[0]);
            return;
        }
        if (C2802g.d()) {
            bVar.a();
            if (DualScreenManager.d(this)) {
                Log.d("MainScreenSelfieActivity", "onResume lock screen return", new Object[0]);
                return;
            }
        }
        boolean z4 = this.f14526l && !this.f14527m;
        this.f14526l = false;
        this.f14527m = false;
        if (z4) {
            Log.d("MainScreenSelfieActivity", "onResume from pause return", new Object[0]);
            return;
        }
        Log.d("MainScreenSelfieActivity", "onResume start camera", new Object[0]);
        bVar.a();
        DualScreenManager.f(C2799d.a(), true);
        Log.d("MainScreenSelfieActivity", "onResume end", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        Log.d("MainScreenSelfieActivity", "onStart", new Object[0]);
        super.onStart();
        this.f14525k = true;
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        Log.d("MainScreenSelfieActivity", "onStop start", new Object[0]);
        super.onStop();
        this.f14527m = true;
        this.f14525k = false;
        boolean zD = C2802g.d();
        DualScreenManager.b bVar = DualScreenManager.e;
        if (zD) {
            bVar.a();
            if (DualScreenManager.d(this)) {
                Log.d("MainScreenSelfieActivity", "onStop lock screen return", new Object[0]);
                return;
            }
        }
        bVar.a();
        if (!DualScreenManager.d(this)) {
            bVar.a();
            if (!DualScreenManager.e()) {
                Log.d("MainScreenSelfieActivity", "onStop second screen off return", new Object[0]);
                return;
            }
        }
        if (j.I()) {
            Log.d("MainScreenSelfieActivity", "onStop esp display on return", new Object[0]);
            return;
        }
        if (this.f14528n) {
            Log.d("MainScreenSelfieActivity", "onStop from camera return", new Object[0]);
            return;
        }
        if (this.f14530p == null) {
            this.f14530p = (PowerManager) getSystemService("power");
        }
        bVar.a();
        if (DualScreenManager.d(this) && !this.f14530p.isInteractive()) {
            Log.d("MainScreenSelfieActivity", "onStop screen off return", new Object[0]);
            return;
        }
        bVar.a();
        if (DualScreenManager.d(this)) {
            getWindow().clearFlags(128);
        }
        if (this.f14531q) {
            Log.d("MainScreenSelfieActivity", "onStop back pressed return", new Object[0]);
            return;
        }
        Log.d("MainScreenSelfieActivity", "onStop stop camera", new Object[0]);
        bVar.a();
        bVar.a();
        DualScreenManager.i(DualScreenManager.d(this) ? C2799d.a() : 0);
        bVar.a();
        if (DualScreenManager.d(this)) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        WeakReference<Activity> weakReferenceB = a.b();
        if (weakReferenceB == null || weakReferenceB.get() == null) {
            return;
        }
        weakReferenceB.get().onUserInteraction();
    }
}
