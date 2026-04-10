package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download;

import A.C0644w3;
import A.N;
import A.Q;
import X2.h;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import com.android.camera.log.Log;
import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15318a = new a();
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f15319c = new LinkedHashMap();

    public final void a(h hVar) {
        LinkedHashMap linkedHashMap = b;
        X2.a aVar = hVar.f10039a;
        linkedHashMap.remove(aVar.f10027a);
        f15319c.remove(b.a(aVar).getCanonicalPath());
        Log.d(aVar.f10028c, C0644w3.i("unwatch task while task map's size:", linkedHashMap.size()), new Object[0]);
    }

    public final void b(h hVar) throws DownloadException, IOException {
        LinkedHashMap linkedHashMap = b;
        X2.a aVar = hVar.f10039a;
        String str = aVar.f10027a;
        Object obj = linkedHashMap.get(str);
        String str2 = aVar.f10028c;
        if (obj != null) {
            Log.e(str2, Q.e("Task [", str, " is exists!"), new Object[0]);
            throw new DownloadException(Q.e("Task [", str, " is exists!"), DownloadException.a.f.f15315a);
        }
        String canonicalPath = b.a(aVar).getCanonicalPath();
        LinkedHashMap linkedHashMap2 = f15319c;
        if (linkedHashMap2.get(canonicalPath) != null) {
            Log.e(str2, N.g("File [", canonicalPath, " is occupied! in Task ", str), new Object[0]);
            throw new DownloadException(Q.e("File [", canonicalPath, " is occupied!"), DownloadException.a.C0213a.f15310a);
        }
        linkedHashMap.put(str, str);
        linkedHashMap2.put(canonicalPath, canonicalPath);
        Log.d(str2, C0644w3.i("watch task  while task map's size:", linkedHashMap.size()), new Object[0]);
    }
}
