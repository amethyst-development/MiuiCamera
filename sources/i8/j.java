package i8;

import A.N2;
import android.util.Log;
import f8.C2347b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f22716c = "XIAOMI_CUSTOMIZE\u0000\u0001\u0001".getBytes(C2347b.f22083k0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f22717a = null;
    public byte[] b = null;

    @Override // i8.b
    public final byte[] b() {
        k kVar = this.f22717a;
        if (kVar == null) {
            return new byte[0];
        }
        byte[] bArr = this.b;
        if (bArr != null) {
            return bArr;
        }
        String string = new JSONObject(kVar.b).toString();
        if (C2347b.f22091z) {
            Log.d(kVar.f22719a, N2.g("XiaomiInfo toJson ", string));
        }
        byte[] bytes = string.getBytes();
        this.b = bytes;
        return bytes;
    }

    @Override // i8.b
    public final byte[] c() {
        return f22716c;
    }

    @Override // i8.b
    public final byte d() {
        return (byte) -28;
    }

    @Override // i8.b
    public final String e() {
        return "IccProfileIdentifier";
    }

    @Override // i8.b
    public final void h(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return;
        }
        try {
            this.f22717a = new k(new String(bArr));
            this.b = null;
        } catch (JSONException unused) {
            Log.e("IccProfileIdentifier", "create XiaomiInfo error");
        }
    }

    public final String toString() {
        return "XiaomiIdentifier{xiaomiInfo=" + this.f22717a + '}';
    }
}
