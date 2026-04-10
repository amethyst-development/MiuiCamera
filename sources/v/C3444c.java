package v;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.ZipInputStream;
import m.C2932d;
import m.C2933e;
import m.q;
import y.C3648c;
import y.g;

/* JADX INFO: renamed from: v.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3444c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28926a;
    public final C3443b b;

    public C3444c(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.f28926a = str;
        this.b = new C3443b(applicationContext, str);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    public static String b(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @WorkerThread
    public final q a() throws IOException {
        C3648c.a();
        String str = this.f28926a;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                q<C2932d> qVarC = c(httpURLConnection);
                C3648c.a();
                return qVarC;
            }
            return new q((Throwable) new IllegalArgumentException("Unable to fetch " + str + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + b(httpURLConnection)));
        } catch (Exception e) {
            return new q((Throwable) e);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    @Nullable
    public final q<C2932d> c(HttpURLConnection httpURLConnection) throws IOException {
        EnumC3442a enumC3442a;
        q<C2932d> qVarB;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = "application/json";
        }
        boolean zContains = contentType.contains("application/zip");
        String str = this.f28926a;
        C3443b c3443b = this.b;
        if (zContains) {
            C3648c.a();
            enumC3442a = EnumC3442a.ZIP;
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(c3443b.b(httpURLConnection.getInputStream(), enumC3442a)));
            try {
                qVarB = C2933e.e(zipInputStream, str);
            } finally {
                g.b(zipInputStream);
            }
        } else {
            C3648c.a();
            enumC3442a = EnumC3442a.JSON;
            qVarB = C2933e.b(new FileInputStream(new File(c3443b.b(httpURLConnection.getInputStream(), enumC3442a).getAbsolutePath())), str);
        }
        if (qVarB.f23988a != null) {
            File file = new File(c3443b.f28925a.getCacheDir(), C3443b.a(c3443b.b, enumC3442a, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            C3648c.a();
            if (!zRenameTo) {
                C3648c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return qVarB;
    }
}
