package com.android.camera.resource;

import A3.H2;
import Xb.t;
import android.os.Parcelable;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseResourceItem implements Parcelable {
    public String baseArchivesFolder;
    private transient int currentLoadState = 0;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f15870id;
    public transient int index;
    public String mZipPath;
    public String uri;
    public int versionCode;

    public abstract void fillDetailData(JSONObject jSONObject);

    public int getCurrentState() {
        return this.currentLoadState;
    }

    public String getDownloadUrl() {
        return this.uri;
    }

    public abstract String getIDPrefix();

    public abstract void onDecompressFailed(String str, String str2);

    public abstract void onDecompressFinished(String str, boolean z4);

    public void onUpToDate(String str) {
        StringBuilder sbI = H2.i(str, "v_");
        sbI.append(this.versionCode);
        t.k(new File(sbI.toString()));
    }

    public abstract void parseSummaryData(JSONObject jSONObject, int i10);

    public void setState(int i10) {
        this.currentLoadState = i10;
    }

    public abstract boolean simpleVerification(String str);

    @JacocoForceIgnore
    public boolean versionVerification(String str) {
        return new File(str, "v_" + this.versionCode).exists();
    }
}
