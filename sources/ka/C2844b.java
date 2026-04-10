package ka;

import androidx.annotation.NonNull;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: ka.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2844b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2843a f23290a = new C2843a(125829120);

    /* JADX INFO: renamed from: ka.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C2844b f23291a = new C2844b();
    }

    public final void a() {
        StringBuilder sb2 = new StringBuilder("clearMemory, size=");
        C2843a c2843a = this.f23290a;
        sb2.append(c2843a.size());
        Log.d("ByteArrayPool", sb2.toString(), new Object[0]);
        c2843a.evictAll();
    }

    @NonNull
    public final byte[] b(int i10) {
        byte[] bArrRemove = this.f23290a.remove(Integer.valueOf(i10));
        if (bArrRemove == null) {
            return new byte[i10];
        }
        Log.d("ByteArrayPool", "get: hit cache", new Object[0]);
        return bArrRemove;
    }

    public final void c(byte[] bArr) {
        this.f23290a.put(Integer.valueOf(bArr.length), bArr);
    }
}
