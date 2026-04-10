package A3;

import A.C0644w3;
import Nc.o;
import android.os.ParcelFileDescriptor;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsTextureView;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoTrack;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class I2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public XmsTimeline f495a;
    public XmsTextureView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public XmsVideoTrack f496c;
    public XmsAudioTrack d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<String> f497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VPItem f498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public G2 f499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ParcelFileDescriptor f501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f502k;

    public class a implements ExportCallback {
        public a() {
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        @JacocoForceIgnore
        public final void onExportCancel() {
            Log.d("VlogProPlayer", "onExportCancel", new Object[0]);
            I2.a(I2.this);
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        @JacocoForceIgnore
        public final void onExportFail() {
            Log.d("VlogProPlayer", "onExportFail", new Object[0]);
            I2 i22 = I2.this;
            I2.b(i22, -1);
            I2.a(i22);
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportProgress(int i10) {
            Log.d("VlogProPlayer", C0644w3.i("onExportProgress i: ", i10), new Object[0]);
            I2.b(I2.this, 2);
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportSuccess() {
            Log.d("VlogProPlayer", "onExportSuccess", new Object[0]);
            I2 i22 = I2.this;
            I2.b(i22, 3);
            I2.a(i22);
        }
    }

    public static void a(I2 i22) {
        if (i22.f501j != null) {
            Log.d("VlogProPlayer", "close fd", new Object[0]);
            try {
                i22.f501j.close();
            } catch (IOException e) {
                Log.w("VlogProPlayer", e);
            }
        }
    }

    public static void b(I2 i22, int i10) {
        if (i22.f500i != i10) {
            Log.d("VlogProPlayer", "ComposeState state change from " + d(i22.f500i) + " to " + d(i10), new Object[0]);
            i22.f500i = i10;
            G2 g2 = i22.f499h;
            if (g2 != null) {
                int i11 = i22.f500i;
                if (i11 == -1) {
                    g2.f478i.updateState(12);
                } else {
                    if (i11 != 3) {
                        return;
                    }
                    g2.f478i.updateState(11);
                }
            }
        }
    }

    @JacocoForceIgnore
    public static String d(int i10) {
        return i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "UNKNOWN" : "COMPOSED" : "COMPOSING" : "PREPARE" : "IDLE" : "ERROR";
    }

    public final void c() {
        if (this.f497f.size() > 1) {
            for (int size = this.f497f.size() - 1; size > 0; size--) {
                ArrayList<o.a> arrayList = ((Nc.o) this.f498g.f19141l.get(size)).d;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    this.f496c.setVideoTransition(size - 1, 500L, arrayList.get(i10).b, arrayList.get(i10).f5785c);
                }
            }
        }
    }

    public final void e() {
        Log.d("VlogProPlayer", "stopTimeline", new Object[0]);
        XmsTimeline xmsTimeline = this.f495a;
        if (xmsTimeline != null) {
            xmsTimeline.stop();
        }
    }
}
