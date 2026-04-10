package v7;

import E2.x;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f29127a;
    public URL b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0415c f29128c;

    public class a extends d {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29129a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f29130c;
        public static final b d;
        public static final b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ b[] f29131f;

        static {
            b bVar = new b("OK", 0);
            f29129a = bVar;
            b bVar2 = new b("URL_ERROR", 1);
            b = bVar2;
            b bVar3 = new b("NETWORK_ERROR", 2);
            f29130c = bVar3;
            b bVar4 = new b("AUTH_ERROR", 3);
            b bVar5 = new b("CLIENT_ERROR", 4);
            b bVar6 = new b("SERVER_ERROR", 5);
            d = bVar6;
            b bVar7 = new b("RESULT_ERROR", 6);
            e = bVar7;
            f29131f = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new b("UNKNOWN_ERROR", 7)};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f29131f.clone();
        }
    }

    /* JADX INFO: renamed from: v7.c$c, reason: collision with other inner class name */
    public class C0415c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TreeMap<String, String> f29132a = new TreeMap<>();

        public C0415c(c cVar) {
            cVar.f29128c = this;
        }

        public final void a(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            this.f29132a.put(str, str2);
        }

        public final String toString() {
            TreeMap<String, String> treeMap = this.f29132a;
            if (treeMap.isEmpty()) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str : treeMap.keySet()) {
                sb2.append(str);
                sb2.append("=");
                try {
                    sb2.append(URLEncoder.encode(treeMap.get(str), "UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
                sb2.append("&");
            }
            return sb2.deleteCharAt(sb2.length() - 1).toString();
        }
    }

    public abstract class d extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ByteArrayOutputStream f29133a;

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.f29133a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.f29133a.flush();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            this.f29133a.write(bArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f29133a.write(bArr, i10, i11);
        }

        @Override // java.io.OutputStream
        public final void write(int i10) throws IOException {
            this.f29133a.write(i10);
        }
    }

    public static b a(int i10) {
        if (i10 == 200) {
            return b.f29129a;
        }
        x.f("MarketConnection", "Network Error : " + i10);
        return b.d;
    }
}
