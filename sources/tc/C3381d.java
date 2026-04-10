package tc;

import P9.B;
import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.WorkerThread;
import com.android.camera.log.Log;
import java.io.ByteArrayOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: renamed from: tc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3381d {
    static {
        Ec.a.l("\uf481\uf4b5\uf4a4\uf4a9\uf4b4\uf495\uf4b4\uf4a9\uf4ac\uf4b3");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @WorkerThread
    public static C3379b a(Context context, Bitmap bitmap) {
        String strG = B.g(-1898253120, "\uf4f2\uf4f1\uf4f6\uf4f8\uf4f2\uf4f3\uf4f1\uf4f9\uf4f8\uf4f1");
        try {
            Account[] accountsByType = AccountManager.get(context).getAccountsByType(B.g(-1898253120, "\uf4a3\uf4af\uf4ad\uf4ee\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9"));
            if (accountsByType.length > 0) {
                strG = accountsByType[0].name;
            }
        } catch (Throwable th2) {
            Log.e(B.g(-1898253120, "\uf481\uf4b5\uf4a4\uf4a9\uf4b4\uf495\uf4b4\uf4a9\uf4ac\uf4b3"), B.g(-1898253120, "\uf4ae\uf4af\uf4e0\uf4ad\uf4a9\uf4a4"), th2);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(B.g(-1898253120, "\uf4ad\uf4a9\uf489\uf4a4"), strG);
        map2.put(B.g(-1898253120, "\uf4a2\uf4a9\uf4ba"), B.g(-1898253120, "\uf481\uf489\uf483\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab"));
        map2.put(B.g(-1898253120, "\uf4b6"), B.g(-1898253120, "\uf4f1"));
        map2.put(B.g(-1898253120, "\uf4b4\uf4a9\uf4ad\uf4a5\uf4b3\uf4b4\uf4a1\uf4ad\uf4b0"), String.valueOf(System.currentTimeMillis()));
        map2.put(B.g(-1898253120, "\uf4a9\uf4ad\uf4a1\uf4a7\uf4a5"), strEncodeToString);
        map2.put(B.g(-1898253120, "\uf4a9\uf4ad\uf4a1\uf4a7\uf4a5\uf494\uf4b9\uf4b0\uf4a5"), B.g(-1898253120, "\uf48a\uf490\uf487"));
        String strG2 = B.g(-1898253120, "\uf4f9\uf4a6\uf4f7\uf4a5\uf4f7\uf4f5\uf4f0\uf4f3\uf4ed\uf4f1\uf4f6\uf4f4\uf4f6\uf4ed\uf4f4\uf4f2\uf4f0\uf4f2\uf4ed\uf4f8\uf4f2\uf4a1\uf4f3\uf4ed\uf4a5\uf4f1\uf4f5\uf4f4\uf4a6\uf4f6\uf4f1\uf4a6\uf4f9\uf4f2\uf4f3\uf4a4");
        String lowerCase = "";
        if (!map2.isEmpty()) {
            map2.put("appkey", strG2);
            ArrayList<String> arrayList = new ArrayList(map2.keySet());
            Collections.sort(arrayList);
            StringBuilder sb2 = new StringBuilder();
            for (String str : arrayList) {
                sb2.append(str);
                sb2.append("=");
                sb2.append(map2.get(str).toString());
                sb2.append("&");
            }
            String strSubstring = sb2.substring(0, sb2.length() - 1);
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            try {
                byte[] bytes = strSubstring.getBytes();
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bytes);
                byte[] bArrDigest = messageDigest.digest();
                char[] cArr2 = new char[bArrDigest.length * 2];
                int i10 = 0;
                for (byte b : bArrDigest) {
                    int i11 = i10 + 1;
                    cArr2[i10] = cArr[(b >>> 4) & 15];
                    i10 += 2;
                    cArr2[i11] = cArr[b & 15];
                }
                lowerCase = new String(cArr2);
            } catch (Exception unused) {
            }
            lowerCase = lowerCase.toLowerCase(Locale.ENGLISH);
        }
        map2.put(B.g(-1898253120, "\uf4b3\uf4a9\uf4a7\uf4ae"), lowerCase);
        map2.remove(B.g(-1898253120, "\uf4a1\uf4b0\uf4b0\uf4ab\uf4a5\uf4b9"));
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        C3380c c3380c = new C3380c(linkedBlockingQueue);
        String str2 = C3378a.b;
        if (C3378a.d == null) {
            synchronized (OkHttpClient.class) {
                try {
                    if (C3378a.d == null) {
                        C3378a.d = new C3378a();
                    }
                } finally {
                }
            }
        }
        C3378a c3378a = C3378a.d;
        c3378a.getClass();
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse(B.g(-1898253120, "\uf4a1\uf4b0\uf4b0\uf4ac\uf4a9\uf4a3\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf4ef\uf4aa\uf4b3\uf4af\uf4ae\uf4fb\uf4e0\uf4a3\uf4a8\uf4a1\uf4b2\uf4b3\uf4a5\uf4b4\uf4fd\uf4b5\uf4b4\uf4a6\uf4ed\uf4f8")), C3378a.e.toJson(map2));
        Request.Builder builder = new Request.Builder();
        for (String str3 : map.keySet()) {
            String str4 = (String) map.get(str3);
            if (str4 == null) {
                builder.addHeader(str3, B.g(-1898253120, ""));
            } else {
                builder.addHeader(str3, str4);
            }
        }
        Call callNewCall = C3378a.f28534c.newCall(builder.url(str2).post(requestBodyCreate).build());
        Ib.c cVar = new Ib.c();
        cVar.b = c3378a;
        cVar.f3741a = c3380c;
        callNewCall.enqueue(cVar);
        try {
            return (C3379b) linkedBlockingQueue.take();
        } catch (InterruptedException e) {
            Log.e(B.g(-1898253120, "\uf481\uf4b5\uf4a4\uf4a9\uf4b4\uf495\uf4b4\uf4a9\uf4ac\uf4b3"), B.g(-1898253120, "\uf4af\uf4ae\uf48c\uf4a9\uf4ae\uf4a5\uf490\uf4a9\uf4a3\uf488\uf486\uf4e0\uf4b4\uf4a1\uf4ab\uf4a5\uf4e0\uf4a6\uf4a1\uf4a9\uf4ac\uf4a5\uf4a4\uf4ca"), e);
            return new C3379b(-4, B.g(-1898253120, ""));
        }
    }
}
