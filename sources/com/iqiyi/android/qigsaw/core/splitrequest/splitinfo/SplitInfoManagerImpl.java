package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iqiyi.android.qigsaw.core.common.AbiUtil;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInfoManagerImpl implements SplitInfoManager {
    private static final String TAG = "SplitInfoManagerImpl";
    private SplitDetails mSplitDetails;
    private SplitInfoVersionManager mVersionManager;

    private static InputStream createInputStreamFromAssets(Context context, String str) {
        Resources resources = context.getResources();
        if (resources != null) {
            try {
                return resources.getAssets().open(str);
            } catch (IOException unused) {
            }
        }
        return null;
    }

    private SplitDetails createSplitDetailsForDefaultVersion(Context context, String str) {
        try {
            String str2 = SplitConstants.QIGSAW_PREFIX + str + SplitConstants.DOT_JSON;
            SplitLog.i(TAG, "Default split file name: " + str2, new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            SplitDetails splitContentsForDefaultVersion = parseSplitContentsForDefaultVersion(context, str2);
            SplitLog.i(TAG, "Cost %d mil-second to parse default split info", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return splitContentsForDefaultVersion;
        } catch (Throwable th2) {
            SplitLog.printErrStackTrace(TAG, th2, "Failed to create default split info!", new Object[0]);
            return null;
        }
    }

    private SplitDetails createSplitDetailsForNewVersion(File file) {
        try {
            SplitLog.i(TAG, "Updated split file path: " + file.getAbsolutePath(), new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            SplitDetails splitContentsForNewVersion = parseSplitContentsForNewVersion(file);
            SplitLog.i(TAG, "Cost %d mil-second to parse updated split info", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return splitContentsForNewVersion;
        } catch (Throwable th2) {
            SplitLog.printErrStackTrace(TAG, th2, "Failed to create updated split info!", new Object[0]);
            return null;
        }
    }

    private synchronized SplitDetails getOrCreateSplitDetails(Context context) {
        SplitDetails splitDetailsCreateSplitDetailsForNewVersion;
        try {
            SplitInfoVersionManager splitInfoVersionManager = getSplitInfoVersionManager();
            SplitDetails splitDetails = getSplitDetails();
            if (splitDetails == null) {
                String currentVersion = splitInfoVersionManager.getCurrentVersion();
                String defaultVersion = splitInfoVersionManager.getDefaultVersion();
                if (currentVersion != null && currentVersion.length() > 0 && currentVersion.indexOf(95) > -1) {
                    currentVersion = "5.0.0.0" + currentVersion.substring(currentVersion.indexOf(95));
                }
                if (defaultVersion != null && defaultVersion.length() > 0 && defaultVersion.indexOf(95) > -1) {
                    defaultVersion = "5.0.0.0" + defaultVersion.substring(defaultVersion.indexOf(95));
                }
                SplitLog.i(TAG, "currentVersion : %s defaultVersion : %s", currentVersion, defaultVersion);
                if (defaultVersion.equals(currentVersion)) {
                    splitDetailsCreateSplitDetailsForNewVersion = createSplitDetailsForDefaultVersion(context, defaultVersion);
                } else {
                    splitDetailsCreateSplitDetailsForNewVersion = createSplitDetailsForNewVersion(new File(splitInfoVersionManager.getRootDir(), SplitConstants.QIGSAW_PREFIX + currentVersion + SplitConstants.DOT_JSON));
                }
                splitDetails = splitDetailsCreateSplitDetailsForNewVersion;
                if (splitDetails != null) {
                    if (TextUtils.isEmpty(splitDetails.getQigsawId())) {
                        return null;
                    }
                    if (!splitDetails.verifySplitInfoListing()) {
                        return null;
                    }
                }
                this.mSplitDetails = splitDetails;
            }
            return splitDetails;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private SplitDetails getSplitDetails() {
        return this.mSplitDetails;
    }

    private SplitInfoVersionManager getSplitInfoVersionManager() {
        return this.mVersionManager;
    }

    private static SplitDetails parseSplitContentsForDefaultVersion(Context context, String str) throws JSONException, IOException {
        return parseSplitsContent(readInputStreamContent(createInputStreamFromAssets(context, str)));
    }

    private SplitDetails parseSplitContentsForNewVersion(File file) throws JSONException, IOException {
        if (file == null || !file.exists()) {
            return null;
        }
        return parseSplitsContent(readInputStreamContent(new FileInputStream(file)));
    }

    private static SplitDetails parseSplitsContent(String str) throws JSONException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i10;
        LinkedHashMap linkedHashMap;
        int i11;
        String str2;
        String str3;
        long j10;
        boolean z4;
        ArrayList arrayList4;
        ArrayList<SplitInfo.LibInfo> arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        SplitInfo.LibInfo libInfo;
        String strFindSplitPrimaryAbi;
        String str4;
        String str5;
        long j11;
        boolean z7;
        if (str == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("qigsawId");
        String strOptString2 = jSONObject.optString("appVersionName");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("abiFilters");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            arrayList = null;
        } else {
            ArrayList arrayList8 = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                arrayList8.add(jSONArrayOptJSONArray.getString(i12));
            }
            arrayList = arrayList8;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("updateSplits");
        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
            arrayList2 = null;
        } else {
            ArrayList arrayList9 = new ArrayList(jSONArrayOptJSONArray2.length());
            for (int i13 = 0; i13 < jSONArrayOptJSONArray2.length(); i13++) {
                arrayList9.add(jSONArrayOptJSONArray2.getString(i13));
            }
            arrayList2 = arrayList9;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("splitEntryFragments");
        if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
            arrayList3 = null;
        } else {
            ArrayList arrayList10 = new ArrayList(jSONArrayOptJSONArray3.length());
            for (int i14 = 0; i14 < jSONArrayOptJSONArray3.length(); i14++) {
                arrayList10.add(jSONArrayOptJSONArray3.getString(i14));
            }
            arrayList3 = arrayList10;
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("splits");
        int i15 = 0;
        while (i15 < jSONArrayOptJSONArray4.length()) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray4.getJSONObject(i15);
            boolean zOptBoolean = jSONObject2.optBoolean("builtIn");
            String strOptString3 = jSONObject2.optString(SplitConstants.KET_NAME);
            String strOptString4 = jSONObject2.optString("version");
            String strOptString5 = jSONObject2.optString("url");
            String str6 = "md5";
            String strOptString6 = jSONObject2.optString("md5");
            long jOptLong = jSONObject2.optLong("size");
            int iOptInt = jSONObject2.optInt("minSdkVersion");
            JSONArray jSONArray = jSONArrayOptJSONArray4;
            JSONArray jSONArrayOptJSONArray5 = jSONObject2.optJSONArray("nativeLibraries");
            if (jSONArrayOptJSONArray5 == null || jSONArrayOptJSONArray5.length() <= 0) {
                i10 = iOptInt;
                linkedHashMap = linkedHashMap2;
                i11 = i15;
                str2 = strOptString;
                str3 = strOptString6;
                j10 = jOptLong;
                z4 = zOptBoolean;
                arrayList4 = null;
                arrayList5 = null;
            } else {
                str2 = strOptString;
                i11 = i15;
                arrayList5 = new ArrayList(jSONArrayOptJSONArray5.length());
                linkedHashMap = linkedHashMap2;
                arrayList4 = new ArrayList(jSONArrayOptJSONArray5.length());
                i10 = iOptInt;
                int i16 = 0;
                while (i16 < jSONArrayOptJSONArray5.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray5.optJSONObject(i16);
                    JSONArray jSONArray2 = jSONArrayOptJSONArray5;
                    String strOptString7 = jSONObjectOptJSONObject.optString("abi");
                    arrayList4.add(strOptString7);
                    ArrayList arrayList11 = arrayList4;
                    JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject.optJSONArray("jniLibs");
                    ArrayList arrayList12 = new ArrayList();
                    if (jSONArrayOptJSONArray6 == null || jSONArrayOptJSONArray6.length() <= 0) {
                        str4 = str6;
                        str5 = strOptString6;
                        j11 = jOptLong;
                        z7 = zOptBoolean;
                    } else {
                        j11 = jOptLong;
                        z7 = zOptBoolean;
                        int i17 = 0;
                        while (i17 < jSONArrayOptJSONArray6.length()) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray6.optJSONObject(i17);
                            arrayList12.add(new SplitInfo.LibInfo.Lib(jSONObjectOptJSONObject2.optString("name"), jSONObjectOptJSONObject2.optString(str6), jSONObjectOptJSONObject2.optLong("size")));
                            i17++;
                            jSONArrayOptJSONArray6 = jSONArrayOptJSONArray6;
                            strOptString6 = strOptString6;
                            str6 = str6;
                        }
                        str4 = str6;
                        str5 = strOptString6;
                    }
                    arrayList5.add(new SplitInfo.LibInfo(strOptString7, arrayList12));
                    i16++;
                    jSONArrayOptJSONArray5 = jSONArray2;
                    arrayList4 = arrayList11;
                    zOptBoolean = z7;
                    jOptLong = j11;
                    strOptString6 = str5;
                    str6 = str4;
                }
                str3 = strOptString6;
                j10 = jOptLong;
                z4 = zOptBoolean;
            }
            int iOptInt2 = jSONObject2.optInt("dexNumber");
            JSONArray jSONArrayOptJSONArray7 = jSONObject2.optJSONArray("workProcesses");
            if (jSONArrayOptJSONArray7 == null || jSONArrayOptJSONArray7.length() <= 0) {
                arrayList6 = null;
            } else {
                ArrayList arrayList13 = new ArrayList(jSONArrayOptJSONArray7.length());
                for (int i18 = 0; i18 < jSONArrayOptJSONArray7.length(); i18++) {
                    arrayList13.add(jSONArrayOptJSONArray7.optString(i18));
                }
                arrayList6 = arrayList13;
            }
            JSONArray jSONArrayOptJSONArray8 = jSONObject2.optJSONArray("dependencies");
            if (jSONArrayOptJSONArray8 == null || jSONArrayOptJSONArray8.length() <= 0) {
                arrayList7 = null;
            } else {
                ArrayList arrayList14 = new ArrayList(jSONArrayOptJSONArray8.length());
                for (int i19 = 0; i19 < jSONArrayOptJSONArray8.length(); i19++) {
                    arrayList14.add(jSONArrayOptJSONArray8.optString(i19));
                }
                arrayList7 = arrayList14;
            }
            String strFindBasePrimaryAbi = AbiUtil.findBasePrimaryAbi(arrayList);
            if (arrayList4 == null || (strFindSplitPrimaryAbi = AbiUtil.findSplitPrimaryAbi(strFindBasePrimaryAbi, arrayList4)) == null) {
                libInfo = null;
            } else {
                for (SplitInfo.LibInfo libInfo2 : arrayList5) {
                    if (strFindSplitPrimaryAbi.contains(libInfo2.getAbi())) {
                        libInfo = libInfo2;
                        break;
                    }
                }
                libInfo = null;
            }
            SplitInfo splitInfo = new SplitInfo(strOptString3, strOptString2, strOptString4, strOptString5, str3, j10, z4, i10, iOptInt2, arrayList6, arrayList7, arrayList4 != null, libInfo);
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            linkedHashMap3.put(strOptString3, splitInfo);
            i15 = i11 + 1;
            jSONArrayOptJSONArray4 = jSONArray;
            linkedHashMap2 = linkedHashMap3;
            strOptString = str2;
        }
        return new SplitDetails(strOptString, strOptString2, arrayList, arrayList2, arrayList3, new SplitInfoListing(linkedHashMap2));
    }

    private static String readInputStreamContent(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                FileUtil.closeQuietly(inputStream);
                FileUtil.closeQuietly(bufferedReader);
                return sb2.toString();
            }
            sb2.append(line);
        }
    }

    public void attach(SplitInfoVersionManager splitInfoVersionManager) {
        this.mVersionManager = splitInfoVersionManager;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    @Nullable
    public SplitDetails createSplitDetailsForJsonFile(@NonNull String str) {
        File file = new File(str);
        if (file.exists()) {
            return createSplitDetailsForNewVersion(file);
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    public Collection<SplitInfo> getAllSplitInfo(Context context) {
        if (getOrCreateSplitDetails(context) != null) {
            return this.mSplitDetails.getSplitInfoListing().getSplitInfoMap().values();
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    @Nullable
    public String getBaseAppVersionName(Context context) {
        if (getOrCreateSplitDetails(context) != null) {
            return this.mSplitDetails.getAppVersionName();
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    public String getCurrentSplitInfoVersion() {
        return getSplitInfoVersionManager().getCurrentVersion();
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    @Nullable
    public String getQigsawId(Context context) {
        SplitDetails orCreateSplitDetails = getOrCreateSplitDetails(context);
        if (orCreateSplitDetails != null) {
            return orCreateSplitDetails.getQigsawId();
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    public List<String> getSplitEntryFragments(Context context) {
        SplitDetails orCreateSplitDetails = getOrCreateSplitDetails(context);
        if (orCreateSplitDetails != null) {
            return orCreateSplitDetails.getSplitEntryFragments();
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    public SplitInfo getSplitInfo(Context context, String str) {
        SplitDetails orCreateSplitDetails = getOrCreateSplitDetails(context);
        if (orCreateSplitDetails == null) {
            return null;
        }
        for (SplitInfo splitInfo : orCreateSplitDetails.getSplitInfoListing().getSplitInfoMap().values()) {
            if (splitInfo.getSplitName().equals(str)) {
                return splitInfo;
            }
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    public List<SplitInfo> getSplitInfos(Context context, Collection<String> collection) {
        SplitDetails orCreateSplitDetails = getOrCreateSplitDetails(context);
        if (orCreateSplitDetails == null) {
            return null;
        }
        Collection<SplitInfo> collectionValues = orCreateSplitDetails.getSplitInfoListing().getSplitInfoMap().values();
        ArrayList arrayList = new ArrayList(collection.size());
        for (SplitInfo splitInfo : collectionValues) {
            if (collection.contains(splitInfo.getSplitName())) {
                arrayList.add(splitInfo);
            }
        }
        return arrayList;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    @Nullable
    public List<String> getUpdateSplits(Context context) {
        SplitDetails orCreateSplitDetails = getOrCreateSplitDetails(context);
        if (orCreateSplitDetails != null) {
            return orCreateSplitDetails.getUpdateSplits();
        }
        return null;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager
    public boolean updateSplitInfoVersion(Context context, String str, File file) {
        SplitInfoVersionManager splitInfoVersionManager = getSplitInfoVersionManager();
        if (str != null && str.length() > 0 && str.indexOf(95) > -1) {
            str = "5.0.0.0" + str.substring(str.indexOf(95));
        }
        return splitInfoVersionManager.updateVersion(context, str, file);
    }
}
