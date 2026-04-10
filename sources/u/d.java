package u;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashSet;
import m.C2938j;
import m.m;
import m.p;
import n.C2991a;
import p.o;
import y.C3647b;
import y.C3648c;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C2991a f28620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f28621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f28622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public o f28623y;

    public d(C2938j c2938j, e eVar) {
        super(c2938j, eVar);
        this.f28620v = new C2991a(3);
        this.f28621w = new Rect();
        this.f28622x = new Rect();
    }

    @Override // u.b, o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        if (p() != null) {
            rectF.set(0.0f, 0.0f, y.g.c() * r3.getWidth(), y.g.c() * r3.getHeight());
            this.f28603l.mapRect(rectF);
        }
    }

    @Override // u.b, r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        super.g(t10, cVar);
        if (t10 == p.f23986y) {
            if (cVar == null) {
                this.f28623y = null;
            } else {
                this.f28623y = new o(null, cVar);
            }
        }
    }

    @Override // u.b
    public final void j(@NonNull Canvas canvas, Matrix matrix, int i10) {
        Bitmap bitmapP = p();
        if (bitmapP == null || bitmapP.isRecycled()) {
            return;
        }
        float fC = y.g.c();
        C2991a c2991a = this.f28620v;
        c2991a.setAlpha(i10);
        o oVar = this.f28623y;
        if (oVar != null) {
            c2991a.setColorFilter((ColorFilter) oVar.f());
        }
        canvas.save();
        canvas.concat(matrix);
        int width = bitmapP.getWidth();
        int height = bitmapP.getHeight();
        Rect rect = this.f28621w;
        rect.set(0, 0, width, height);
        Rect rect2 = this.f28622x;
        rect2.set(0, 0, (int) (bitmapP.getWidth() * fC), (int) (bitmapP.getHeight() * fC));
        canvas.drawBitmap(bitmapP, rect, rect2, c2991a);
        canvas.restore();
    }

    @Nullable
    public final Bitmap p() {
        String str = this.f28605n.f28627g;
        q.b bVarE = this.f28604m.e();
        if (bVarE == null) {
            return null;
        }
        String str2 = bVarE.b;
        m mVar = (m) bVarE.f27593c.get(str);
        if (mVar == null) {
            return null;
        }
        Bitmap bitmap = mVar.d;
        if (bitmap != null) {
            return bitmap;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        String str3 = mVar.f23964c;
        if (str3.startsWith("data:") && str3.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                bVarE.a(bitmapDecodeByteArray, str);
                return bitmapDecodeByteArray;
            } catch (IllegalArgumentException e) {
                C3648c.f30210a.getClass();
                HashSet hashSet = C3647b.f30209a;
                if (hashSet.contains("data URL did not have correct base64 format.")) {
                    return null;
                }
                Log.w("LOTTIE", "data URL did not have correct base64 format.", e);
                hashSet.add("data URL did not have correct base64 format.");
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bVarE.f27592a.getAssets().open(str2 + str3), null, options);
            PathMeasure pathMeasure = y.g.f30220a;
            int width = bitmapDecodeStream.getWidth();
            int i10 = mVar.f23963a;
            int i11 = mVar.b;
            if (width != i10 || bitmapDecodeStream.getHeight() != i11) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i10, i11, true);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateScaledBitmap;
            }
            bVarE.a(bitmapDecodeStream, str);
            return bitmapDecodeStream;
        } catch (IOException e2) {
            C3648c.f30210a.getClass();
            HashSet hashSet2 = C3647b.f30209a;
            if (hashSet2.contains("Unable to open asset.")) {
                return null;
            }
            Log.w("LOTTIE", "Unable to open asset.", e2);
            hashSet2.add("Unable to open asset.");
            return null;
        }
    }
}
