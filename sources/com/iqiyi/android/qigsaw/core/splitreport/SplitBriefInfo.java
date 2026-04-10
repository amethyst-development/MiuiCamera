package com.iqiyi.android.qigsaw.core.splitreport;

import A.S;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class SplitBriefInfo {
    public static final int ALREADY_INSTALLED = 2;
    public static final int FIRST_INSTALLED = 1;
    public static final int UNKNOWN = 0;
    public final boolean builtIn;
    private int installFlag = 0;
    public final String splitName;
    public final String version;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SplitBriefInfo(@NonNull String str, @NonNull String str2, boolean z4) {
        this.splitName = str;
        this.version = str2;
        this.builtIn = z4;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SplitBriefInfo)) {
            return false;
        }
        SplitBriefInfo splitBriefInfo = (SplitBriefInfo) obj;
        if (this.splitName.equals(splitBriefInfo.splitName) && this.version.equals(splitBriefInfo.version) && this.builtIn == splitBriefInfo.builtIn) {
            return true;
        }
        return super.equals(obj);
    }

    public int getInstallFlag() {
        return this.installFlag;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setInstallFlag(int i10) {
        this.installFlag = i10;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("{\"splitName\":\"");
        sb2.append(this.splitName);
        sb2.append("\",\"version\":\"");
        sb2.append(this.version);
        sb2.append("\",\"builtIn\":");
        return S.j(sb2, this.builtIn, "}");
    }
}
