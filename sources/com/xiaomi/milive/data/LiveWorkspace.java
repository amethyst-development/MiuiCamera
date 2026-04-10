package com.xiaomi.milive.data;

import Bg.l;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.trackselection.b;
import com.google.android.material.search.k;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlog.vv.n;
import hf.C2712j;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class LiveWorkspace extends n<LiveWorkspaceItem> {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$restoreWorkspace$0(LiveWorkspaceItem liveWorkspaceItem, LiveWorkspaceItem liveWorkspaceItem2) {
        return Long.compare(liveWorkspaceItem2.getLastModifiedTime(), liveWorkspaceItem.getLastModifiedTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$restoreWorkspace$1(LiveWorkspaceItem liveWorkspaceItem) {
        C2712j.I(new File(liveWorkspaceItem.getFolderPath()));
    }

    @Override // com.xiaomi.microfilm.vlog.vv.n
    public String getWorkspaceDir() {
        return Oc.a.d;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    public boolean restoreWorkspace(int i10) {
        LiveWorkspaceItem liveWorkspaceItemRestoreByParseFolder;
        File[] fileArrListFiles = new File(getWorkspaceDir()).listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        ArrayList<Object> arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory() && (liveWorkspaceItemRestoreByParseFolder = LiveWorkspaceItem.restoreByParseFolder(file.getAbsolutePath())) != null) {
                arrayList.add(liveWorkspaceItemRestoreByParseFolder);
            }
        }
        Collections.sort(arrayList, new b(2));
        for (Object obj : arrayList) {
            if (this.mItemList.size() >= 50) {
                l.u(CameraSchedulers.sCameraWorkScheduler, new k(obj, 6));
            } else {
                this.mItemList.add((T) obj);
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: add(Ljava/lang/Object;)V */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    @JacocoForceIgnore
    public void add(LiveWorkspaceItem liveWorkspaceItem) {
        this.mItemList.add((T) liveWorkspaceItem);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: remove(Ljava/lang/Object;)V */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    @JacocoForceIgnore
    public void remove(LiveWorkspaceItem liveWorkspaceItem) {
        Iterator it = this.mItemList.iterator();
        while (it.hasNext()) {
            if (((LiveWorkspaceItem) it.next()).getItemId().equals(liveWorkspaceItem.getItemId())) {
                this.mItemList.remove(liveWorkspaceItem);
                return;
            }
        }
    }
}
