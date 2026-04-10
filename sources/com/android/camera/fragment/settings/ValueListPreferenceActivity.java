package com.android.camera.fragment.settings;

import android.R;
import android.content.Intent;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.log.Log;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.m;
import r5.c;

/* JADX INFO: loaded from: classes2.dex */
public class ValueListPreferenceActivity extends PreferenceExtraActivity {
    @Override // com.android.camera.fragment.settings.BasePreferenceActivity
    public final void Ki() {
        if (c.f(this)) {
            String stringExtra = getIntent().getStringExtra("value_list_data");
            if (stringExtra == null) {
                try {
                    Intent intent = getIntent();
                    Log.d("ValueListPreferenceActivity", "assertValueListDataKeyNotNull: calling pkgName: " + getCallingPackage(), new Object[0]);
                    Log.d("ValueListPreferenceActivity", "assertValueListDataKeyNotNull: referrer: %s, referrerName: %s", (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER"), intent.getStringExtra("android.intent.extra.REFERRER_NAME"));
                } catch (BadParcelableException unused) {
                    Log.w("ValueListPreferenceActivity", "Cannot read referrer from intent; intent extras contain unknown custom Parcelable objects", new Object[0]);
                }
                Log.w("ValueListPreferenceActivity", "assertValueListDataKeyNotNull: valueListDataKey is null, finish", new Object[0]);
                finish();
                return;
            }
            this.f14550f = getIntent().getIntExtra("from_where", 0);
            String strJi = Ji();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            ValueListPreferenceFragment valueListPreferenceFragment = new ValueListPreferenceFragment();
            Bundle bundle = new Bundle();
            bundle.putString("value_list_data", stringExtra);
            valueListPreferenceFragment.setArguments(bundle);
            this.e = valueListPreferenceFragment;
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.content, this.e, strJi);
            fragmentTransactionBeginTransaction.commit();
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
}
