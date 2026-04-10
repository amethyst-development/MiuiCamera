package A;

import A.F2;
import Xb.C1113c;
import Xb.C1116f;
import android.content.ComponentName;
import android.content.ContentUris;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.Camera;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import ic.C2768a;
import io.reactivex.disposables.Disposable;
import j6.C2797b;
import j6.C2802g;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import l0.C2862b;
import o0.C3074b;
import o5.C3090f;
import org.apache.poi.openxml4j.opc.ContentTypes;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: A.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0540b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Camera> f262a;
    public Messenger b;
    public Disposable d;
    public Disposable e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f263c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f264f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H1 f265g = new H1(this, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RunnableC0650y f266h = new RunnableC0650y(this, 1);

    /* JADX INFO: renamed from: A.b3$a */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        @JacocoForceIgnore
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.v("GalleryHelper", "connected: " + componentName);
            if (iBinder != null) {
                C0540b3.this.b = new Messenger(iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        @JacocoForceIgnore
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.v("GalleryHelper", "disconnected: " + componentName);
        }
    }

    public C0540b3(Camera camera) {
        this.f262a = new WeakReference<>(camera);
    }

    public static Intent a(Camera camera, W3 w32, Uri uri, Rect rect, float f10) {
        Intent intent;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.w();
        if (C3594c.f29867m && C2802g.c()) {
            intent = new Intent("com.android.camera.action.REVIEW", uri);
            intent.setPackage("com.google.android.apps.photos");
        } else {
            c3593b.v();
            if (camera.isInMultiWindowMode()) {
                intent = new Intent("com.android.camera.action.SPILIT_SCREEN_REVIEW", uri);
                intent.setFlags(268472320);
            } else {
                Log.d("GalleryHelper", "gotoGallery: com.android.camera.action.REVIEW", new Object[0]);
                intent = new Intent("com.android.camera.action.REVIEW", uri);
            }
            intent.setPackage("com.miui.gallery");
            intent.putExtra("from_MiuiCamera", true);
        }
        if (c3593b.a()) {
            float f11 = F2.a.f36a.f34g;
            if (f11 != 0.0f) {
                intent.putExtra("camera-brightness-auto", f11);
            } else {
                int i10 = (int) (camera.getWindow().getAttributes().screenBrightness * 255.0f);
                if (Y.a.f10219f.f10223a) {
                    i10 = -1;
                }
                intent.putExtra("camera-brightness-manual", i10);
                intent.putExtra("camera-brightness", i10);
            }
        }
        if (C2802g.d()) {
            c3593b.w();
            C1116f.w(intent, true);
        }
        if (C2768a.a(camera.getApplicationContext())) {
            intent.putExtra("skip_interception", true);
        }
        c3593b.e.getClass();
        String[] strArrSplit = (TextUtils.isEmpty(P9.B.g(-1898253120, "")) ? C2797b.f22975S : P9.B.g(-1898253120, "")).split("\\s*;\\s*");
        if (strArrSplit.length != 3) {
            Log.w("GalleryHelper", "appendAnimationParams: Invalid params length. Expected 3, got " + strArrSplit.length, new Object[0]);
        } else {
            Log.d("GalleryHelper", "appendAnimationParams:" + Arrays.toString(strArrSplit), new Object[0]);
            boolean z7 = Boolean.parseBoolean(strArrSplit[0]);
            intent.putExtra("switch_animation_need", z7);
            if (z7) {
                try {
                    intent.putExtra("switch_animation_time", Integer.valueOf(strArrSplit[1]));
                } catch (NumberFormatException e) {
                    Log.w("GalleryHelper", "appendAnimationParams: " + e.getMessage(), new Object[0]);
                    intent.putExtra("switch_animation_time", CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
                }
                intent.putExtra("switch_animation_algo", !TextUtils.isEmpty(strArrSplit[2]) ? strArrSplit[2] : "SineEaseInInterpolator");
            }
        }
        if (w32 != null && w32.e) {
            int i11 = w32.f192i;
            if (i11 <= 0) {
                i11 = 300;
            }
            Log.d("GalleryHelper", C0644w3.i("gotoGallery: gifWidth: ", i11), new Object[0]);
            int i12 = w32.f193j;
            int i13 = i12 > 0 ? i12 : 300;
            Log.d("GalleryHelper", C0644w3.i("gotoGallery: gifHeight: ", i13), new Object[0]);
            intent.putExtra("photo_width", i11);
            intent.putExtra("photo_height", i13);
            intent.putExtra("photo_mime_type", ContentTypes.IMAGE_GIF);
        }
        if (rect != null) {
            Log.d("GalleryHelper", B2.f(rect, "thumbnailRect: "), new Object[0]);
            intent.putExtra("anchor_pivot_x", rect.centerX());
            intent.putExtra("anchor_pivot_y", rect.centerY());
            intent.putExtra("anchor_width", rect.width());
            intent.putExtra("anchor_height", rect.height());
            intent.putExtra("anchor_radius", f10);
        }
        if (camera.f12014y != null) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            intent.putParcelableArrayListExtra("SecureUri", camera.f12014y);
        }
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        c3593b2.getClass();
        if (C3593b.G()) {
            intent.putExtra("using_deputy_screen", false);
        }
        if (w32 != null) {
            intent.putExtra("extra_file_length", w32.f194k);
            Log.d("GalleryHelper", "gotoGallery: fileSize = " + w32.f194k + "@" + w32.hashCode(), new Object[0]);
        }
        intent.putExtra("device_orientation", camera.f11995o);
        if (c3593b2.e.E1()) {
            intent.putExtra("camera_disable_window_anim", true);
        }
        return intent;
    }

    public static void b(Camera camera, Uri uri) {
        if (l4.C.f23463q) {
            Log.d("GalleryHelper", N2.d(uri, "dumpMediaItemState: "), new Object[0]);
            C3074b c3074bB = C2862b.b();
            Long lValueOf = Long.valueOf(ContentUris.parseId(uri));
            c3074bB.getClass();
            Log.d("GalleryHelper", "dumpMediaItemState: record in ppp: " + C3074b.F(lValueOf), new Object[0]);
            Log.d("GalleryHelper", M.f("dumpMediaItemState: record exists: ", ", valid: ", l4.C.w(camera, uri), C1113c.i(camera.getContentResolver(), uri)), new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@NonNull W3 w32, Camera camera) {
        ParcelFileDescriptor parcelFileDescriptorC;
        Message message;
        Bundle bundle;
        int i10;
        int i11;
        int i12;
        int i13;
        C3090f c3090f = camera.f11988k0;
        if (c3090f != null && !camera.cj()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.P6() || com.android.camera.data.data.h.h0()) {
                if (c3593b.e.w4() || camera.isInMultiWindowMode()) {
                    c3090f.y(De.a.f1929a);
                } else {
                    boolean zIsPurePreview = camera.Si().f18266i.isPurePreview();
                    if (zIsPurePreview) {
                        c3090f.z(De.a.f1933h, zIsPurePreview);
                    } else {
                        c3090f.y(De.a.f1933h);
                    }
                }
            }
        }
        if (this.b == null) {
            Log.d("GalleryHelper", "Large thumbnail sharing not ready", new Object[0]);
            return;
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.E1() && w32.f196m != 0) {
            Log.d("GalleryHelper", "Thumbnail type is not quickview!", new Object[0]);
            return;
        }
        L3 l3B = L3.f99f.b();
        synchronized (l3B) {
            if (!l3B.d(w32.f187a, w32.b)) {
                return;
            }
            try {
                parcelFileDescriptorC = l3B.c();
                try {
                    Log.d("GalleryHelper", "E: Send shareable bitmap@" + parcelFileDescriptorC + " to " + this.b, new Object[0]);
                    message = new Message();
                    bundle = new Bundle();
                } catch (Throwable th2) {
                    if (parcelFileDescriptorC != null) {
                        try {
                            parcelFileDescriptorC.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Exception e) {
                Log.w("GalleryHelper", e);
            }
            synchronized (l3B) {
                bundle.putString("uri", l3B.e.toString());
                bundle.putParcelable("bitmap", parcelFileDescriptorC);
                synchronized (l3B) {
                    i10 = l3B.d;
                }
                bundle.putInt("width", l3B.b);
                synchronized (l3B) {
                    i11 = l3B.f101c;
                }
                bundle.putInt("height", i11);
                Boolean bool = w32.f198o;
                if (bool != null) {
                    bundle.putBoolean("has_iccdata", bool.booleanValue());
                }
                message.setData(bundle);
                this.b.send(message);
                Log.d("GalleryHelper", "X: Send shareable bitmap@" + parcelFileDescriptorC + " to " + this.b, new Object[0]);
                StringBuilder sb2 = new StringBuilder("GalleryBackgroundService width = ");
                synchronized (l3B) {
                    i12 = l3B.b;
                }
                sb2.append(i12);
                sb2.append(" height = ");
                synchronized (l3B) {
                    i13 = l3B.f101c;
                }
                sb2.append(i13);
                Log.d("GalleryHelper", sb2.toString(), new Object[0]);
                if (parcelFileDescriptorC != null) {
                    parcelFileDescriptorC.close();
                }
                return;
            }
            bundle.putInt("size", i10);
            synchronized (l3B) {
                bundle.putInt("width", l3B.b);
                synchronized (l3B) {
                }
            }
        }
    }
}
