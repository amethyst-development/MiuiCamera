package la;

import A.W;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.libyuv.YuvUtils;
import ja.C2808a;
import ja.C2810c;
import ja.f;
import java.util.Map;
import java.util.function.BiConsumer;
import ka.C2844b;
import ma.C2972a;
import n9.C3012E;
import n9.I;
import ye.C3724b;

/* JADX INFO: renamed from: la.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2897b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2810c f23840a;
    public C3724b b;

    public static f a(Bitmap bitmap) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        byte[] bArrB = C2844b.a.f23291a.b(((width * height) * 3) / 2);
        YuvUtils.BitmapToI420(bitmap, bArrB);
        Log.d("CloudWatermark", W.a(jCurrentTimeMillis, "ms", new StringBuilder("getWatermarkImage 4 ")), new Object[0]);
        return new f(bArrB, width, height);
    }

    public static com.xiaomi.cam.watermark.b b(String str) {
        try {
            C3012E c3012e = C3012E.f26691a;
            com.xiaomi.cam.watermark.b bVarI = c3012e.i(str);
            return bVarI == null ? c3012e.a() : bVarI;
        } catch (Exception e) {
            Log.d("CloudWatermark", W.d(e, "getWatermarkItem error:"), new Object[0]);
            return null;
        }
    }

    public final void c(final com.xiaomi.cam.watermark.b bVar, final C2808a c2808a) {
        final String strD = C2972a.d(c2808a.f23033k);
        final String str = c2808a.f23034l;
        boolean zEquals = bVar.o().equals("location_address_list");
        I i10 = bVar.f18248f;
        if (zEquals) {
            bVar.P(Global.getApplication(), i10.j(), str);
        } else {
            bVar.Q(Global.getApplication(), strD, str);
        }
        final String strB = C2972a.b(c2808a.f23030h);
        bVar.N(c2808a.f23028f, strB, c2808a.f23029g, c2808a.f23031i);
        String str2 = this.f23840a.b;
        if (TextUtils.isEmpty(str2)) {
            int i11 = Ae.a.f918a;
            str2 = "XIAOMI";
        }
        String str3 = this.f23840a.f23045c;
        if (TextUtils.isEmpty(str3)) {
            str3 = "PHONE";
        }
        bVar.Y(str2, str3);
        bVar.a0(c2808a.f23032j);
        if (bVar.y()) {
            i10.o().forEach(new BiConsumer() { // from class: la.a
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    String str4 = (String) obj;
                    String strSubstring = str4.substring(str4.lastIndexOf(95) + 1);
                    C2808a c2808a2 = c2808a;
                    short s9 = c2808a2.f23028f;
                    float f10 = c2808a2.f23029g;
                    int i12 = c2808a2.f23031i;
                    com.xiaomi.cam.watermark.b bVar2 = bVar;
                    bVar2.T(s9, i12, strSubstring, strB, f10);
                    bVar2.X(c2808a2.f23032j, strSubstring);
                    bVar2.U(Global.getApplication(), strSubstring, strD, str);
                }
            });
        }
        boolean z4 = c2808a.f23035m;
        if (!z4) {
            bVar.h(false);
        }
        if (bVar.y()) {
            for (Map.Entry entry : i10.o().entrySet()) {
                String str4 = (String) entry.getKey();
                String str5 = (String) entry.getValue();
                String strSubstring = str4.substring(str4.lastIndexOf(95) + 1);
                if (!z4 && (str5.equals("off") || str5.equals("location_latlng") || str5.equals("location_address"))) {
                    bVar.i(strSubstring, false);
                }
            }
        }
    }
}
