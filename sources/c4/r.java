package c4;

import A.C0542c0;
import A3.H2;
import Xb.C1113c;
import android.app.Application;
import android.content.res.AssetManager;
import android.text.TextUtils;
import c4.f;
import com.android.camera.log.Log;
import com.android.camera.resource.BaseResourceItem;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class r<T extends f> extends AbstractC1425b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11673c;
    public final String d;
    public final String e;

    public r(String str, String str2, String str3) {
        this.f11673c = str;
        this.d = str2;
        this.e = str3;
    }

    public static void i(Application application, f fVar, String str, boolean z4) throws IOException {
        for (BaseResourceItem baseResourceItem : fVar.b) {
            String str2 = baseResourceItem.uri;
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            sbG.append(baseResourceItem.f15870id);
            sbG.append(File.separator);
            String string = sbG.toString();
            if (baseResourceItem.simpleVerification(string)) {
                boolean zVersionVerification = baseResourceItem.versionVerification(string);
                baseResourceItem.onDecompressFinished(string, zVersionVerification);
                if (!zVersionVerification || !z4) {
                }
            }
            if (str2.startsWith(SplitConstants.URL_ASSETS)) {
                C1113c.m(application, baseResourceItem.uri.split(SplitConstants.URL_ASSETS)[1], string);
                baseResourceItem.onDecompressFinished(string, true);
            } else {
                String str3 = baseResourceItem.f15870id;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(str3);
                sb2.append("_");
                String strK = C0542c0.k(sb2, SplitConstants.DOT_ZIP, baseResourceItem.versionCode);
                if (H2.l(strK)) {
                    try {
                        Xb.t.m(new File(strK), new File(string));
                        if (baseResourceItem.simpleVerification(string)) {
                            baseResourceItem.onDecompressFinished(string, true);
                        } else {
                            baseResourceItem.onDecompressFailed(strK, string);
                        }
                    } catch (IOException unused) {
                        baseResourceItem.onDecompressFailed(strK, string);
                    }
                } else {
                    baseResourceItem.onDecompressFailed(strK, string);
                }
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x005d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x00b3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // c4.AbstractC1425b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(n nVar, Object obj) throws Throwable {
        InputStream inputStreamOpen;
        String next;
        boolean z4;
        FileInputStream fileInputStream;
        f fVar = (f) obj;
        Application application = Global.getApplication();
        String str = this.d;
        String str2 = this.f11673c;
        File file = new File(str, str2);
        String str3 = null;
        str3 = null;
        str3 = null;
        str3 = null;
        ?? r82 = 0;
        str3 = null;
        str3 = null;
        str3 = null;
        str3 = null;
        ?? r83 = 0;
        if (file.exists() && file.length() > 0) {
            File file2 = new File(file.getAbsolutePath());
            ?? Exists = file2.exists();
            try {
                if (Exists != 0) {
                    try {
                        fileInputStream = new FileInputStream(file2);
                        try {
                            Scanner scannerUseDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
                            next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
                            try {
                                fileInputStream.close();
                            } catch (IOException e) {
                                Log.w("SimpleNativeResourceInfoListFillRequest", e);
                            }
                            str3 = next;
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            Log.w("SimpleNativeResourceInfoListFillRequest", e);
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e4) {
                                    Log.w("SimpleNativeResourceInfoListFillRequest", e4);
                                }
                            }
                        }
                    } catch (FileNotFoundException e7) {
                        e = e7;
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (r82 != 0) {
                            try {
                                r82.close();
                            } catch (IOException e10) {
                                Log.w("SimpleNativeResourceInfoListFillRequest", e10);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r82 = Exists;
            }
        } else if (!TextUtils.isEmpty(str2)) {
            AssetManager assets = application.getApplicationContext().getAssets();
            try {
                try {
                    inputStreamOpen = assets.open(str2);
                    try {
                        Scanner scannerUseDelimiter2 = new Scanner(inputStreamOpen).useDelimiter("\\A");
                        next = scannerUseDelimiter2.hasNext() ? scannerUseDelimiter2.next() : "";
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException e11) {
                                Log.w("SimpleNativeResourceInfoListFillRequest", e11);
                            }
                        }
                        str3 = next;
                    } catch (IOException e12) {
                        e = e12;
                        Log.w("SimpleNativeResourceInfoListFillRequest", e);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException e13) {
                                Log.w("SimpleNativeResourceInfoListFillRequest", e13);
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r83 = assets;
                    if (r83 != 0) {
                        try {
                            r83.close();
                        } catch (IOException e14) {
                            Log.w("SimpleNativeResourceInfoListFillRequest", e14);
                        }
                    }
                    throw th;
                }
            } catch (IOException e15) {
                e = e15;
                inputStreamOpen = null;
            } catch (Throwable th5) {
                th = th5;
                if (r83 != 0) {
                }
                throw th;
            }
        }
        if (TextUtils.isEmpty(str3)) {
            ((AbstractC1425b) nVar).e(2, str2.concat(" json content is null"));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            fVar.f(jSONObject);
            fVar.a(jSONObject);
            String str4 = fVar.f11663a;
            String str5 = this.e;
            if (fVar.e(str5).equals(str4)) {
                z4 = true;
            } else {
                fVar.h(str5, str4);
                z4 = false;
            }
            try {
                Xb.t.j(str);
                i(application, fVar, str, z4);
                ((AbstractC1425b) nVar).d(fVar, false);
            } catch (IOException e16) {
                Log.w("SimpleNativeResourceInfoListFillRequest", e16);
                ((AbstractC1425b) nVar).e(3, e16.getMessage());
            }
        } catch (Exception e17) {
            Log.w("SimpleNativeResourceInfoListFillRequest", e17);
            ((AbstractC1425b) nVar).e(2, e17.getMessage());
        }
    }
}
