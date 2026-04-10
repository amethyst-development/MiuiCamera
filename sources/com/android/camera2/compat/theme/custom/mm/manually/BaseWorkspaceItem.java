package com.android.camera2.compat.theme.custom.mm.manually;

import A.N2;
import A.P;
import A.W;
import A3.H2;
import W9.a;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import b0.B0;
import b0.C1317p0;
import b0.C1320r0;
import b0.C1329w;
import b0.P0;
import b0.R0;
import b0.T0;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import g0.C2619b;
import hf.C2712j;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseWorkspaceItem implements Serializable {
    protected static final String ACTIVE_MARKED = "ac";
    protected static final String DELETE_MARKED = "d_";
    public static final String OFFICIAL_DEVICE_NAME = "official";
    protected static final String PREFIX_PARAMETER = "p_";
    protected static final String PREFIX_VERSION = "v_";
    public static final String SPEDIFIED_VALUE_BYPASS = "BYPASS";
    protected static final String TIME_MARKED = "t";
    public boolean isTransient;
    public String mActiveUpdatePath;
    protected List<com.android.camera.data.data.c> mComponentDataList;
    public long mCreateTime;
    protected HashMap<String, String> mDataItems;
    public String mDevice;
    public String mDisplayName;
    private String mFolderName;
    public String mFolderPath;
    protected boolean mIsActive;
    public boolean mIsOfficial;
    public String mItemId;
    public long mLastModifiedTime;
    protected HashMap<String, String> mLastParameters;
    public transient boolean mMarked;
    public boolean mShowMenu;
    public String mTimeUpdatePath;
    public int mVersion;

    private String[] checkValueValidAndGet(String[] strArr, int i10) {
        Iterator<com.android.camera.data.data.c> it = this.mComponentDataList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.android.camera.data.data.c next = it.next();
            if (strArr[0].equals(next.getKey(i10))) {
                if (!next.checkValueValid(i10, strArr[1]) && !SPEDIFIED_VALUE_BYPASS.equals(strArr[1])) {
                    strArr[1] = next.getDefaultValue(i10);
                }
            }
        }
        return strArr;
    }

    public static final <T extends BaseWorkspaceItem> T create(@NonNull Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException unused) {
            Log.e("newInstanceError", W.c(cls, "Cannot create an instance of "), new Object[0]);
            return null;
        } catch (InstantiationException unused2) {
            Log.e("newInstanceError", W.c(cls, "Cannot create an instance of "), new Object[0]);
            return null;
        }
    }

    public static final <T extends BaseWorkspaceItem> T createFromComponents(String str, @NonNull Class<T> cls, int i10) {
        T t10 = (T) create(cls);
        t10.setFolderName(str);
        t10.declareComponentList(i10);
        t10.restoreFormComponents(i10);
        return t10;
    }

    public static final <T extends BaseWorkspaceItem> T createNew(String str, @NonNull Class<T> cls, String str2, String str3, Context context, String[] strArr, int i10) {
        T t10 = (T) create(cls);
        t10.setFolderName(str);
        t10.init(str2, str3);
        t10.declareComponentList(i10);
        t10.saveValuesToFileWithComponentValues(i10, strArr);
        return t10;
    }

    public static final <T extends BaseWorkspaceItem> T createOfficialItem(String str, @NonNull Class<T> cls, String str2, boolean z4, String str3, String str4, Context context, int i10, boolean z7, String[] strArr) {
        T t10 = (T) create(cls);
        t10.setFolderName(str);
        t10.isTransient = z4;
        t10.init(str2, str4);
        t10.mItemId = t10.getFolderName() + "_official_" + str3 + "_" + str4;
        t10.mCreateTime = Long.parseLong(str3);
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str2);
        String str5 = File.separator;
        sbG.append(str5);
        sbG.append(t10.mItemId);
        t10.mFolderPath = sbG.toString();
        t10.mTimeUpdatePath = P.f(new StringBuilder(), t10.mFolderPath, str5, TIME_MARKED);
        t10.mActiveUpdatePath = P.f(new StringBuilder(), t10.mFolderPath, str5, ACTIVE_MARKED);
        t10.declareComponentList(i10);
        File file = new File(t10.mFolderPath);
        if (file.exists()) {
            C2712j.I(file);
        }
        t10.saveValuesToFileWithParameters(i10, strArr, z7);
        t10.mIsOfficial = true;
        return t10;
    }

    public static final <T extends BaseWorkspaceItem> T createOrLoadDefault(String str, @NonNull Class<T> cls, String str2, String str3, boolean z4, int i10, boolean z7, String[] strArr, boolean z10) {
        T t10 = (T) create(cls);
        t10.setFolderName(str);
        t10.init(str2, str3);
        t10.mItemId = str3;
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str2);
        String str4 = File.separator;
        sbG.append(str4);
        sbG.append(t10.mItemId);
        t10.mFolderPath = sbG.toString();
        t10.mTimeUpdatePath = P.f(new StringBuilder(), t10.mFolderPath, str4, TIME_MARKED);
        t10.mActiveUpdatePath = P.f(new StringBuilder(), t10.mFolderPath, str4, ACTIVE_MARKED);
        t10.isTransient = true;
        t10.declareComponentList(i10);
        if (!z10) {
            t10.saveValuesToFileWithParameters(i10, strArr, z7);
        } else if (!z4 || !t10.restoreParametersFromFolder(i10, t10.mFolderPath)) {
            t10.clear();
            t10.saveValuesToFileWithComponentValues(i10, null);
        }
        return t10;
    }

    public static final String[] getFolderNameInfo(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit == null || strArrSplit.length < 4) {
            return null;
        }
        return strArrSplit;
    }

    public static final String[] getKeyAndValue(String str) {
        String strSubstring = str.substring(2);
        int iLastIndexOf = str.lastIndexOf(getParameterSplit());
        return new String[]{strSubstring.substring(0, iLastIndexOf - 2), strSubstring.substring(iLastIndexOf - 1)};
    }

    public static final String getParameterSplit() {
        return "_";
    }

    public static final <T extends BaseWorkspaceItem> T restoreByParseFolder(int i10, String str, @NonNull Class<T> cls, String str2) {
        T t10 = (T) create(cls);
        t10.setFolderName(str);
        if (t10.restoreFromFolder(i10, str2)) {
            return t10;
        }
        return null;
    }

    public void changeFolderName(String str, String str2) {
        this.mDisplayName = str2;
        String str3 = this.mItemId;
        if (str3 != null) {
            this.mDevice = str3.split("_")[1];
        }
        this.mItemId = getFolderName() + "_" + this.mDevice + "_" + this.mCreateTime + "_" + this.mDisplayName;
        File file = new File(this.mFolderPath);
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        String str4 = File.separator;
        sbG.append(str4);
        sbG.append(this.mItemId);
        this.mFolderPath = sbG.toString();
        this.mTimeUpdatePath = P.f(new StringBuilder(), this.mFolderPath, str4, TIME_MARKED);
        this.mActiveUpdatePath = P.f(new StringBuilder(), this.mFolderPath, str4, ACTIVE_MARKED);
        file.renameTo(new File(this.mFolderPath));
    }

    public void clear() {
        Xb.t.c(this.mFolderPath);
    }

    public boolean compareComponents(int i10, boolean z4) {
        declareComponentList(i10);
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Iterator<com.android.camera.data.data.c> it = this.mComponentDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    com.android.camera.data.data.c next = it.next();
                    String key2 = next.getKey(i10);
                    if (z4) {
                        if (key.equals(key2) && !SPEDIFIED_VALUE_BYPASS.equals(value)) {
                            if (!value.equals(next.getComponentValue(i10))) {
                                return false;
                            }
                        }
                    } else if (key2.startsWith(key) && !SPEDIFIED_VALUE_BYPASS.equals(value)) {
                        if (!value.equals(next.getComponentValue(i10))) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public void confirmOperation() {
    }

    public abstract void declareComponentList(int i10);

    public boolean detectActiveByFile() {
        return new File(this.mActiveUpdatePath).exists();
    }

    public boolean fileExists() {
        return new File(this.mFolderPath).exists();
    }

    public void getComponentConfigCvType(int i10, List<SpaceDataItem> list, String str) {
        C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
        if (str.equals(c1329w.getKey(i10))) {
            SpaceDataItem spaceDataItem = new SpaceDataItem(str, 0, 0, "");
            String string = Global.getApplication().getString(c1329w.getValueDisplayString(i10, this.mDataItems.get(str)));
            spaceDataItem.mValueName = string;
            spaceDataItem.mContentDescription = getDescription(O9.f.config_name_photography_style, string);
            if (spaceDataItem.mValueName.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                spaceDataItem.mValueIcon = MiThemeCompat.getImpl().getOperationManual().getCvTypeRes(R.drawable.ic_workspace_cvtype_item_2_top_mm);
            } else {
                spaceDataItem.mValueIcon = MiThemeCompat.getImpl().getOperationManual().getCvTypeRes(R.drawable.ic_workspace_cvtype_item_1_top_mm);
            }
            list.add(spaceDataItem);
        }
    }

    public List<com.android.camera.data.data.c> getComponentDataList(int i10) {
        declareComponentList(i10);
        return this.mComponentDataList;
    }

    public void getComponentManuallyColorSubTemperature(int i10, List<SpaceDataItem> list, String str) {
        ((C1317p0) Z.a.a().v(C1317p0.class)).getClass();
        if (str.equals("pref_qc_camera_style_color_temp_key")) {
            C1320r0 c1320r0 = (C1320r0) Z.a.a().v(C1320r0.class);
            SpaceDataItem spaceDataItem = new SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mKeyIcon = R.drawable.ic_manual_picturestyle_color_tone;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.mDataItems.get(str));
            sb2.append("/");
            HashMap<String, String> map = this.mDataItems;
            c1320r0.getClass();
            sb2.append(map.get("pref_qc_camera_style_color_tone_key"));
            spaceDataItem.mValueName = sb2.toString();
            int i11 = O9.f.tv_picturestyle_custom_color_temperature;
            int i12 = O9.f.tv_picturestyle_custom_color_tune;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i11 == 0 ? "" : Global.getApplication().getString(i11));
            sb3.append(i12 != 0 ? Global.getApplication().getString(i12) : "");
            sb3.append(spaceDataItem.mValueName);
            spaceDataItem.mContentDescription = sb3.toString();
            list.add(spaceDataItem);
        }
    }

    public void getComponentManuallyEV(int i10, List<SpaceDataItem> list, String str) {
        SpaceDataItem spaceDataItem;
        if (str.equals(((B0) Z.a.a().v(B0.class)).getKey(i10))) {
            if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                spaceDataItem = new SpaceDataItem(str, Global.getApplication().getResources().getString(O9.f.pref_camera_manually_exposure_value_abbr), "", false);
            } else {
                spaceDataItem = new SpaceDataItem(str, 0, 0, "");
                spaceDataItem.mKeyIcon = R.drawable.ic_workspace_ev;
            }
            String strG = this.mDataItems.get(str);
            if (Float.valueOf(strG).floatValue() > 0.0f) {
                strG = N2.g("+", strG);
            }
            spaceDataItem.mValueName = strG;
            spaceDataItem.mContentDescription = getDescription(O9.f.parameter_exposure_title, strG);
            list.add(spaceDataItem);
        }
    }

    public void getComponentManuallyTexture(int i10, List<SpaceDataItem> list, String str) {
        ((P0) Z.a.a().v(P0.class)).getClass();
        if (str.equals("pref_qc_camera_style_texture_key")) {
            SpaceDataItem spaceDataItem = new SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mKeyIcon = MiThemeCompat.getImpl().getOperationManual().getPictureStyleRes(R.drawable.ic_manual_picturestyle_texture_mini);
            String str2 = this.mDataItems.get(str);
            spaceDataItem.mValueName = str2;
            spaceDataItem.mContentDescription = getDescription(O9.f.pref_camera_sharpness_title, str2);
            list.add(spaceDataItem);
        }
    }

    public void getComponentManuallyTone(int i10, List<SpaceDataItem> list, String str) {
        ((R0) Z.a.a().v(R0.class)).getClass();
        if (str.equals("pref_qc_camera_style_tone_key")) {
            SpaceDataItem spaceDataItem = new SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mKeyIcon = MiThemeCompat.getImpl().getOperationManual().getPictureStyleRes(R.drawable.ic_manual_picturestyle_tone_mini);
            String str2 = this.mDataItems.get(str);
            spaceDataItem.mValueName = str2;
            spaceDataItem.mContentDescription = getDescription(O9.f.pref_camera_contrast_title, str2);
            list.add(spaceDataItem);
        }
    }

    public void getComponentManuallyVibrance(int i10, List<SpaceDataItem> list, String str) {
        ((T0) Z.a.a().v(T0.class)).getClass();
        if (str.equals("pref_qc_camera_style_vibrance_key")) {
            SpaceDataItem spaceDataItem = new SpaceDataItem(str, 0, 0, "");
            spaceDataItem.mKeyIcon = MiThemeCompat.getImpl().getOperationManual().getPictureStyleRes(R.drawable.ic_manual_picturestyle_vibrance_mini);
            String str2 = this.mDataItems.get(str);
            spaceDataItem.mValueName = str2;
            spaceDataItem.mContentDescription = getDescription(O9.f.tv_picturestyle_custom_vibrance, str2);
            list.add(spaceDataItem);
        }
    }

    public abstract int getCurrentVersion();

    public String getDescription(int i10, String str) {
        if (i10 <= 0) {
            return str;
        }
        return Global.getApplication().getResources().getString(i10) + str;
    }

    public List<SpaceDataItem> getDetailDataList(int i10) {
        return null;
    }

    public int getDisplayTittleFromParametersOrDefault(com.android.camera.data.data.c cVar, int i10) {
        declareComponentList(i10);
        String key = cVar.getKey(i10);
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            if (key.equals(entry.getKey())) {
                return cVar.getValueDisplayString(i10, entry.getValue());
            }
        }
        return cVar.getValueDisplayString(i10, cVar.getDefaultValue(i10));
    }

    public String getFolderName() {
        String str = this.mFolderName;
        if (str != null) {
            return str;
        }
        throw new RuntimeException("workspace item unknown folder name");
    }

    public String getKeyFromParametersMatchStart(String str) {
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            if (str.startsWith(entry.getKey())) {
                return entry.getKey();
            }
        }
        return null;
    }

    public void getPanelComponentConfigCvType(int i10, List<SpaceDataItem> list, String str) {
        if (str.equals(((C1329w) Z.a.a().v(C1329w.class)).getKey(i10))) {
            SpaceDataItem spaceDataItem = new SpaceDataItem(str, 0, 0, "");
            if (this.mDataItems.get(str).equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                spaceDataItem.mValueIcon = R.drawable.ic_workspace_cvtype_item_2_top_mm;
            } else {
                spaceDataItem.mValueIcon = R.drawable.ic_workspace_cvtype_item_1_top_mm;
            }
            spaceDataItem.mContentDescription = getDescription(O9.f.config_name_photography_style, spaceDataItem.mValueName);
            list.add(spaceDataItem);
        }
    }

    public abstract String getTag();

    public String getValueFromParameters(String str) {
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            if (str.equals(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    public String getValueFromParametersMatchStart(String str) {
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            if (str.startsWith(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    public String getValueFromParametersOrDefaultValue(com.android.camera.data.data.c cVar, int i10) {
        String key = cVar.getKey(i10);
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            if (key.equals(entry.getKey())) {
                return entry.getValue();
            }
        }
        return cVar.getDefaultValue(i10);
    }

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

    public List<SpaceDataItem> getpanelGridDataList(int i10) {
        return null;
    }

    public void init(String str, String str2) {
        this.mDataItems = new HashMap<>();
        this.mLastParameters = new HashMap<>();
        this.mDevice = C3594c.f29858a;
        this.mCreateTime = System.currentTimeMillis();
        this.mDisplayName = str2;
        this.mItemId = getFolderName() + "_" + this.mDevice + "_" + this.mCreateTime + "_" + this.mDisplayName;
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        String str3 = File.separator;
        sbG.append(str3);
        sbG.append(this.mItemId);
        this.mFolderPath = sbG.toString();
        this.mTimeUpdatePath = P.f(new StringBuilder(), this.mFolderPath, str3, TIME_MARKED);
        this.mActiveUpdatePath = P.f(new StringBuilder(), this.mFolderPath, str3, ACTIVE_MARKED);
    }

    public boolean isActive() {
        return this.mIsActive;
    }

    public boolean isShowMenu() {
        return this.mShowMenu;
    }

    public boolean isWorkspaceActive(String str, int i10, C2619b c2619b) {
        if (!new File(getWorkspaceDir()).exists()) {
            return false;
        }
        String folderName = getFolderName();
        for (com.android.camera.data.data.c cVar : getComponentDataList(i10)) {
            StringBuilder sbG = androidx.constraintlayout.core.a.g(folderName);
            sbG.append(cVar.getKey(i10));
            String strL = c2619b.l(sbG.toString(), "");
            if (!SPEDIFIED_VALUE_BYPASS.equals(strL) && (TextUtils.isEmpty(strL) || !strL.equals(cVar.getComponentValue(i10)))) {
                return false;
            }
        }
        return true;
    }

    public void removeSelf() {
        if (!this.isTransient && new File(this.mFolderPath).exists()) {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem.1
                @Override // java.lang.Runnable
                public void run() {
                    File file = new File(BaseWorkspaceItem.this.mFolderPath);
                    if (file.exists()) {
                        C2712j.I(file);
                    }
                }
            });
        }
    }

    public void restoreFormComponents(int i10) {
        this.isTransient = true;
        this.mDataItems = new HashMap<>();
        for (com.android.camera.data.data.c cVar : this.mComponentDataList) {
            this.mDataItems.put(cVar.getKey(i10), cVar.getComponentValue(i10));
        }
    }

    public boolean restoreFromFolder(int i10, String str) {
        String strSubstring = str.substring(str.lastIndexOf(File.separator) + 1);
        try {
            String[] folderNameInfo = getFolderNameInfo(strSubstring);
            if (folderNameInfo != null && folderNameInfo[0].equals(getFolderName())) {
                this.mItemId = strSubstring;
                this.mDevice = folderNameInfo[1];
                this.mCreateTime = Long.parseLong(folderNameInfo[2]);
                this.mDisplayName = strSubstring.substring(folderNameInfo[0].length() + folderNameInfo[1].length() + folderNameInfo[2].length() + 3);
                if (this.mDevice.equals(OFFICIAL_DEVICE_NAME)) {
                    this.mIsOfficial = true;
                }
                return restoreParametersFromFolder(i10, str);
            }
            return false;
        } catch (Exception e) {
            Log.w(getTag(), e);
            return false;
        }
    }

    public boolean restoreParametersFromFolder(int i10, String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.getName().startsWith(DELETE_MARKED)) {
                C2712j.I(file);
            } else {
                arrayList.add(file);
            }
        }
        this.mTimeUpdatePath = W.h(androidx.constraintlayout.core.a.g(str), File.separator, TIME_MARKED);
        File file2 = new File(this.mTimeUpdatePath);
        if (file2.exists()) {
            this.mLastModifiedTime = file2.lastModified();
        } else {
            this.mLastModifiedTime = ((File) H2.f(1, arrayList)).lastModified();
        }
        this.mDataItems = new HashMap<>();
        boolean z4 = (this.mIsOfficial || C3594c.f29858a.equals(this.mDevice)) ? false : true;
        declareComponentList(i10);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String name = ((File) it.next()).getName();
            if (name.startsWith(PREFIX_PARAMETER)) {
                String[] keyAndValue = getKeyAndValue(name);
                if (z4) {
                    keyAndValue = checkValueValidAndGet(keyAndValue, i10);
                }
                this.mDataItems.put(keyAndValue[0], keyAndValue[1]);
            } else if (name.startsWith(PREFIX_VERSION)) {
                this.mVersion = Integer.parseInt(name.split("_")[1]);
            }
        }
        if (this.mDataItems.size() == 0) {
            return false;
        }
        if (this.mComponentDataList.size() > this.mDataItems.size()) {
            for (com.android.camera.data.data.c cVar : this.mComponentDataList) {
                String key = cVar.getKey(i10);
                Iterator<Map.Entry<String, String>> it2 = this.mDataItems.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        this.mDataItems.put(key, cVar.getDefaultValue(i10));
                        break;
                    }
                    if (key.startsWith(it2.next().getKey())) {
                        break;
                    }
                }
            }
        }
        this.mActiveUpdatePath = W.h(androidx.constraintlayout.core.a.g(str), File.separator, ACTIVE_MARKED);
        this.mIsActive = detectActiveByFile();
        this.mLastParameters = new HashMap<>(this.mDataItems);
        this.mFolderPath = str;
        return true;
    }

    public void restoreValuesFromParameters(int i10, a.InterfaceC0129a interfaceC0129a, boolean z4) {
        declareComponentList(i10);
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            Iterator<com.android.camera.data.data.c> it = this.mComponentDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    com.android.camera.data.data.c next = it.next();
                    String key = next.getKey(i10);
                    if (z4) {
                        if (entry.getKey().equals(key)) {
                            if (!SPEDIFIED_VALUE_BYPASS.equals(entry.getValue())) {
                                next.setComponentValue(i10, entry.getValue());
                            }
                            ((T9.a) interfaceC0129a).q(getFolderName() + key, entry.getValue());
                            LogU.i(getTag(), "restoreValuesFromDataItems: key = " + entry.getKey() + " value = " + entry.getValue());
                        }
                    } else if (key.startsWith(entry.getKey())) {
                        if (!SPEDIFIED_VALUE_BYPASS.equals(entry.getValue())) {
                            next.setComponentValue(i10, entry.getValue());
                        }
                        ((T9.a) interfaceC0129a).q(getFolderName() + key, entry.getValue());
                        LogU.i(getTag(), "restoreValuesFromDataItems: key = " + entry.getKey() + " value = " + entry.getValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean sameWith(BaseWorkspaceItem baseWorkspaceItem) {
        int i10 = 0;
        for (Map.Entry<String, String> entry : this.mDataItems.entrySet()) {
            for (Map.Entry<String, String> entry2 : baseWorkspaceItem.mDataItems.entrySet()) {
                if (!entry2.getKey().equals(entry.getKey()) || !entry2.getValue().equals(entry.getValue())) {
                }
            }
            return false;
        }
        return i10 == this.mDataItems.size();
    }

    public void saveValuesToData(int i10, String str, String str2) {
        String str3 = this.mDataItems.get(str);
        this.mDataItems.put(str, str2);
        File file = new File(this.mFolderPath, PREFIX_PARAMETER + str + getParameterSplit() + str3);
        if (file.exists()) {
            file.delete();
        }
    }

    public void saveValuesToFileWithComponentValues(int i10, String[] strArr) {
        String componentValue;
        try {
            File file = new File(this.mFolderPath);
            if (!file.exists()) {
                file.mkdirs();
            }
            for (com.android.camera.data.data.c cVar : this.mComponentDataList) {
                String key = cVar.getKey(i10);
                if (strArr != null) {
                    for (String str : strArr) {
                        String[] keyAndValue = getKeyAndValue(str);
                        if (key.equals(keyAndValue[0])) {
                            componentValue = keyAndValue[1];
                            break;
                        }
                    }
                    componentValue = null;
                } else {
                    componentValue = null;
                }
                if (componentValue == null) {
                    componentValue = cVar.getComponentValue(i10);
                }
                String str2 = PREFIX_PARAMETER + key + getParameterSplit() + componentValue;
                this.mDataItems.put(key, componentValue);
                new File(this.mFolderPath, str2).createNewFile();
            }
            updateTimeAndVersion();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveValuesToFileWithNewValue(int i10, String str, String str2) {
        String str3 = this.mDataItems.get(str);
        this.mDataItems.put(str, str2);
        File file = new File(this.mFolderPath, PREFIX_PARAMETER + str + getParameterSplit() + str3);
        File file2 = new File(this.mFolderPath, PREFIX_PARAMETER + str + getParameterSplit() + str2);
        if (file.exists()) {
            file.renameTo(file2);
            return;
        }
        try {
            file2.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveValuesToFileWithParameters(int i10, String[] strArr, boolean z4) {
        String defaultValue;
        try {
            File file = new File(this.mFolderPath);
            if (!file.exists()) {
                file.mkdirs();
            }
            for (com.android.camera.data.data.c cVar : this.mComponentDataList) {
                String key = cVar.getKey(i10);
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        defaultValue = null;
                        break;
                    }
                    String[] keyAndValue = getKeyAndValue(strArr[i11]);
                    String str = keyAndValue[0];
                    defaultValue = keyAndValue[1];
                    if (!z4) {
                        if (key.startsWith(str)) {
                            key = str;
                            break;
                        }
                        i11++;
                    } else if (str.equals(key)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (defaultValue != null) {
                    defaultValue = (String) cVar.getComponentValueJudgeSelect(i10, defaultValue).second;
                } else if (cVar.autoFillDefaultValueIfNotFound()) {
                    defaultValue = cVar.getDefaultValue(i10);
                }
                if (defaultValue != null) {
                    this.mDataItems.put(key, defaultValue);
                    new File(this.mFolderPath, PREFIX_PARAMETER + key + getParameterSplit() + defaultValue).createNewFile();
                }
            }
            updateTimeAndVersion();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void setActiveAndSaveStatus(boolean z4) {
        this.mIsActive = z4;
        if (this.isTransient) {
            return;
        }
        File file = new File(this.mActiveUpdatePath);
        if (!z4) {
            this.mShowMenu = false;
            C2712j.I(file);
        } else {
            if (file.exists()) {
                return;
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                Log.e(getTag(), "setActiveAndSaveStatus filePath = " + this.mActiveUpdatePath, e);
                throw new RuntimeException(e);
            }
        }
    }

    public void setActiveWithoutSaveStatus(boolean z4) {
        this.mIsActive = z4;
    }

    public void setFolderName(String str) {
        this.mFolderName = str;
    }

    public void setShowMenu(boolean z4) {
        this.mShowMenu = z4;
    }

    public void setValuesWithReference(String[] strArr) {
        for (String str : strArr) {
            String[] keyAndValue = getKeyAndValue(str);
            this.mDataItems.put(keyAndValue[0], keyAndValue[1]);
        }
    }

    public void undo() {
    }

    public void updateTimeAndVersion() throws IOException {
        File file = new File(this.mTimeUpdatePath);
        if (file.exists()) {
            C2712j.I(file);
        }
        File file2 = new File(this.mFolderPath + File.separator + PREFIX_VERSION + getCurrentVersion());
        if (file2.exists()) {
            C2712j.I(file2);
        }
        file.createNewFile();
        file2.createNewFile();
    }

    public class SpaceDataItem {
        public String mContentDescription;
        public String mDisplayName;
        public String mDisplayNameId;
        public String mId;
        public boolean mIsAuto;

        @DrawableRes
        public int mKeyIcon;
        public String mKeyName;

        @DrawableRes
        public int mLightKeyIcon;
        public String mStringResUrl;
        public String mValue;

        @DrawableRes
        public int mValueIcon;
        public String mValueName;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public SpaceDataItem(String str, @DrawableRes int i10, @DrawableRes int i11, String str2) {
            this.mId = str;
            this.mKeyIcon = i10;
            this.mValueIcon = i11;
            this.mValueName = str2;
            this.mContentDescription = str2;
        }

        public SpaceDataItem(String str, String str2, String str3, boolean z4) {
            this.mId = str;
            this.mKeyName = str2;
            this.mValueName = str3;
            this.mContentDescription = str3;
            this.mIsAuto = z4;
        }
    }
}
