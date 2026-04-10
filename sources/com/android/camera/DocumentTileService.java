package com.android.camera;

import Wb.f;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"StaticFieldLeak"})
public class DocumentTileService extends TileService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static DocumentTileService f12146a;

    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode", type = 0)
    public static void a() {
        DocumentTileService documentTileService;
        Tile qsTile;
        if (f.a("ro.miui.region").equals("ID")) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.l0() || (documentTileService = f12146a) == null || (qsTile = documentTileService.getQsTile()) == null) {
                return;
            }
            qsTile.setLabel(documentTileService.getResources().getString(R.string.fgf));
            qsTile.setContentDescription(documentTileService.getResources().getString(R.string.fgf));
            qsTile.setIcon(Icon.createWithResource(documentTileService, R.drawable.ic_document_control));
            qsTile.setState(2);
            qsTile.updateTile();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        Intent intent = new Intent();
        intent.setClass(this, Camera.class);
        intent.addFlags(268435456);
        intent.putExtra("android.intent.extra.CAMERA_MODE", "DOC");
        intent.setAction("com.android.systemui.action.SYSTEM_UI");
        startActivityAndCollapse(PendingIntent.getActivity(this, 0, intent, 67108864));
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.i("DocumentTileService", "onCreate", new Object[0]);
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Log.i("DocumentTileService", "onDestroy", new Object[0]);
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        Log.i("DocumentTileService", "onStartListening", new Object[0]);
        f12146a = this;
        a();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStopListening() {
        super.onStopListening();
        Log.i("DocumentTileService", "onStopListening", new Object[0]);
        if (f12146a == this) {
            f12146a = null;
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileAdded() {
        super.onTileAdded();
        Log.i("DocumentTileService", "onTileAdded", new Object[0]);
        a();
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileRemoved() {
        super.onTileRemoved();
        Log.i("DocumentTileService", "onTileRemoved", new Object[0]);
        a();
    }
}
