package com.android.camera;

import A.B;
import A.C0565g3;
import A.C0597n0;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.PowerManager;
import com.android.camera.log.Log;
import j6.C2802g;
import java.lang.ref.WeakReference;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class LaunchCameraBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12147a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Stack<WeakReference<Activity>> stack = u9.a.f28769a;
        Stack stack2 = new Stack();
        stack2.addAll(u9.a.f28769a);
        stack2.stream().map(new C0597n0(1)).filter(new C0565g3(0)).forEach(new B(2));
        Log.d("LaunchCameraBroadcastReceiver", "Launch Camera Start", new Object[0]);
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (!powerManager.isInteractive()) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(268435466, "bright");
            wakeLockNewWakeLock.acquire();
            wakeLockNewWakeLock.release();
        }
        Intent intent2 = new Intent();
        if (C2802g.d()) {
            intent2.putExtra("ShowCameraWhenLocked", true);
            intent2.putExtra("StartActivityWhenLocked", true);
        }
        intent2.setComponent(new ComponentName(context.getApplicationContext(), (Class<?>) Camera.class));
        intent2.setAction(intent.getAction());
        intent2.putExtra("com.android.systemui.camera_launch_source", intent.getStringExtra("com.android.systemui.camera_launch_source"));
        String stringExtra = intent.getStringExtra("android.intent.extra.CAMERA_MODE");
        if (stringExtra != null) {
            intent2.putExtra("android.intent.extra.CAMERA_MODE", stringExtra);
        }
        intent2.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://com.android.camera"));
        intent2.setFlags(337641472);
        Log.d("LaunchCameraBroadcastReceiver", "Launch Camera action " + intent2, new Object[0]);
        context.startActivity(intent2);
        Log.d("LaunchCameraBroadcastReceiver", "Launch Camera End", new Object[0]);
    }
}
