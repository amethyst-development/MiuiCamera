package c4;

import Xb.C1113c;
import android.app.Application;
import android.text.TextUtils;
import c4.f;
import com.android.camera.log.Log;
import com.android.camera.resource.BaseResourceItem;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class p<T extends f> extends AbstractC1425b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap<String, String> f11671c;
    public Class<T> d;

    public static void i(Application application, f fVar, String str) throws IOException {
        for (BaseResourceItem baseResourceItem : fVar.b) {
            String str2 = baseResourceItem.uri;
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            sbG.append(baseResourceItem.f15870id);
            sbG.append(File.separator);
            String string = sbG.toString();
            if (baseResourceItem.simpleVerification(string)) {
                boolean zVersionVerification = baseResourceItem.versionVerification(string);
                baseResourceItem.onDecompressFinished(string, zVersionVerification);
                if (zVersionVerification) {
                }
            }
            if (str2.startsWith(SplitConstants.URL_ASSETS)) {
                C1113c.m(application, baseResourceItem.uri.split(SplitConstants.URL_ASSETS)[1], string);
                baseResourceItem.onDecompressFinished(string, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
    
        throw new java.lang.Exception("infoString is null");
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ce A[EDGE_INSN: B:63:0x00ce->B:44:0x00ce BREAK  A[LOOP:0: B:6:0x0017->B:64:?], SYNTHETIC] */
    @Override // c4.AbstractC1425b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(n nVar, Object obj) {
        String next;
        f fVar = (f) obj;
        if (fVar == null) {
            ((AbstractC1425b) nVar).e(2, null);
            return;
        }
        Iterator<Map.Entry<String, String>> it = this.f11671c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                ((AbstractC1425b) nVar).d(fVar, false);
                return;
            }
            Map.Entry<String, String> next2 = it.next();
            f fVar2 = (f) AbstractC1425b.b(this.d);
            String key = next2.getKey();
            String value = next2.getValue();
            Application application = Global.getApplication();
            if (TextUtils.isEmpty(key)) {
                next = null;
            } else {
                try {
                    InputStream inputStreamOpen = application.getApplicationContext().getAssets().open(key);
                    if (inputStreamOpen != null) {
                        try {
                            Scanner scannerUseDelimiter = new Scanner(inputStreamOpen).useDelimiter("\\A");
                            next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
                        } catch (Throwable th2) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } else {
                        next = null;
                    }
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Exception e) {
                            e = e;
                            Log.w("SimpleMultiJsonInfoRequest", e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    next = null;
                    Log.w("SimpleMultiJsonInfoRequest", e);
                    if (next != null) {
                    }
                    Log.w("SimpleMultiJsonInfoRequest", e);
                    ((AbstractC1425b) nVar).e(2, e.getMessage());
                    return;
                }
            }
            if (next != null) {
                break;
            }
            try {
                JSONObject jSONObject = new JSONObject(next);
                fVar2.f(jSONObject);
                fVar2.a(jSONObject);
                try {
                    Xb.t.j(value);
                    i(application, fVar2, value);
                    ArrayList arrayList = fVar2.b;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        BaseResourceItem baseResourceItem = (BaseResourceItem) arrayList.get(i10);
                        ArrayList arrayList2 = fVar.b;
                        baseResourceItem.index = arrayList2.size() + i10;
                        arrayList2.add(arrayList.get(i10));
                    }
                } catch (IOException e4) {
                    Log.w("SimpleMultiJsonInfoRequest", e4);
                    ((AbstractC1425b) nVar).e(3, e4.getMessage());
                    return;
                }
            } catch (Exception e7) {
                Log.w("SimpleMultiJsonInfoRequest", e7);
                ((AbstractC1425b) nVar).e(2, e7.getMessage());
                return;
            }
            Log.w("SimpleMultiJsonInfoRequest", e7);
            ((AbstractC1425b) nVar).e(2, e7.getMessage());
            return;
        }
    }
}
