package com.xiaomi.microfilm.vlog.vv;

import A.P;
import A.W;
import A3.H2;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import hf.C2712j;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends n<v> {

    public class a implements Comparator<v> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(v vVar, v vVar2) {
            long j10 = vVar.f19024c;
            long j11 = vVar2.f19024c;
            if (j10 == j11) {
                return 0;
            }
            return j10 < j11 ? 1 : -1;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    @JacocoForceIgnore
    public final void add(v vVar) {
        this.mItemList.add((T) vVar);
    }

    @Override // com.xiaomi.microfilm.vlog.vv.n
    public final String getWorkspaceDir() {
        return X.g.e;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    @JacocoForceIgnore
    public final void remove(v vVar) {
        v vVar2 = vVar;
        Iterator it = this.mItemList.iterator();
        while (it.hasNext()) {
            if (((v) it.next()).f19023a.equals(vVar2.f19023a)) {
                this.mItemList.remove(vVar2);
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: com.xiaomi.microfilm.vlog.vv.v */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean restoreWorkspace(int i10) {
        String[] strArrSplit;
        validWorkspaceDir();
        File[] fileArrListFiles = new File(X.g.e).listFiles();
        ArrayList<v> arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                String absolutePath = file.getAbsolutePath();
                v vVar = new v();
                File file2 = new File(absolutePath);
                String name = file2.getName();
                try {
                    vVar.f19023a = name;
                    strArrSplit = name.split("\\_");
                } catch (Exception e) {
                    Log.w("VVWorkspaceItem", e);
                }
                if (strArrSplit == null || strArrSplit.length == 0) {
                    vVar = null;
                    if (vVar == null) {
                        arrayList.add(vVar);
                    }
                } else {
                    vVar.b = strArrSplit[0];
                    Long.parseLong(strArrSplit[1]);
                    File[] fileArrListFiles2 = file2.listFiles();
                    if (fileArrListFiles2.length != 0) {
                        ArrayList<File> arrayList2 = new ArrayList();
                        for (File file3 : fileArrListFiles2) {
                            if (file3.getName().startsWith("d_") || file3.getName().startsWith(".tempfile")) {
                                C2712j.I(file3);
                            } else {
                                arrayList2.add(file3);
                            }
                        }
                        Collections.sort(arrayList2, new u(0));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(absolutePath);
                        vVar.f19028i = W.h(sb2, File.separator, "t");
                        File file4 = new File(vVar.f19028i);
                        if (file4.exists()) {
                            vVar.f19024c = file4.lastModified();
                        } else {
                            vVar.f19024c = ((File) H2.f(1, arrayList2)).lastModified();
                        }
                        vVar.d = new ArrayList();
                        for (File file5 : arrayList2) {
                            if (file5.length() >= 26214 && TextUtils.equals(MimeTypes.VIDEO_MP4, MimeTypeMap.getSingleton().getMimeTypeFromExtension(C2712j.J(file5)))) {
                                vVar.d.add(file5.getAbsolutePath());
                            }
                        }
                        if (vVar.d.size() != 0) {
                            vVar.e = new ArrayList(vVar.d);
                            vVar.f19025f = absolutePath;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(vVar.f19025f);
                            String str = File.separator;
                            vVar.f19026g = W.h(sb3, str, "thumb");
                            vVar.f19027h = P.f(new StringBuilder(), vVar.f19025f, str, "thumb_new");
                        }
                        if (vVar == null) {
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList, new a());
        for (v vVar2 : arrayList) {
            if (this.mItemList.size() >= 50) {
                C2712j.I(new File(vVar2.f19025f));
            } else {
                this.mItemList.add((T) vVar2);
            }
        }
        return true;
    }
}
