package com.android.camera.features.mode.polaroid.ui;

import A.C0589l2;
import A.S;
import F1.A;
import F1.s;
import Q1.d;
import Q1.e;
import S3.a;
import Xb.C1116f;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0015J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0003J\b\u0010\u0010\u001a\u00020\tH\u0014J\b\u0010\u0011\u001a\u00020\tH\u0014J\b\u0010\u0012\u001a\u00020\tH\u0014J\b\u0010\u0013\u001a\u00020\tH\u0014J\b\u0010\u0014\u001a\u00020\tH\u0014J\b\u0010\u0015\u001a\u00020\tH\u0016J \u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/android/camera/features/mode/polaroid/ui/ActivityInstantPhoto;", "Lmiuix/appcompat/app/AppCompatActivity;", "Lcom/android/camera/fold/FoldState$OnFoldStateChangeListener;", "Lcom/android/camera/protocol/BaseProtocol;", "<init>", "()V", "mSensorStateManager", "Lcom/android/camera/SensorStateManager;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "initialHingeSensor", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onBackPressed", "onFoldStateChange", "state", "", "preState", "baseStateChange", "", "registerProtocol", "unRegisterProtocol", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActivityInstantPhoto extends AppCompatActivity implements d.InterfaceC0089d, a {
    public SensorStateManager e;

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.review_page);
        if (fragmentFindFragmentById == null) {
            super.onBackPressed();
        } else if (fragmentFindFragmentById instanceof FragmentPolaroidReview) {
            ((FragmentPolaroidReview) fragmentFindFragmentById).onBackEvent(1);
        }
        LogU.i("ActivityInstantPhoto", "onBackPressed");
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        l.f(newConfig, "newConfig");
        Log.d("ActivityInstantPhoto", "onConfigurationChanged", new Object[0]);
        super.onConfigurationChanged(newConfig);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"WrongConstant"})
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("ActivityInstantPhoto", "onCreate", new Object[0]);
        registerProtocol();
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        if (C1116f.n(getIntent())) {
            Log.d("ActivityInstantPhoto", "onCreate: showWhenLock", new Object[0]);
            setShowWhenLocked(true);
        }
        setContentView(R.layout.e6r);
        FragmentPolaroidReview fragmentPolaroidReview = new FragmentPolaroidReview();
        getSupportFragmentManager().beginTransaction().replace(R.id.review_page, fragmentPolaroidReview, fragmentPolaroidReview.getFragmentTag()).commitAllowingStateLoss();
        overridePendingTransition(R.anim.ap, 0);
        SensorStateManager sensorStateManager = new SensorStateManager(this);
        this.e = sensorStateManager;
        Looper mainLooper = getMainLooper();
        String str = C3594c.f29858a;
        sensorStateManager.c(mainLooper);
        SensorStateManager sensorStateManager2 = this.e;
        if (sensorStateManager2 == null) {
            l.n("mSensorStateManager");
            throw null;
        }
        sensorStateManager2.k(true);
        SensorStateManager sensorStateManager3 = this.e;
        if (sensorStateManager3 == null) {
            l.n("mSensorStateManager");
            throw null;
        }
        G1.a aVar = new G1.a(this);
        synchronized (sensorStateManager3) {
            sensorStateManager3.f12687e0.add(aVar);
        }
        ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
        imagePrinterManger.getClass();
        getLifecycle().addObserver(imagePrinterManger);
        x.a(this);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        overridePendingTransition(0, R.anim.aq);
        SensorStateManager sensorStateManager = this.e;
        if (sensorStateManager == null) {
            l.n("mSensorStateManager");
            throw null;
        }
        sensorStateManager.e();
        unRegisterProtocol();
        super.onDestroy();
        Log.d("ActivityInstantPhoto", "onDestroy", new Object[0]);
    }

    @Override // Q1.d.InterfaceC0089d
    public final void onFoldStateChange(int state, int preState, boolean baseStateChange) {
        Log.d("ActivityInstantPhoto", S.j(C0589l2.b(state, preState, "onFoldStateChange(): state = ", " preState = ", " baseStateChange = "), baseStateChange, " "), new Object[0]);
        if (state == 0 && preState != -1 && !baseStateChange) {
            setShowWhenLocked(false);
            finishAffinity();
        } else if (s.a() && preState == 1 && state == 2 && !baseStateChange) {
            ((A) Z.a.d().a(A.class)).b = true;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        Log.d("ActivityInstantPhoto", "onPause", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        Log.d("ActivityInstantPhoto", "onResume", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        Log.d("ActivityInstantPhoto", "onStart", new Object[0]);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        Log.d("ActivityInstantPhoto", "onStop", new Object[0]);
    }

    @Override // S3.a
    public final void registerProtocol() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            e.c().f7980a.c(this);
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            e.c().f7980a.d(this);
        }
    }
}
