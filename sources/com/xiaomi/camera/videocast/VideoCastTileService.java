package com.xiaomi.camera.videocast;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.util.Log;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.videocast.VideoCastService;
import dc.b;
import tb.C3377a;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"StaticFieldLeak"})
public class VideoCastTileService extends TileService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18613a = C3377a.a("VideoCastTileService");
    public static VideoCastTileService b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = VideoCastTileService.f18613a;
            VideoCastTileService.this.a();
        }
    }

    public static void c() {
        VideoCastTileService videoCastTileService = b;
        if (videoCastTileService != null) {
            videoCastTileService.b();
        }
    }

    public final void a() {
        Intent intent = new Intent();
        intent.setClass(this, DiagnoseActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(8388608);
        intent.addFlags(1073741824);
        intent.putExtra("ShowCameraWhenLocked", true);
        intent.putExtra("StartActivityWhenLocked", true);
        startActivityAndCollapse(PendingIntent.getActivity(this, 1, intent, 67108864));
    }

    public final void b() {
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            boolean z4 = VideoCastService.c(this) != VideoCastService.i.f18611a;
            Log.println(4, f18613a, "update: isRunning = " + z4);
            qsTile.setLabel(getResources().getString(R.string.gus));
            qsTile.setContentDescription(getResources().getString(R.string.gus));
            qsTile.setIcon(Icon.createWithResource(this, R.drawable.ic_remote_camera_control_mm));
            qsTile.setState(z4 ? 2 : 1);
            qsTile.updateTile();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        String str = "onClick: isSecure() = " + super.isSecure();
        String str2 = f18613a;
        Log.println(4, str2, str);
        Log.println(4, str2, "onClick: isLocked() = " + super.isLocked());
        if (!b.a()) {
            Log.println(3, str2, "onClick: video cast not supported");
            return;
        }
        VideoCastService.i iVarC = VideoCastService.c(this);
        if (iVarC == VideoCastService.i.b || iVarC == VideoCastService.i.d) {
            Log.println(3, str2, "onClick: click is disallowed while service is starting or stopping");
            return;
        }
        if (iVarC == VideoCastService.i.f18612c) {
            Log.println(4, str2, "onClick: switch off");
            Intent intent = new Intent(this, (Class<?>) VideoCastService.class);
            intent.setAction("com.xiaomi.camera.videocast.action.STOP_ADVERTISING");
            intent.putExtra("args", (Bundle) null);
            startForegroundService(intent);
            return;
        }
        if (pb.b.d(this) && pb.b.b()) {
            Log.println(4, str2, "onClick: switch on");
            Intent intent2 = new Intent(this, (Class<?>) VideoCastService.class);
            intent2.setAction("com.xiaomi.camera.videocast.action.START_ADVERTISING");
            intent2.putExtra("args", (Bundle) null);
            startForegroundService(intent2);
            return;
        }
        if (!isLocked()) {
            Log.println(3, str2, "onClick: showDiagnoseDialog");
            a();
        } else if (isSecure()) {
            Log.println(3, str2, "onClick: showDiagnoseActivity");
            a();
        } else {
            Log.println(3, str2, "onClick: showDiagnoseDialog");
            unlockAndRun(new a());
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.println(4, f18613a, "onCreate");
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Log.println(4, f18613a, "onDestroy");
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        Log.println(4, f18613a, "onStartListening");
        b = this;
        b();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStopListening() {
        super.onStopListening();
        Log.println(4, f18613a, "onStopListening");
        if (b == this) {
            b = null;
        }
    }

    @Override // android.service.quicksettings.TileService
    @JacocoForceIgnore
    public final void onTileAdded() {
        super.onTileAdded();
        Log.println(4, f18613a, "onTileAdded");
        b();
    }

    @Override // android.service.quicksettings.TileService
    @JacocoForceIgnore
    public final void onTileRemoved() {
        super.onTileRemoved();
        Log.println(4, f18613a, "onTileRemoved");
    }
}
