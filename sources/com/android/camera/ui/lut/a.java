package com.android.camera.ui.lut;

import A.O;
import A.W;
import O9.c;
import O9.f;
import P0.d;
import W0.y;
import X.g;
import Xb.t;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.lut.b;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.vlog.vv.n;
import e0.q;
import hf.C2712j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends n<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f16945a;
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f16946c;

    static {
        int size = e().size();
        f16945a = size;
        b = size + 32;
        f16946c = W.h(new StringBuilder(), g.f9968a, "log_lut/");
    }

    @JacocoForceIgnore
    public static void b() {
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Z.a.f().l("pref_camera_pro_video_log_lut_version", ""))) {
            return;
        }
        q qVarF = Z.a.f();
        qVarF.f();
        qVarF.q("pref_camera_pro_video_log_lut_version", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        qVarF.b();
        File file = new File(Global.getApplication().getExternalFilesDir(null), "log_lut");
        if (file.exists()) {
            File file2 = new File(f16946c);
            try {
                Log.d("VideoLogLutWorkSpace", "checkVersion copy old lut E:", new Object[0]);
                t.a(file, file2, true);
                Log.d("VideoLogLutWorkSpace", "checkVersion copy old lut X:", new Object[0]);
            } catch (Exception unused) {
                Log.e("VideoLogLutWorkSpace", "checkVersion copy old lut failed", new Object[0]);
            }
            Log.d("VideoLogLutWorkSpace", O.b("checkVersion delete old lut success = ", file.delete()), new Object[0]);
        }
    }

    public static ArrayList e() {
        ArrayList arrayList = new ArrayList();
        y yVar = y.d;
        arrayList.add(new d(1, 1, f.pref_camera_pro_video_log_lut_restore, c.log_color_effect_none, 97));
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return arrayList;
    }

    /* JADX DEBUG: Method merged with bridge method: add(Ljava/lang/Object;)V */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void add(b bVar) {
        this.mItemList.add(2, (T) bVar);
    }

    public final boolean c(b bVar) {
        String str;
        for (T t10 : this.mItemList) {
            b.a aVar = t10.d;
            if ((aVar == null ? t10.f16948c : aVar.b) == 2 && (str = aVar.f16951f) != null && str.equals(bVar.d.f16951f)) {
                return true;
            }
        }
        return false;
    }

    public final b d(int i10) {
        return (b) this.mItemList.get(i10);
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 >= this.mItemList.size()) {
            return;
        }
        b bVar = (b) this.mItemList.get(i10);
        this.mItemList.remove(i10);
        bVar.b();
    }

    @Override // com.xiaomi.microfilm.vlog.vv.n
    public final String getWorkspaceDir() {
        return f16946c;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    public final void remove(b bVar) {
        b bVar2 = bVar;
        Iterator it = this.mItemList.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f16947a.equals(bVar2.f16947a)) {
                this.mItemList.remove(bVar2);
                bVar2.b();
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: com.android.camera.ui.lut.b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    public final boolean restoreWorkspace(int i10) {
        File[] fileArrListFiles;
        validWorkspaceDir();
        this.mItemList.clear();
        Object objA = b.a(0);
        Object objA2 = b.a(1);
        this.mItemList.add((T) objA);
        this.mItemList.add((T) objA2);
        for (int i11 = 0; i11 < f16945a; i11++) {
            this.mItemList.add((T) b.a(3));
        }
        File file = new File(f16946c);
        ArrayList<b> arrayList = new ArrayList();
        try {
            b();
            fileArrListFiles = file.listFiles();
        } catch (Exception unused) {
            Log.w("VideoLogLutWorkSpace", "restoreWorkspace failed!", new Object[0]);
        }
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    b bVar = new b(file2.getAbsolutePath(), false);
                    b.a aVar = bVar.d;
                    if (aVar == null || aVar.f16949a == null) {
                        C2712j.I(file2);
                    } else {
                        arrayList.add(bVar);
                    }
                } else {
                    C2712j.I(file2);
                }
            }
            for (b bVar2 : arrayList) {
                if (this.mItemList.size() > b) {
                    C2712j.I(new File(bVar2.b));
                } else {
                    this.mItemList.add(2, (T) bVar2);
                }
            }
            return true;
        }
        return true;
    }
}
