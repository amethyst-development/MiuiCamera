package c4;

import A.C0644w3;
import c4.h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public class t<T> extends AbstractC1425b<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final OkHttpClient f11678f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11679c;
    public final String d;
    public Call e;

    public class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f11680a;
        public final /* synthetic */ Object b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(n nVar, Object obj) {
            this.f11680a = nVar;
            this.b = obj;
        }

        @Override // okhttp3.Callback
        @JacocoForceIgnore
        public final void onFailure(Call call, IOException iOException) {
            Log.w("DownloadRequest", "onFailure: tag=" + call.request().tag() + ", download async failed with exception=" + iOException.getMessage(), new Object[0]);
            n nVar = this.f11680a;
            if (nVar != null) {
                ((AbstractC1425b) nVar).e(0, iOException.getMessage());
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: c4.b */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
        @Override // okhttp3.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onResponse(Call call, Response response) throws Throwable {
            t tVar;
            File file;
            byte[] bArr;
            long contentLength;
            long j10;
            n nVar = this.f11680a;
            int i10 = 0;
            Log.d("DownloadRequest", "onResponse: tag=" + call.request().tag(), new Object[0]);
            t tVar2 = t.this;
            String str = tVar2.d;
            String str2 = tVar2.d;
            File parentFile = new File(str).getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            try {
                try {
                    InputStream inputStreamByteStream = response.body().byteStream();
                    try {
                        OutputStream outputStreamNewOutputStream = Files.newOutputStream(Paths.get(str2, new String[0]), new OpenOption[0]);
                        int i11 = 8192;
                        try {
                            try {
                                bArr = new byte[8192];
                                contentLength = response.body().getContentLength();
                                j10 = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                Throwable th3 = th;
                                if (inputStreamByteStream == null) {
                                    throw th3;
                                }
                                try {
                                    inputStreamByteStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            tVar = tVar2;
                        }
                        while (true) {
                            int i12 = inputStreamByteStream.read(bArr, i10, i11);
                            if (i12 == -1) {
                                break;
                            }
                            outputStreamNewOutputStream.write(bArr, i10, i12);
                            tVar = tVar2;
                            j10 += (long) i12;
                            if (nVar != null) {
                                try {
                                    nVar.a(j10, contentLength);
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                            tVar2 = tVar;
                            i11 = 8192;
                            i10 = 0;
                            th = th6;
                            Throwable th7 = th;
                            if (outputStreamNewOutputStream == null) {
                                throw th7;
                            }
                            try {
                                outputStreamNewOutputStream.close();
                                throw th7;
                            } catch (Throwable th8) {
                                th7.addSuppressed(th8);
                                throw th7;
                            }
                        }
                        tVar = tVar2;
                        Log.i("DownloadRequest", "download complete: tag=" + call.request().tag(), new Object[0]);
                        if (outputStreamNewOutputStream != null) {
                            outputStreamNewOutputStream.close();
                        }
                        inputStreamByteStream.close();
                    } catch (Throwable th9) {
                        th = th9;
                        tVar = tVar2;
                    }
                } catch (IOException e) {
                    e = e;
                    Log.w("DownloadRequest", "onResponse: tag=" + call.request().tag() + ", download async failed with exception " + e.getMessage(), new Object[0]);
                    file = new File(str2);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (nVar != null) {
                        ((AbstractC1425b) nVar).e(3, e.getMessage());
                    }
                    if (nVar != null) {
                    }
                }
            } catch (IOException e2) {
                e = e2;
                tVar = tVar2;
                Log.w("DownloadRequest", "onResponse: tag=" + call.request().tag() + ", download async failed with exception " + e.getMessage(), new Object[0]);
                file = new File(str2);
                if (file.exists()) {
                }
                if (nVar != null) {
                }
                if (nVar != null) {
                }
            }
            if (nVar != null) {
                tVar.e = null;
                ((AbstractC1425b) nVar).d(this.b, false);
            }
        }
    }

    static {
        h hVar = new h(new C0644w3(7));
        hVar.b = h.a.b;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f11678f = builder.connectTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(hVar).build();
    }

    public t(String str, String str2) {
        this.f11679c = str;
        this.d = str2;
    }

    @Override // c4.AbstractC1425b
    public final void c() {
        this.b = true;
        Call call = this.e;
        if (call == null || call.getCanceled()) {
            return;
        }
        this.e.cancel();
    }

    @Override // c4.AbstractC1425b
    public final void f(n<T> nVar, T t10) {
        String strSubstring = this.d;
        if (strSubstring != null && strSubstring.indexOf(47) != -1) {
            strSubstring = strSubstring.substring(strSubstring.lastIndexOf(47) + 1);
        }
        Request requestBuild = new Request.Builder().get().url(this.f11679c).tag(strSubstring).build();
        Log.i("DownloadRequest", "start download: tag=" + requestBuild.tag(), new Object[0]);
        Call callNewCall = f11678f.newCall(requestBuild);
        this.e = callNewCall;
        callNewCall.enqueue(new a(nVar, t10));
    }
}
