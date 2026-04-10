package com.android.camera.fragment.settings;

import A.C0589l2;
import N3.a;
import N3.b;
import Q1.d;
import Q1.e;
import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.Camera;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.m;
import miuix.appcompat.app.x;
import r5.c;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePreferenceActivity extends AppCompatActivity implements a, d.InterfaceC0089d, S3.a {
    public BasePreferenceFragment e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f14551g;

    @Override // N3.a
    public final a G6(b bVar) {
        this.f14551g = bVar;
        return this;
    }

    public abstract String Ji();

    public void Ki() {
        Fragment fragment;
        if (c.f(this)) {
            this.f14550f = getIntent().getIntExtra("from_where", 0);
            String strJi = Ji();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(strJi);
            if (fragmentFindFragmentByTag == null) {
                try {
                    fragment = (Fragment) Class.forName(strJi).newInstance();
                } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                    CameraPreferenceFragment cameraPreferenceFragment = new CameraPreferenceFragment();
                    Log.e("BasePreferenceActivity", "init fail:" + e.getMessage(), new Object[0]);
                    fragment = cameraPreferenceFragment;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.content, fragment, strJi);
                fragmentTransactionBeginTransaction.commit();
                this.e = (BasePreferenceFragment) fragment;
            } else if (this.e == null) {
                this.e = (BasePreferenceFragment) fragmentFindFragmentByTag;
            }
            m mVar = this.b;
            if (mVar.getActionBar() != null) {
                mVar.getActionBar().setTitle(this.e.mf());
                ActionBar actionBar = this.b.getActionBar();
                if (actionBar != null) {
                    actionBar.k(new SettingsActionBarStrategy(this.f14550f));
                }
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        BasePreferenceFragment basePreferenceFragment = this.e;
        if (basePreferenceFragment != null) {
            LogU.i("BasePreferenceActivity", "onBackPressed: ".concat(basePreferenceFragment.getClass().getName()));
            this.e.getClass();
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        registerProtocol();
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        super.onCreate(bundle);
        q3.b bVarJ = q3.b.j();
        bVarJ.b = q3.b.h(this);
        bVarJ.i();
        Ki();
        x.a(this);
        getWindow().setNavigationBarColor(0);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unRegisterProtocol();
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            Q1.a.a(this, true);
        }
    }

    @Override // Q1.d.InterfaceC0089d
    public final void onFoldStateChange(int i10, int i11, boolean z4) {
        StringBuilder sbB = C0589l2.b(i10, i11, "onFoldStateChange(): state = ", " preState = ", " baseStateChange = ");
        sbB.append(z4);
        Log.d("BasePreferenceActivity", sbB.toString(), new Object[0]);
        if (i10 != 0 || i11 == -1 || z4) {
            return;
        }
        setShowWhenLocked(false);
        finishAffinity();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 == 80) {
            finish();
            return true;
        }
        if (i10 == 313) {
            boolean zEquals = "quick_recording".equals(o.c());
            Log.d("BasePreferenceActivity", "onKeyUp: mFromWhere = " + this.f14550f + ", needVideo = " + zEquals, new Object[0]);
            if (this.f14550f != 0 && zEquals) {
                Intent intent = new Intent(this, (Class<?>) Camera.class);
                Z.a.f().Y(162);
                intent.putExtra("quick_video_handle_key", true);
                intent.addFlags(335544320);
                startActivity(intent);
                return true;
            }
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        b bVar = this.f14551g;
        if (bVar == null || !bVar.r9()) {
            return;
        }
        this.f14551g.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        BasePreferenceFragment basePreferenceFragment = this.e;
        if (basePreferenceFragment != null) {
            basePreferenceFragment.Fh(basePreferenceFragment.f14557w, basePreferenceFragment.f14556u);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            e.c().f7980a.c(this);
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i10) {
        Q1.a.a(this, i10 == Q1.a.f7969a);
        super.setRequestedOrientation(i10);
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
