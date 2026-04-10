package f6;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.work.Data;
import com.xiaomi.gl.MIGL;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends AbstractC2337b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashMap<a, Bitmap> f22032k = new HashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f22033l = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f22037j;

    public static class a implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f22038a;
        public Bitmap.Config b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22039c;

        /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new AssertionError(e);
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f22038a == aVar.f22038a && this.b == aVar.b && this.f22039c == aVar.f22039c;
        }

        public final int hashCode() {
            int iHashCode = this.b.hashCode() ^ this.f22039c;
            return this.f22038a ? iHashCode : -iHashCode;
        }
    }

    public n() {
        super(0);
        this.f22034g = true;
        this.f22035h = true;
        this.f22036i = false;
    }

    public static Bitmap k(boolean z4, Bitmap.Config config, int i10) {
        a aVar = f22033l;
        aVar.f22038a = z4;
        aVar.b = config;
        aVar.f22039c = i10;
        HashMap<a, Bitmap> map = f22032k;
        Bitmap bitmapCreateBitmap = map.get(aVar);
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = z4 ? Bitmap.createBitmap(1, i10, config) : Bitmap.createBitmap(i10, 1, config);
            map.put(aVar.clone(), bitmapCreateBitmap);
        }
        return bitmapCreateBitmap;
    }

    @Override // f6.AbstractC2337b
    public final int a() {
        if (this.f22005c == -1) {
            j();
        }
        return this.d;
    }

    @Override // f6.AbstractC2337b
    public final int c() {
        return 3553;
    }

    @Override // f6.AbstractC2337b
    public final int d() {
        if (this.f22005c == -1) {
            j();
        }
        return this.f22005c;
    }

    @Override // f6.AbstractC2337b
    public final boolean f(InterfaceC2342g interfaceC2342g) {
        boolean z4;
        int i10;
        int i11;
        Bitmap.Config config;
        if (e()) {
            z4 = false;
            if (!this.f22034g) {
                Bitmap bitmapJ = j();
                int internalFormat = GLUtils.getInternalFormat(bitmapJ);
                int type = GLUtils.getType(bitmapJ);
                GLES20.glBindTexture(3553, this.f22004a);
                GLUtils.texSubImage2D(3553, 0, 0, 0, bitmapJ, internalFormat, type);
                i();
                this.f22034g = true;
            }
        } else {
            Bitmap bitmapJ2 = j();
            if (bitmapJ2 == null) {
                this.b = -1;
                throw new RuntimeException("Texture load fail, no bitmap");
            }
            try {
                int width = bitmapJ2.getWidth();
                int height = bitmapJ2.getHeight();
                int iD = d();
                int iA = a();
                boolean z7 = width <= iD && height <= iA;
                long[] jArr = o.f22040a;
                if (!z7) {
                    throw new AssertionError();
                }
                int iGlGenTextures = MIGL.glGenTextures("UploadedTexture");
                GLES20.glBindTexture(3553, iGlGenTextures);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
                if (width == iD && height == iA) {
                    GLUtils.texImage2D(3553, 0, bitmapJ2, 0);
                    z4 = false;
                    i10 = iGlGenTextures;
                } else {
                    int internalFormat2 = GLUtils.getInternalFormat(bitmapJ2);
                    int type2 = GLUtils.getType(bitmapJ2);
                    Bitmap.Config config2 = bitmapJ2.getConfig();
                    GLES20.glTexImage2D(3553, 0, internalFormat2, iD, iA, 0, internalFormat2, type2, null);
                    GLUtils.texSubImage2D(3553, 0, 0, 0, bitmapJ2, internalFormat2, type2);
                    if (width < iD) {
                        Bitmap bitmapK = k(true, config2, iA);
                        i10 = iGlGenTextures;
                        i11 = iA;
                        config = config2;
                        GLUtils.texSubImage2D(3553, 0, width, 0, bitmapK, internalFormat2, type2);
                    } else {
                        i10 = iGlGenTextures;
                        i11 = iA;
                        config = config2;
                    }
                    if (height < i11) {
                        z4 = false;
                        GLUtils.texSubImage2D(3553, 0, 0, height, k(false, config, iD), internalFormat2, type2);
                    } else {
                        z4 = false;
                    }
                }
                i();
                this.e = interfaceC2342g;
                this.f22004a = i10;
                this.b = 1;
                this.f22034g = true;
            } catch (Throwable th2) {
                i();
                throw th2;
            }
        }
        MIGL.checkGlError("load content");
        if (e() && this.f22034g) {
            return true;
        }
        return z4;
    }

    @Override // f6.AbstractC2337b
    public final void g() {
        super.g();
        if (this.f22037j != null) {
            i();
        }
    }

    @Override // f6.AbstractC2337b
    public final void h() {
        super.h();
        if (this.f22037j != null) {
            i();
        }
    }

    public final void i() {
        Bitmap bitmap = this.f22037j;
        boolean z4 = bitmap != null;
        long[] jArr = o.f22040a;
        if (!z4) {
            throw new AssertionError();
        }
        l(bitmap);
        this.f22037j = null;
    }

    @Override // f6.l
    public final boolean isOpaque() {
        return this.f22035h;
    }

    public final Bitmap j() {
        if (this.f22037j == null) {
            Bitmap bitmapM = m();
            this.f22037j = bitmapM;
            this.f22036i = bitmapM.isPremultiplied();
            if (this.f22005c == -1) {
                int width = this.f22037j.getWidth();
                int height = this.f22037j.getHeight();
                this.f22005c = width;
                this.d = height;
            }
        }
        return this.f22037j;
    }

    public abstract void l(Bitmap bitmap);

    public Bitmap m() {
        return null;
    }
}
