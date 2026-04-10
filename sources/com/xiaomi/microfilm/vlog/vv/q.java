package com.xiaomi.microfilm.vlog.vv;

import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import io.reactivex.functions.BiFunction;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements BiFunction<List<c4.e>, c4.g, p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19019a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // io.reactivex.functions.BiFunction
    public final p apply(List<c4.e> list, c4.g gVar) throws Exception {
        String string;
        int length;
        BufferedOutputStream bufferedOutputStream;
        List<c4.e> list2 = list;
        c4.g gVar2 = gVar;
        p pVar = new p();
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                JSONObject jSONObject = new JSONObject(gVar2.f11665a);
                pVar.f(jSONObject);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("placeholder"))) {
                        String strOptString = jSONObjectOptJSONObject.optString(TtmlNode.ATTR_ID);
                        Iterator<c4.e> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                c4.e next = it.next();
                                if (strOptString.equals(next.f11661a)) {
                                    jSONObjectOptJSONObject.put("uri", String.valueOf(next.f11662c));
                                    jSONObjectOptJSONObject.put("iconUrl", next.b);
                                    break;
                                }
                            }
                        }
                    }
                }
                jSONObject.put("data", jSONArrayOptJSONArray);
                string = jSONObject.toString();
                length = string.getBytes().length;
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f19019a));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            bufferedOutputStream.write(string.getBytes(), 0, length);
            try {
                bufferedOutputStream.close();
            } catch (Exception e2) {
                Log.w("VVListBiFunction", e2);
            }
            return pVar;
        } catch (Exception e4) {
            e = e4;
            Log.w("VVListBiFunction", e);
            throw e;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (Exception e7) {
                    Log.w("VVListBiFunction", e7);
                }
            }
            throw th;
        }
    }
}
