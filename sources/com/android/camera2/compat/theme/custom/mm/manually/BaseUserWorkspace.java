package com.android.camera2.compat.theme.custom.mm.manually;

import A.B2;
import A.P;
import A.W;
import A.X;
import Xb.J;
import android.content.Context;
import android.text.TextUtils;
import c4.w;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.xiaomi.camera.basic.Global;
import hf.C2712j;
import io.reactivex.Observable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseUserWorkspace<W extends BaseWorkspaceItem> extends com.xiaomi.microfilm.vlog.vv.n<W> {
    public static final int ADD_MAX_COUNT = 50;
    public static final String DEFAULT_ITEM = "Default";
    public static final int MAX_COUNT = 65;
    private static final String TAG = "BaseUserWorkspace";
    protected int mFragmentHashcode;

    @Override // com.xiaomi.microfilm.vlog.vv.n, h0.AbstractC2668c
    public boolean achieveEndOfCycle() {
        return false;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public int addUserItem(W w5) {
        this.mItemList.add(0, (T) w5);
        return 0;
    }

    public abstract W createOfficialItem(int i10, Context context, int i11);

    public abstract W createOfficialItemFormParameters(int i10, String str, Context context, int i11, String[] strArr);

    public W getActiveItem() {
        for (T t10 : this.mItemList) {
            if (t10.isActive()) {
                return t10;
            }
        }
        return null;
    }

    public W getActiveItemByFile() {
        for (T t10 : this.mItemList) {
            if (t10.detectActiveByFile()) {
                return t10;
            }
        }
        return null;
    }

    public abstract String[] getDefaultSpecifiedParameters(int i10);

    public abstract String[] getEnforceParameters(int i10);

    public abstract String getFolderName();

    public abstract Class<W> getItemClass();

    public int getItemCount() {
        return this.mItemList.size();
    }

    public Observable getObservable(int i10) {
        w wVar = new w();
        wVar.f11682c = i10;
        return wVar.h(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public W getOfficialItem(String str) {
        return (W) getOfficialItem(str, null);
    }

    public String getOfficialLoadKey() {
        return null;
    }

    public abstract String getOfficialStatName(Context context, String str, long j10);

    public W getSameIdItem(String str) {
        for (T t10 : this.mItemList) {
            if (t10.mItemId.equals(str)) {
                return t10;
            }
        }
        return null;
    }

    public String getSameIdItemDisplayName(String str) {
        BaseWorkspaceItem sameIdItem = getSameIdItem(str);
        if (sameIdItem != null) {
            return sameIdItem.mDisplayName;
        }
        return null;
    }

    public String getSameParametersItemDisplayName(W w5) {
        for (T t10 : this.mItemList) {
            if (t10.sameWith(w5)) {
                return t10.mDisplayName;
            }
        }
        return null;
    }

    public int getTodayItemCount(String str) {
        int i10 = 0;
        for (T t10 : this.mItemList) {
            if (t10.mDisplayName.startsWith(str)) {
                try {
                    int i11 = Integer.parseInt(t10.mDisplayName.substring(str.length()));
                    if (i11 > i10) {
                        i10 = i11;
                    }
                } catch (NumberFormatException e) {
                    Log.e(TAG, "getTodayItemCount: " + e.getMessage(), new Object[0]);
                }
            }
        }
        return i10;
    }

    public abstract int getVersion();

    @Override // com.xiaomi.microfilm.vlog.vv.n
    public String getWorkspaceDir() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Global.getApplication().getCacheDir().getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("Workspace");
        sb2.append(str);
        sb2.append(getFolderName());
        return sb2.toString();
    }

    public String getZipOutPutDir() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Global.getApplication().getFilesDir().getAbsolutePath());
        String str = File.separator;
        X.o(sb2, str, "Share", str, "Workspace");
        sb2.append(str);
        sb2.append(getFolderName());
        return sb2.toString();
    }

    public int indexOfItem(W w5) {
        if (w5 == null) {
            return -1;
        }
        for (int i10 = 0; i10 < getList().size(); i10++) {
            if (getList().get(i10).mItemId.equals(w5.mItemId)) {
                return i10;
            }
        }
        return -1;
    }

    public abstract void loadAllOfficialItem(Context context, int i10);

    @Override // h0.AbstractC2668c
    public void onCleared() {
        rollbackData();
    }

    public abstract void onDataChanged(int i10);

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void pullNew(int i10) {
        this.mFragmentHashcode = i10;
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        String officialLoadKey = getOfficialLoadKey();
        boolean z4 = false;
        boolean z7 = true;
        if (!TextUtils.isEmpty(officialLoadKey) && !Z.a.f().g(officialLoadKey, false)) {
            z4 = true;
        }
        if (!z4) {
            if (new File(getWorkspaceDir()).exists()) {
            }
            restoreWorkspace(iB);
            if (z7) {
                return;
            }
            loadAllOfficialItem(Global.getApplication(), iB);
            return;
        }
        P.i(officialLoadKey, true);
        z7 = z4;
        restoreWorkspace(iB);
        if (z7) {
        }
    }

    public void reset(int i10) {
        if (this.mFragmentHashcode == i10) {
            rollbackData();
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    public boolean restoreWorkspace(int i10) {
        BaseWorkspaceItem baseWorkspaceItemRestoreByParseFolder;
        validWorkspaceDir();
        File[] fileArrListFiles = new File(getWorkspaceDir()).listFiles();
        ArrayList<Object> arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory() && (baseWorkspaceItemRestoreByParseFolder = BaseWorkspaceItem.restoreByParseFolder(i10, getFolderName(), getItemClass(), file.getAbsolutePath())) != null) {
                arrayList.add(baseWorkspaceItemRestoreByParseFolder);
            }
        }
        Collections.sort(arrayList, new Comparator<W>() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(W w5, W w10) {
                long j10 = w5.mLastModifiedTime;
                long j11 = w10.mLastModifiedTime;
                return j10 == j11 ? w5.mCreateTime > w10.mCreateTime ? 1 : -1 : j10 < j11 ? 1 : -1;
            }
        });
        for (Object obj : arrayList) {
            if (this.mItemList.size() < 65) {
                this.mItemList.add((T) obj);
            }
        }
        return true;
    }

    @Override // com.xiaomi.microfilm.vlog.vv.n, h0.AbstractC2668c
    public void rollbackData() {
        if (this.mItemList != null) {
            Log.d(TAG, "rollbackData finish", new Object[0]);
            this.mItemList.clear();
        }
    }

    public void setFragmentHashcode(int i10) {
        this.mFragmentHashcode = i10;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public File zipItem(W w5) {
        File file = new File(getZipOutPutDir());
        file.mkdirs();
        File file2 = new File(file, W.h(new StringBuilder(), w5.mItemId, SplitConstants.DOT_ZIP));
        if (file2.exists() && file2.length() > 50) {
            return file2;
        }
        try {
            C2712j.I(file2);
            Xb.t.k(file2);
            File file3 = new File(w5.mFolderPath);
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file2));
            try {
                J.c(zipOutputStream, file3);
                We.s sVar = We.s.f9920a;
                Eg.J.b(zipOutputStream, null);
                return file2;
            } finally {
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: add(Ljava/lang/Object;)V */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    public void add(W w5) {
        this.mItemList.add((T) w5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public W getOfficialItem(String str, String str2) {
        String strG = getFolderName() + "_official_" + str;
        if (str2 != null) {
            strG = B2.g(strG, "_", str2);
        }
        for (T t10 : this.mItemList) {
            if (t10.mIsOfficial && t10.mItemId.startsWith(strG)) {
                return t10;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: remove(Ljava/lang/Object;)V */
    @Override // com.xiaomi.microfilm.vlog.vv.n
    public void remove(W w5) {
        for (T t10 : this.mItemList) {
            if (t10 != null && t10.mItemId.equals(w5.mItemId)) {
                t10.removeSelf();
                this.mItemList.remove(t10);
                return;
            }
        }
    }
}
