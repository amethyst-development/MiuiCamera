package com.android.camera;

import A.C0576j;
import A.F;
import A.H2;
import A.I2;
import A.O;
import A.b4;
import V3.Z;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.preference.CheckBoxPreference;
import com.android.camera.data.data.m;
import com.android.camera.fragment.settings.BasePreferenceActivity;
import com.android.camera.fragment.settings.CameraAdvancePreferenceFragment;
import com.android.camera.fragment.settings.CameraCamcorderPreferenceFragment;
import com.android.camera.fragment.settings.CameraCapturePreferenceFragment;
import com.android.camera.fragment.settings.CameraCommonPreferenceFragment;
import com.android.camera.fragment.settings.CameraHandleFragment;
import com.android.camera.fragment.settings.CameraHandleRingFragment;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.MiThemeCompat;
import e0.q;
import g3.InterfaceC2629e;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import miuix.appcompat.app.ActionBar;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class CameraPreferenceActivity extends BasePreferenceActivity implements InterfaceC2629e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f12144i = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12145h = false;

    public static boolean Li(List list) {
        Iterator it = list.iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment instanceof CameraPreferenceFragment) {
                CameraPreferenceFragment cameraPreferenceFragment = (CameraPreferenceFragment) fragment;
                z4 = cameraPreferenceFragment.f14555Y || z4;
                cameraPreferenceFragment.Fh(cameraPreferenceFragment.f14557w, cameraPreferenceFragment.f14556u);
            }
        }
        return z4;
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceActivity
    public final String Ji() {
        return "";
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v18, resolved type: S */
    /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: F */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: F */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.camera.fragment.settings.BasePreferenceActivity
    public final void Ki() {
        Class cls;
        this.b.p(true);
        ActionBar actionBar = this.b.getActionBar();
        if (actionBar == null) {
            Log.w("CameraPreferenceActivity", "action bar is null", new Object[0]);
        } else {
            actionBar.setTitle(R.string.gb8);
            actionBar.n(this);
            actionBar.p();
            ArrayList<Pair> arrayList = new ArrayList();
            boolean zBooleanValue = ((Boolean) Z.impl().map(new C0576j(2)).orElse(Boolean.FALSE)).booleanValue();
            cls = CameraHandleFragment.class;
            if (MiThemeCompat.getImpl().getOperationCommon().supportHandleRing()) {
                arrayList.add(new Pair(Integer.valueOf(R.string.f6x), zBooleanValue ? CameraHandleFragment.class : CameraHandleRingFragment.class));
            } else if (zBooleanValue) {
                arrayList.add(new Pair(Integer.valueOf(R.string.gsr), cls));
            }
            arrayList.add(new Pair(Integer.valueOf(R.string.fy_), CameraCapturePreferenceFragment.class));
            arrayList.add(new Pair(Integer.valueOf(R.string.fys), CameraCamcorderPreferenceFragment.class));
            arrayList.add(new Pair(Integer.valueOf(R.string.gx2), CameraCommonPreferenceFragment.class));
            if (C2797b.f23006v) {
                arrayList.add(new Pair(Integer.valueOf(R.string.f7e), CameraAdvancePreferenceFragment.class));
            }
            for (Pair pair : arrayList) {
                Log.d("CameraPreferenceActivity", "initActionBar: pair is " + pair, new Object[0]);
                actionBar.b(new Bundle(), actionBar.newTab().setText(((Integer) pair.first).intValue()), (Class) pair.second, ((Integer) pair.first).toString());
            }
            actionBar.d(new I2(actionBar));
            String stringExtra = getIntent().getStringExtra("target_tag");
            if (!TextUtils.isEmpty(stringExtra)) {
                int i10 = 0;
                while (true) {
                    if (i10 >= actionBar.getTabCount()) {
                        break;
                    }
                    Fragment fragmentF = actionBar.f(i10);
                    if (fragmentF != null && stringExtra.equals(fragmentF.getClass().getName())) {
                        actionBar.selectTab(actionBar.getTabAt(i10));
                        break;
                    }
                    i10++;
                }
            }
        }
        this.f14550f = getIntent().getIntExtra("from_where", 0);
    }

    public final void Mi() {
        Log.d("CameraPreferenceActivity", "reInitCameraHandleFragment: E", new Object[0]);
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof CameraHandleFragment) {
                ((CameraHandleFragment) fragment).Yf();
            }
        }
        Log.d("CameraPreferenceActivity", "reInitCameraHandleFragment: X", new Object[0]);
    }

    public final void Ni() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof CameraPreferenceFragment) {
                ((CameraPreferenceFragment) fragment).Yf();
            }
        }
    }

    public final void Oi(boolean z4, boolean z7) {
        ActionBar actionBar = this.b.getActionBar();
        ActionBar.Tab tabAt = actionBar.getTabAt(0);
        boolean zSupportHandleRing = MiThemeCompat.getImpl().getOperationCommon().supportHandleRing();
        String strValueOf = String.valueOf(getText(zSupportHandleRing ? R.string.f6x : R.string.gsr));
        boolean zEquals = tabAt.getText().equals(strValueOf);
        if (z4) {
            if (!z7) {
                boolean z10 = C3593b.f29847h;
                C3593b.C0436b.f29857a.E();
            }
            if (!zEquals) {
                actionBar.c(strValueOf, actionBar.newTab().setText(strValueOf), new Bundle());
                return;
            } else if (zSupportHandleRing) {
                actionBar.i(strValueOf, CameraHandleFragment.class, new Bundle());
                return;
            } else {
                Mi();
                return;
            }
        }
        if (z4 || !zEquals) {
            return;
        }
        q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 229) {
            Z.a.f().Y(225);
        }
        if (((Boolean) Z.impl().map(new C0576j(2)).orElse(Boolean.FALSE)).booleanValue()) {
            Mi();
        } else if (zSupportHandleRing) {
            actionBar.i(strValueOf, CameraHandleRingFragment.class, new Bundle());
        } else {
            actionBar.h(tabAt);
        }
    }

    @Override // g3.InterfaceC2629e
    public final void W3(boolean z4) {
        Log.d("CameraPreferenceActivity", O.b("onCameraHandleStateChanged: ", z4), new Object[0]);
        Oi(z4, false);
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        Z.a.f().V();
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceActivity, miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("from_where", 0);
        if (intExtra == 179) {
            intExtra = 209;
        } else if (intExtra == 185) {
            intExtra = 210;
        } else if (intExtra == 189 || intExtra == 217 || intExtra == 207 || intExtra == 208 || intExtra == 212 || intExtra == 213) {
            intExtra = 211;
        }
        getIntent().putExtra("from_where", intExtra);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        if (m.b().isEmpty()) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.eoi, menu);
        return true;
    }

    @Override // android.app.Activity
    @JacocoForceIgnore
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_description) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f12145h = true;
        Ag.a.t(this, 160);
        LogU.i("CameraPreferenceActivity", "go to description");
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        Z.impl().ifPresent(new F(3));
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceActivity, android.app.Activity
    public final void onRestart() {
        super.onRestart();
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (this.f12145h) {
            this.f12145h = false;
            return;
        }
        if (!Li(fragments)) {
            Ni();
            return;
        }
        if (Z.a.f().f21567l.isEmpty()) {
            Log.d("CameraPreferenceActivity", "onRestart: global().isTimeOutEmpty, reInitActivity.", new Object[0]);
            Ni();
        }
        for (Fragment fragment : fragments) {
            if (fragment instanceof CameraPreferenceFragment) {
                if (fragment instanceof CameraCommonPreferenceFragment) {
                    CameraCommonPreferenceFragment cameraCommonPreferenceFragment = (CameraCommonPreferenceFragment) fragment;
                    cameraCommonPreferenceFragment.vi((CheckBoxPreference) cameraCommonPreferenceFragment.f14568f0);
                }
                ((CameraPreferenceFragment) fragment).f14555Y = false;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (C2797b.f23006v) {
            b4.c(this, R.string.f4x, true);
        }
        Oi(((Boolean) Z.impl().map(new C0576j(2)).orElse(Boolean.FALSE)).booleanValue(), true);
        Z.impl().ifPresent(new H2(this, 0));
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (getReferrer() == null || !TextUtils.equals(getReferrer().getHost(), getPackageName()) || this.f12145h || Li(fragments)) {
            return;
        }
        finish();
    }
}
