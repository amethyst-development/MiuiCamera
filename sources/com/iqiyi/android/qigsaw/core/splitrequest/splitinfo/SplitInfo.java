package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitInfo {
    private final String appVersion;
    private final boolean builtIn;
    private final List<String> dependencies;
    private final int dexNumber;
    private final boolean hasLibs;
    private final boolean isMultiDex;
    private final String md5;
    private final int minSdkVersion;
    private final LibInfo primaryLibInfo;
    private final long size;
    private final String splitName;
    private final String splitVersion;
    private final String url;
    private final List<String> workProcesses;

    public static class LibInfo {
        private final String abi;
        private final List<Lib> libs;

        public static class Lib {
            private final String md5;
            private final String name;
            private final long size;

            public Lib(String str, String str2, long j10) {
                this.name = str;
                this.md5 = str2;
                this.size = j10;
            }

            public String getMd5() {
                return this.md5;
            }

            public String getName() {
                return this.name;
            }

            public long getSize() {
                return this.size;
            }
        }

        public LibInfo(String str, List<Lib> list) {
            this.abi = str;
            this.libs = list;
        }

        public String getAbi() {
            return this.abi;
        }

        public List<Lib> getLibs() {
            return this.libs;
        }
    }

    public SplitInfo(String str, String str2, String str3, String str4, String str5, long j10, boolean z4, int i10, int i11, List<String> list, List<String> list2, boolean z7, LibInfo libInfo) {
        this.splitName = str;
        this.appVersion = str2;
        this.splitVersion = str3;
        this.url = str4;
        this.md5 = str5;
        this.size = j10;
        this.builtIn = z4;
        this.minSdkVersion = i10;
        this.dexNumber = i11;
        this.workProcesses = list;
        this.dependencies = list2;
        this.hasLibs = z7;
        this.primaryLibInfo = libInfo;
        this.isMultiDex = i11 > 1;
    }

    private boolean checkLibInfo() {
        LibInfo libInfo = this.primaryLibInfo;
        if (libInfo == null || libInfo.libs == null || this.primaryLibInfo.libs.isEmpty()) {
            return true;
        }
        if (TextUtils.isEmpty(this.primaryLibInfo.abi)) {
            return false;
        }
        for (LibInfo.Lib lib : this.primaryLibInfo.libs) {
            if (TextUtils.isEmpty(lib.name) || TextUtils.isEmpty(lib.md5) || (!lib.name.startsWith("lib") && !lib.name.endsWith(SplitConstants.DOT_SO))) {
                return false;
            }
        }
        return true;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public List<String> getDependencies() {
        return this.dependencies;
    }

    public LibInfo getLibInfo() {
        if (!this.hasLibs || this.primaryLibInfo != null) {
            return this.primaryLibInfo;
        }
        throw new RuntimeException("No supported abi for split " + this.splitName);
    }

    public String getMd5() {
        return this.md5;
    }

    public int getMinSdkVersion() {
        return this.minSdkVersion;
    }

    public long getSize() {
        return this.size;
    }

    public String getSplitName() {
        return this.splitName;
    }

    public String getSplitVersion() {
        return this.splitVersion;
    }

    public String getUrl() {
        return this.url;
    }

    public List<String> getWorkProcesses() {
        return this.workProcesses;
    }

    public boolean hasDex() {
        return this.dexNumber > 0;
    }

    public boolean hasLibs() {
        return this.hasLibs;
    }

    public boolean isBuiltIn() {
        return this.builtIn;
    }

    public boolean isMultiDex() {
        return this.isMultiDex;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.url) || !checkLibInfo() || TextUtils.isEmpty(this.splitName) || TextUtils.isEmpty(this.md5) || this.size <= 0) ? false : true;
    }
}
