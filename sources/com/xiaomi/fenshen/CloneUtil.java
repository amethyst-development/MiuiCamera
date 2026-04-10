package com.xiaomi.fenshen;

import A.N;
import Mf.f;
import P9.B;
import Z.a;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import e0.q;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;
import org.json.JSONException;
import org.json.JSONObject;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public class CloneUtil {
    private static final String APU_ASSET_FILE_NAME = "apu_model.json";
    public static final String DEFAULT_VERSION = "v_default";
    private static final String SNPE_ASSET_FILE_NAME = "snpe_model.json";
    private static final String TAG = "CloneUtil";

    private static String convertStreamToString(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void extractRawTo(Context context, String str, File file) {
        FileOutputStream fileOutputStream;
        byte[] bArr;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        String strG = B.g(-1898253120, "\uf4a4\uf4a5\uf4a6\uf4a1\uf4b5\uf4ac\uf4b4");
        String cloneModelVersion = getCloneModelVersion(FenShenCam.IS_MTK_PLATFORM, strG);
        if (file.exists()) {
            q qVarF = a.f();
            if (qVarF.e("pref_clone_model_version")) {
                String strL = qVarF.l("pref_clone_model_version", "");
                if (strL.equals(cloneModelVersion)) {
                    Log.d(TAG, "ignore extractRawTo, file exists and matched", new Object[0]);
                    return;
                }
                Log.w("DataItemGlobal", N.g("matchCloneModelVersion, pref version ", strL, ", asset version = ", cloneModelVersion), new Object[0]);
            }
        }
        Log.d(TAG, f.e(file, new StringBuilder("extractRawTo ")), new Object[0]);
        try {
            InputStream inputStreamOpen = context.getApplicationContext().getAssets().open(strG + File.separator + str);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bArr = new byte[Data.MAX_DATA_BYTES];
                } finally {
                }
            } finally {
            }
            while (true) {
                int i10 = inputStreamOpen.read(bArr);
                if (i10 <= 0) {
                    q qVarF2 = a.f();
                    qVarF2.f();
                    qVarF2.q("pref_clone_model_version", cloneModelVersion);
                    qVarF2.b();
                    Log.d("DataItemGlobal", "updateCloneModelVersion " + cloneModelVersion, new Object[0]);
                    fileOutputStream.close();
                    inputStreamOpen.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e) {
            throw new IllegalStateException("extract raw file failed", e);
        }
    }

    private static String getAssetCache(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            InputStream inputStreamOpen = context.getApplicationContext().getAssets().open(str2 + File.separator + str);
            try {
                String strConvertStreamToString = convertStreamToString(inputStreamOpen);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return strConvertStreamToString;
            } finally {
            }
        } catch (IOException unused) {
            Log.w(TAG, "open file failed, use default v_default", new Object[0]);
            return "";
        }
    }

    public static String getCloneModelVersion(boolean z4, String str) {
        String assetCache = getAssetCache(z4 ? APU_ASSET_FILE_NAME : SNPE_ASSET_FILE_NAME, Global.getApplication(), str);
        if (TextUtils.isEmpty(assetCache)) {
            return DEFAULT_VERSION;
        }
        try {
            Object obj = new JSONObject(assetCache).get("version");
            if (obj == null) {
                return DEFAULT_VERSION;
            }
            String string = obj.toString();
            return TextUtils.isEmpty(string) ? DEFAULT_VERSION : string;
        } catch (JSONException unused) {
            Log.w(TAG, "getCloneModelVersion parse json failed, use default v_default", new Object[0]);
            return DEFAULT_VERSION;
        }
    }

    public static void initResources(Context context) {
        Log.d(TAG, "initResources E", new Object[0]);
        File filesDir = context.getFilesDir();
        filesDir.mkdirs();
        if (FenShenCam.IS_MTK_PLATFORM) {
            extractRawTo(context, "photo_b384_384_version1_apu_20200508.bin", new File(filesDir, "photo_b384_384_version1_apu_20200508.bin"));
        } else {
            extractRawTo(context, "xseg2_dlc", new File(filesDir, "xseg2.dlc"));
        }
        Log.d(TAG, "initResources X", new Object[0]);
    }
}
