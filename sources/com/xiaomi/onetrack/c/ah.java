package com.xiaomi.onetrack.c;

import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.xiaomi.onetrack.api.ar;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20051a = "config";
    public static final String b = "appId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f20052c = "version";
    private static final String d = "UploaderEngine";
    private static final String e = "code";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20053f = "UTF-8";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ae f20054g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ah f20055a = new ah();

        private a() {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ah a() {
        return a.f20055a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean c(int i10) {
        if (!b()) {
            return true;
        }
        while (true) {
            i iVarA = d.a().a(i10);
            if (iVarA == null) {
                com.xiaomi.onetrack.util.r.a(d, "满足条件的记录为空，即将返回, priority=" + i10);
                return true;
            }
            ArrayList<Long> arrayList = iVarA.f20084c;
            boolean zA = a(iVarA.f20083a);
            com.xiaomi.onetrack.util.r.a(d, "upload success:" + zA);
            if (!zA) {
                return false;
            }
            a(iVarA.e);
            if (d.a().a(arrayList) == 0) {
                com.xiaomi.onetrack.util.r.b(d, "delete DB failed!", new Throwable());
                break;
            }
            if (iVarA.d) {
                com.xiaomi.onetrack.util.r.a(d, "No more records for prio=" + i10);
                break;
            }
        }
        return true;
    }

    private void d() {
        HandlerThread handlerThread = new HandlerThread("onetrack_uploader_worker");
        handlerThread.start();
        this.f20054g = new ae(handlerThread.getLooper());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        com.xiaomi.onetrack.util.r.a(com.xiaomi.onetrack.c.ah.d, "PollingUploader upload token is null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        com.xiaomi.onetrack.util.r.a(com.xiaomi.onetrack.c.ah.d, "满足条件的记录为空，即将返回");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b(int i10) {
        ArrayList<m> arrayList;
        if (!c()) {
            return false;
        }
        int i11 = 100;
        int i12 = 0;
        while (true) {
            if (com.xiaomi.onetrack.util.r.f20519a) {
                i11 = 1000;
            }
            if (i12 < i11) {
                q qVarA = n.a().a(i10);
                if (qVarA != null && (arrayList = qVarA.f20122a) != null && arrayList.size() != 0) {
                    com.xiaomi.onetrack.i.a aVarB = com.xiaomi.onetrack.b.o.a().b();
                    if (aVarB == null || TextUtils.isEmpty(aVarB.d)) {
                        break;
                    }
                    r.a(qVarA, aVarB);
                    if (qVarA.d) {
                        com.xiaomi.onetrack.util.r.a(d, "No more records ");
                        break;
                    }
                    i12++;
                } else {
                    break;
                }
            } else {
                return true;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ah() {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public synchronized void a(int i10, boolean z4) {
        try {
            ae aeVar = this.f20054g;
            if (aeVar != null) {
                aeVar.a(i10, z4);
            } else {
                com.xiaomi.onetrack.util.r.b(d, "*** impossible, upload timer should not be null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void a(boolean z4) {
        ae aeVar = this.f20054g;
        if (aeVar != null) {
            aeVar.a(z4);
        } else {
            com.xiaomi.onetrack.util.r.b(d, "*** impossible, upload timer should not be null");
        }
    }

    public boolean a(int i10) {
        com.xiaomi.onetrack.util.r.a(d, "即将读取数据库并上传数据");
        if (ar.f19847h) {
            return c(i10);
        }
        return b(i10);
    }

    private boolean b() {
        if (com.xiaomi.onetrack.b.m.a() && com.xiaomi.onetrack.g.c.a() && !com.xiaomi.onetrack.b.m.b()) {
            return true;
        }
        com.xiaomi.onetrack.util.r.a(d, "不用处理消息, available=" + com.xiaomi.onetrack.b.m.a() + ", 是否有网=" + com.xiaomi.onetrack.g.c.a() + ", 数据库是否为空=" + com.xiaomi.onetrack.b.m.b());
        return false;
    }

    private void a(ArrayMap<String, Integer> arrayMap) {
        if (arrayMap != null) {
            try {
                if (arrayMap.size() > 0) {
                    for (String str : arrayMap.keySet()) {
                        com.xiaomi.onetrack.h.d.b.a(str, "", com.xiaomi.onetrack.h.d.a.f20301j, "", arrayMap.get(str).intValue());
                    }
                }
            } catch (Exception e2) {
                com.xiaomi.onetrack.util.r.b(d, "recordUploadSuccessStatsToDb exception ", e2);
            }
        }
    }

    private boolean c() {
        if (com.xiaomi.onetrack.g.c.a() && !com.xiaomi.onetrack.util.s.a(d) && !n.a().e()) {
            return true;
        }
        com.xiaomi.onetrack.util.r.a(d, "ps data not match the upload status，即将返回");
        return false;
    }

    private boolean a(JSONArray jSONArray) {
        try {
            String strB = com.xiaomi.onetrack.util.z.a().b();
            String string = jSONArray.toString();
            com.xiaomi.onetrack.util.r.a(d, " payload:" + string);
            byte[] bArrA = a(a(string), com.xiaomi.onetrack.d.f.a().b()[0]);
            com.xiaomi.onetrack.util.r.a(d, "before zip and encrypt, len=" + string.length() + ", after=" + bArrA.length);
            String strA = com.xiaomi.onetrack.g.b.a(strB, bArrA);
            StringBuilder sb2 = new StringBuilder("sendDataToServer response: ");
            sb2.append(strA);
            com.xiaomi.onetrack.util.r.a(d, sb2.toString());
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            return b(strA);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(d, "Exception while uploading ", e2);
            return false;
        }
    }

    private boolean b(String str) {
        boolean z4 = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code");
            if (iOptInt == 0) {
                com.xiaomi.onetrack.util.r.a(d, "成功发送数据到服务端");
                com.xiaomi.onetrack.b.a.a().a(jSONObject);
                z4 = true;
            } else if (iOptInt == -3) {
                com.xiaomi.onetrack.util.r.b(d, "signature expired, will update");
                com.xiaomi.onetrack.d.f.a().c();
            } else {
                com.xiaomi.onetrack.util.r.b(d, "Error: status code=" + iOptInt);
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.r.b(d, "parseUploadingResult exception ", e2);
        }
        return z4;
    }

    public static byte[] a(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        byte[] byteArray = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(str.getBytes("UTF-8").length);
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream = null;
            com.xiaomi.onetrack.util.o.a((OutputStream) byteArrayOutputStream2);
            com.xiaomi.onetrack.util.o.a((OutputStream) gZIPOutputStream);
            throw th;
        }
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                try {
                    gZIPOutputStream.write(str.getBytes("UTF-8"));
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (Exception e4) {
                    e = e4;
                    com.xiaomi.onetrack.util.r.b(d, " zipData failed! " + e.toString());
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream2 = byteArrayOutputStream;
                com.xiaomi.onetrack.util.o.a((OutputStream) byteArrayOutputStream2);
                com.xiaomi.onetrack.util.o.a((OutputStream) gZIPOutputStream);
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            gZIPOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            gZIPOutputStream = null;
            byteArrayOutputStream2 = byteArrayOutputStream;
            com.xiaomi.onetrack.util.o.a((OutputStream) byteArrayOutputStream2);
            com.xiaomi.onetrack.util.o.a((OutputStream) gZIPOutputStream);
            throw th;
        }
        com.xiaomi.onetrack.util.o.a((OutputStream) byteArrayOutputStream);
        com.xiaomi.onetrack.util.o.a((OutputStream) gZIPOutputStream);
        return byteArray;
    }

    public static byte[] a(byte[] bArr, String str) {
        if (bArr == null) {
            com.xiaomi.onetrack.util.r.b(d, "content is null");
            return null;
        }
        return com.xiaomi.onetrack.d.a.a(bArr, com.xiaomi.onetrack.d.c.a(str));
    }
}
