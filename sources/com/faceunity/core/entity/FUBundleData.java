package com.faceunity.core.entity;

import Cg.p;
import com.xiaomi.onetrack.api.al;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u0000H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0000H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/faceunity/core/entity/FUBundleData;", "", al.f19770I, "", "name", "fileId", "slot", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFileId", "()Ljava/lang/String;", "getName", "getPath", "getSlot", "clone", "getDataMark", "isEqual", "", "data", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public class FUBundleData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String fileId;
    private final String name;
    private final String path;
    private final String slot;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/faceunity/core/entity/FUBundleData$Companion;", "", "()V", "getFileName", "", al.f19770I, "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final String getFileName(String path) {
            l.f(path, "path");
            String string = p.n0(path).toString();
            String str = File.separator;
            l.e(str, "File.separator");
            int iZ = p.Z(6, string, str) + 1;
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = string.substring(iZ);
            l.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
            if (!p.Q(strSubstring, ".bundle", false)) {
                return strSubstring;
            }
            String strSubstring2 = strSubstring.substring(0, p.W(strSubstring, ".bundle", 0, false, 6));
            l.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring2;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.entity.FUBundleData.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUBundleData(String str) {
        this(str, null, null, null, 14, null);
    }

    public FUBundleData clone() {
        return new FUBundleData(this.path, this.name, this.fileId, this.slot);
    }

    public String getDataMark() {
        return this.path + "_" + this.slot;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSlot() {
        return this.slot;
    }

    public boolean isEqual(FUBundleData data) {
        l.f(data, "data");
        if (l.a(this.path, data.path)) {
            String str = this.slot;
            if (l.a(str, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUBundleData(String str, String str2) {
        this(str, str2, null, null, 12, null);
    }

    public FUBundleData(String str, String str2, String str3) {
        this(str, str2, str3, null, 8, null);
    }

    public FUBundleData(String path, String name, String str, String str2) {
        l.f(path, "path");
        l.f(name, "name");
        this.path = path;
        this.name = name;
        this.fileId = str;
        this.slot = str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0015: CONSTRUCTOR 
      (r2v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.lang.String:0x0006: INVOKE 
      (wrap:com.faceunity.core.entity.FUBundleData$Companion:0x0004: SGET  A[WRAPPED] (LINE:5) com.faceunity.core.entity.FUBundleData.Companion com.faceunity.core.entity.FUBundleData$Companion)
      (r2v0 java.lang.String)
     VIRTUAL call: com.faceunity.core.entity.FUBundleData.Companion.getFileName(java.lang.String):java.lang.String A[MD:(java.lang.String):java.lang.String (m), WRAPPED] (LINE:5)) : (r3v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x000a: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r4v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0010: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r5v0 java.lang.String))
     A[MD:(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void (m)] (LINE:6) call: com.faceunity.core.entity.FUBundleData.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void type: THIS */
    public /* synthetic */ FUBundleData(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? INSTANCE.getFileName(str) : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
