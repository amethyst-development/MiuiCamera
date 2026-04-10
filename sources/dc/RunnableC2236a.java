package dc;

import F3.r;
import Ih.k;
import V3.X;
import Zh.h;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.work.WorkRequest;
import com.android.camera.ActivityBase;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.J;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.videocast.AuthoriseActivity;
import com.xiaomi.camera.videocast.VideoCastService;
import com.xiaomi.microfilm.dualcam.mode.d;
import g3.C2626b;
import j6.C2796a;
import java.util.ArrayList;
import miuix.appcompat.app.GroupButtonsPanel;
import miuix.appcompat.internal.app.widget.ActionBarView;
import miuix.appcompat.internal.app.widget.b;
import miuix.popupwidget.internal.widget.ArrowPopupView;
import ob.C3107a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s3.C3308d;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import y9.C3706c;

/* JADX INFO: renamed from: dc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class RunnableC2236a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21516a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC2236a(Object obj, int i10) {
        this.f21516a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11 = 0;
        switch (this.f21516a) {
            case 0:
                int i12 = AuthoriseActivity.f18584j;
                ((AuthoriseActivity) this.b).Ji(VideoCastService.e.b);
                return;
            case 1:
                C2626b c2626b = (C2626b) this.b;
                c2626b.getClass();
                Log.d("HandleDetectorImpl", "registerReceiver", new Object[0]);
                ActivityBase activityBase = c2626b.f22201f;
                if (c2626b.e) {
                    return;
                }
                activityBase.registerReceiver(c2626b.f22203h, c2626b.f22202g, C2796a.d());
                c2626b.e = true;
                return;
            case 2:
                ((View) this.b).sendAccessibilityEvent(128);
                return;
            case 3:
                int i13 = GroupButtonsPanel.f24603j;
                GroupButtonsPanel groupButtonsPanel = (GroupButtonsPanel) this.b;
                groupButtonsPanel.getClass();
                WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(groupButtonsPanel);
                if (rootWindowInsets != null && k.k(groupButtonsPanel)) {
                    i11 = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
                }
                h.f(groupButtonsPanel.e + i11, groupButtonsPanel);
                return;
            case 4:
                int i14 = ActionBarView.f24997b2;
                ActionBarView actionBarView = (ActionBarView) this.b;
                int i15 = actionBarView.f25238r;
                b.C0345b c0345b = actionBarView.f25034S1;
                b.C0345b c0345b2 = actionBarView.f25032R1;
                if (i15 == 0) {
                    c0345b2.g(1.0f, 0, true);
                    c0345b.g(0.0f, 0, true);
                    return;
                } else {
                    if (i15 == 1) {
                        c0345b2.g(0.0f, 20, true);
                        c0345b.g(1.0f, 0, true);
                        return;
                    }
                    return;
                }
            case 5:
                C3107a c3107a = (C3107a) this.b;
                c3107a.f27161c.onChannelClose(c3107a.e);
                return;
            case 6:
                C3308d c3308d = (C3308d) this.b;
                c3308d.getClass();
                Log.d("BaseModuleCameraManager", "isAFSaliencyCheck, focusPointAfter", new Object[0]);
                r rVar = c3308d.f28168G;
                if (rVar != null) {
                    rVar.i();
                    return;
                }
                return;
            case 7:
                int i16 = ArrowPopupView.f26125s0;
                ((ArrowPopupView) this.b).a();
                return;
            case 8:
                ArrayList<String> arrayList = CameraPreferenceFragment.f14574c0;
                CameraPreferenceFragment cameraPreferenceFragment = (CameraPreferenceFragment) this.b;
                cameraPreferenceFragment.getClass();
                LogU.i("CameraPreferenceFragment", "onClick PermissionNotAskDialog allow");
                cameraPreferenceFragment.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + cameraPreferenceFragment.getActivity().getPackageName())));
                cameraPreferenceFragment.f14555Y = true;
                cameraPreferenceFragment.ri();
                return;
            case 9:
                ((J) this.b).getCameraManager().N().d(false);
                X.impl().ifPresent(new d(16));
                return;
            default:
                C3706c c3706c = (C3706c) this.b;
                IjkMediaPlayer ijkMediaPlayer = c3706c.f30328f;
                if (ijkMediaPlayer != null && ijkMediaPlayer.isPlaying()) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("method", "get_remote_recoding_state");
                        jSONObject.put("params", new JSONArray());
                        jSONObject.put("version", "1.0");
                        synchronized (c3706c) {
                            i10 = c3706c.f30315p + 1;
                            c3706c.f30315p = i10;
                        }
                        jSONObject.put(TtmlNode.ATTR_ID, i10);
                        c3706c.h(jSONObject.toString());
                    } catch (JSONException e) {
                        Log.d(c3706c.f30313n, "notifyGetRemoteRecodingState", e);
                    }
                }
                c3706c.f30316q.postDelayed(c3706c.f30320u, WorkRequest.MIN_BACKOFF_MILLIS);
                return;
        }
    }
}
