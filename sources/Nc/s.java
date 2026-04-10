package Nc;

import A.RunnableC0556f;
import A.W;
import A3.H2;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlogpro.vp.a;
import hf.C2712j;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends com.xiaomi.microfilm.vlog.vv.n<com.xiaomi.microfilm.vlogpro.vp.a> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    @JacocoForceIgnore
    public final void add(com.xiaomi.microfilm.vlogpro.vp.a aVar) {
        this.mItemList.add((T) aVar);
    }

    @Override // com.xiaomi.microfilm.vlog.vv.n
    public final String getWorkspaceDir() {
        return X.g.d;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    @JacocoForceIgnore
    public final void remove(com.xiaomi.microfilm.vlogpro.vp.a aVar) {
        com.xiaomi.microfilm.vlogpro.vp.a aVar2 = aVar;
        Iterator it = this.mItemList.iterator();
        while (it.hasNext()) {
            if (((com.xiaomi.microfilm.vlogpro.vp.a) it.next()).f19176a.equals(aVar2.f19176a)) {
                this.mItemList.remove(aVar2);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d A[SYNTHETIC] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean restoreWorkspace(int i10) {
        String[] strArrSplit;
        int i11;
        validWorkspaceDir();
        File[] fileArrListFiles = new File(X.g.d).listFiles();
        ArrayList<Object> arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                String absolutePath = file.getAbsolutePath();
                com.xiaomi.microfilm.vlogpro.vp.a aVar = new com.xiaomi.microfilm.vlogpro.vp.a();
                File file2 = new File(absolutePath);
                String name = file2.getName();
                try {
                    aVar.f19176a = name;
                    strArrSplit = name.split("\\_");
                } catch (Exception e) {
                    Log.w("VPWorkspaceItem", e);
                }
                if (strArrSplit == null || strArrSplit.length == 0) {
                    aVar = null;
                    if (aVar == null) {
                        arrayList.add(aVar);
                    }
                } else {
                    aVar.b = strArrSplit[0];
                    File[] fileArrListFiles2 = file2.listFiles();
                    if (fileArrListFiles2.length != 0) {
                        ArrayList<File> arrayList2 = new ArrayList();
                        for (File file3 : fileArrListFiles2) {
                            if (file3.getName().startsWith("d_")) {
                                C2712j.I(file3);
                            } else {
                                arrayList2.add(file3);
                            }
                        }
                        Collections.sort(arrayList2, new A(0));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(absolutePath);
                        aVar.d = W.h(sb2, File.separator, "t");
                        File file4 = new File(aVar.d);
                        if (file4.exists()) {
                            aVar.e = file4.lastModified();
                        } else {
                            aVar.e = ((File) H2.f(1, arrayList2)).lastModified();
                        }
                        TreeMap<Integer, a.b> treeMap = aVar.f19179g;
                        treeMap.clear();
                        for (File file5 : arrayList2) {
                            try {
                                i11 = Integer.parseInt(file5.getName().substring(0, 1));
                            } catch (Exception unused) {
                                i11 = -1;
                            }
                            if (i11 >= 0) {
                                int i12 = i11 + 1;
                                a.b bVar = treeMap.get(Integer.valueOf(i12));
                                if (bVar == null) {
                                    bVar = new a.b();
                                }
                                kotlin.jvm.internal.l.f(file5, "<this>");
                                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(C2712j.J(file5));
                                String absolutePath2 = file5.getAbsolutePath();
                                if (TextUtils.equals(MimeTypes.VIDEO_MP4, mimeTypeFromExtension)) {
                                    bVar.f19183a = absolutePath2;
                                }
                                if (TextUtils.equals("image/jpeg", mimeTypeFromExtension)) {
                                    bVar.b = absolutePath2;
                                }
                                treeMap.put(Integer.valueOf(i12), bVar);
                            }
                        }
                        if (treeMap.size() != 0) {
                            aVar.f19177c = absolutePath;
                        }
                        if (aVar == null) {
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList, new r(0));
        for (Object obj : arrayList) {
            if (this.mItemList.size() >= 50) {
                Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0556f(obj, 7));
            } else {
                this.mItemList.add((T) obj);
            }
        }
        return true;
    }
}
