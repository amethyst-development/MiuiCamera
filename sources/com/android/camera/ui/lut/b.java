package com.android.camera.ui.lut;

import A.B2;
import A.RunnableC0621s0;
import Bg.l;
import Xb.t;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.io.File;
import java.util.Locale;
import org.apache.poi.openxml4j.opc.ContentTypes;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16947a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16948c;
    public a d;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16949a;
        public int b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f16950c;
        public String d;
        public String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f16951f;
    }

    public b(String str, boolean z4) {
        this.f16948c = -1;
        this.f16947a = String.valueOf(System.currentTimeMillis());
        this.b = str;
        if (z4) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            this.f16947a = strValueOf;
            String strG = B2.g(str, strValueOf, "/");
            this.b = strG;
            if (strG != null) {
                File file = new File(strG);
                if (file.exists() && !file.isDirectory()) {
                    file.delete();
                }
                if (!file.exists()) {
                    t.j(strG);
                }
            }
        }
        this.f16948c = 2;
        c(this.b);
    }

    public static final b a(int i10) {
        b bVar = new b();
        a aVar = new a();
        bVar.d = aVar;
        bVar.f16948c = i10;
        aVar.f16949a = String.valueOf(i10);
        aVar.f16950c = null;
        aVar.d = null;
        aVar.b = i10;
        bVar.f16947a = String.valueOf(System.currentTimeMillis());
        return bVar;
    }

    public final void b() {
        Log.d("VideoLogLutWorkspaceIte", "removeSelf", new Object[0]);
        if (new File(this.b).exists()) {
            l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0621s0(this, 29));
        }
    }

    public final void c(String str) {
        if (this.d == null) {
            this.d = new a();
        }
        if (str == null) {
            str = this.b;
        }
        try {
            File[] fileArrListFiles = new File(str).listFiles();
            if (fileArrListFiles.length == 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                int iLastIndexOf = file.getName().lastIndexOf(".");
                if (TextUtils.equals("cube", file.getName().substring(iLastIndexOf + 1).toLowerCase(Locale.ENGLISH))) {
                    this.d.f16950c = file.getPath();
                    this.d.e = file.getName();
                    this.d.f16951f = file.getName().substring(0, iLastIndexOf);
                    a aVar = this.d;
                    aVar.f16949a = this.f16947a;
                    aVar.b = 2;
                }
            }
            if (this.d.f16950c == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                int iLastIndexOf2 = file2.getName().lastIndexOf(".");
                if (TextUtils.equals(ContentTypes.EXTENSION_PNG, file2.getName().substring(iLastIndexOf2 + 1).toLowerCase(Locale.ENGLISH)) && file2.getName().substring(0, iLastIndexOf2).equals(this.d.f16951f)) {
                    this.d.d = file2.getPath();
                    a aVar2 = this.d;
                    file2.getName();
                    aVar2.getClass();
                }
            }
        } catch (Exception e) {
            Log.w("VideoLogLutWorkspaceIte", e);
        }
    }
}
