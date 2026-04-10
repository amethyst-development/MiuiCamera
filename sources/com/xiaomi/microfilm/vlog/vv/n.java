package com.xiaomi.microfilm.vlog.vv;

import com.android.camera.jacoco.JacocoForceIgnore;
import h0.AbstractC2668c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n<T> extends AbstractC2668c {
    private static final String TAG = "ProcessingWorkspace";
    protected List<T> mItemList = new ArrayList();

    @Override // h0.AbstractC2668c
    public boolean achieveEndOfCycle() {
        return false;
    }

    public abstract void add(T t10);

    public final List<T> getList() {
        return this.mItemList;
    }

    public abstract String getWorkspaceDir();

    public boolean isEmpty() {
        return this.mItemList.isEmpty();
    }

    public abstract void remove(T t10);

    public abstract boolean restoreWorkspace(int i10);

    @Override // h0.AbstractC2668c
    public void rollbackData() {
    }

    @JacocoForceIgnore
    public final void validWorkspaceDir() {
        File file = new File(getWorkspaceDir());
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (file.exists()) {
            return;
        }
        Xb.t.j(getWorkspaceDir());
    }
}
