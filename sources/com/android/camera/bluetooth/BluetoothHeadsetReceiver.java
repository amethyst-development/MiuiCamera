package com.android.camera.bluetooth;

import A.N3;
import U.a;
import Wb.f;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import androidx.annotation.NonNull;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.log.Log;
import com.android.camera.module.C1540c;
import com.android.camera.module.L;
import com.xiaomi.camera.basic.Global;
import j4.C2792a;
import j6.C2796a;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothHeadsetReceiver extends BroadcastReceiver implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12776a;

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
        Log.d("BluetoothHeadsetReceive", "onPause: ", new Object[0]);
        this.f12776a = true;
        Application application = Global.getApplication();
        if (application == null || BluetoothAdapter.getDefaultAdapter() == null) {
            Log.d("BluetoothHeadsetReceive", "Bluetooth is not supported", new Object[0]);
        } else {
            Log.d("BluetoothHeadsetReceive", "unregisterBluetoothHeadsetReceiver: ", new Object[0]);
            application.unregisterReceiver(this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
            intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
            throw null;
        }
        if ("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED".equals(action)) {
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 10);
            if (intExtra == 10) {
                a.a(L.f15593a);
                return;
            }
            if (intExtra != 12) {
                return;
            }
            if (!this.f12776a) {
                C1540c.b();
            }
            N3.a();
            C1540c.a();
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.h0();
            if (!f.c("support_bluetooth_mic", false)) {
                Log.d("BluetoothScoManager", "(stopBluetoothSco)not supported bluetooth headset mic!", new Object[0]);
                return;
            }
            AudioManager audioManagerA = C2792a.a();
            if (audioManagerA.isBluetoothScoAvailableOffCall()) {
                audioManagerA.stopBluetoothSco();
                audioManagerA.setMode(0);
                Log.d("AudioManagerProxy", "stopBluetoothSco", new Object[0]);
            }
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
        Log.d("BluetoothHeadsetReceive", "onResume: ", new Object[0]);
        this.f12776a = false;
        Application application = Global.getApplication();
        if (application == null || BluetoothAdapter.getDefaultAdapter() == null) {
            Log.d("BluetoothHeadsetReceive", "Bluetooth is not supported", new Object[0]);
            return;
        }
        Log.d("BluetoothHeadsetReceive", "registerBluetoothHeadsetReceiver: ", new Object[0]);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        application.registerReceiver(this, intentFilter, C2796a.d());
    }
}
