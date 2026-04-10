package com.xiaomi.camera.videocast;

import A.RunnableC0532a0;
import Ib.g;
import Ib.i;
import Xb.p;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.android.camera.R;
import com.google.android.material.search.k;
import com.xiaomi.camera.videocast.VideoCastService;
import dc.RunnableC2236a;
import j6.C2796a;
import java.util.LinkedHashMap;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes5.dex */
public class AuthoriseActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f18584j = 0;
    public AlertDialog e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f18587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f18588i = new b(Looper.getMainLooper());

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES".equals(intent == null ? null : intent.getAction())) {
                AuthoriseActivity authoriseActivity = AuthoriseActivity.this;
                AlertDialog alertDialog = authoriseActivity.e;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                if (authoriseActivity.isFinishing()) {
                    return;
                }
                authoriseActivity.finish();
            }
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            VideoCastService.e eVar = VideoCastService.e.b;
            int i10 = AuthoriseActivity.f18584j;
            AuthoriseActivity.this.Ji(eVar);
        }
    }

    public final void Ji(VideoCastService.e eVar) {
        if (!isFinishing()) {
            finish();
        }
        if (this.f18585f) {
            return;
        }
        if (eVar != VideoCastService.e.f18606c) {
            i iVar = new i();
            iVar.f3746a = "key_video_cast";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("reject", "attr_vic_authorisation_state");
            iVar.d();
        } else {
            i iVar2 = new i();
            iVar2.f3746a = "key_video_cast";
            g gVar2 = new g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            iVar2.c("accept", "attr_vic_authorisation_state");
            iVar2.d();
        }
        Log.println(3, VideoCastService.f18592l, "authorisation result supplied: " + eVar.toString());
        Object obj = VideoCastService.f18593m;
        synchronized (obj) {
            VideoCastService.f18594n = eVar;
            obj.notifyAll();
        }
        this.f18585f = true;
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z4;
        super.onCreate(bundle);
        synchronized (VideoCastService.f18593m) {
            z4 = VideoCastService.f18594n == VideoCastService.e.f18605a;
        }
        this.f18586g = z4;
        if (z4) {
            AlertDialog alertDialog = this.e;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.e = null;
            }
            this.e = p.c(this, getString(R.string.gl0), getString(R.string.guo, new Object[]{getIntent().getStringExtra("device_name")}), getString(R.string.ffm), new RunnableC0532a0(this, 25), null, null, getString(R.string.fft), new k(this, 9), null, false, new RunnableC2236a(this, 0));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        a aVar = this.f18587h;
        if (aVar != null) {
            unregisterReceiver(aVar);
            this.f18587h = null;
        }
        b bVar = this.f18588i;
        bVar.removeMessages(0);
        if (isFinishing()) {
            Ji(VideoCastService.e.b);
        } else {
            bVar.sendEmptyMessageDelayed(0, 500L);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f18587h == null) {
            this.f18587h = new a();
            registerReceiver(this.f18587h, new IntentFilter("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES"), C2796a.d());
        }
        this.f18585f = false;
        b bVar = this.f18588i;
        bVar.removeMessages(0);
        if (this.f18586g) {
            return;
        }
        bVar.sendEmptyMessageDelayed(0, 500L);
    }
}
