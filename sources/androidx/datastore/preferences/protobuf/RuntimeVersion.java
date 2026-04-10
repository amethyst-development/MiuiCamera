package androidx.datastore.preferences.protobuf;

import A.N2;
import A.P;
import A.W;
import com.xiaomi.onetrack.util.a;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class RuntimeVersion {
    public static final RuntimeDomain DOMAIN;
    public static final int MAJOR = 4;
    public static final int MINOR = 28;
    public static final RuntimeDomain OSS_DOMAIN;
    public static final int OSS_MAJOR = 4;
    public static final int OSS_MINOR = 28;
    public static final int OSS_PATCH = 2;
    public static final String OSS_SUFFIX = "";
    public static final int PATCH = 2;
    public static final String SUFFIX = "";
    private static final String VERSION_STRING;
    private static final Logger logger;

    public static final class ProtobufRuntimeVersionException extends RuntimeException {
        public ProtobufRuntimeVersionException(String str) {
            super(str);
        }
    }

    public enum RuntimeDomain {
        GOOGLE_INTERNAL,
        PUBLIC
    }

    static {
        RuntimeDomain runtimeDomain = RuntimeDomain.PUBLIC;
        OSS_DOMAIN = runtimeDomain;
        DOMAIN = runtimeDomain;
        VERSION_STRING = versionString(4, 28, 2, "");
        logger = Logger.getLogger(RuntimeVersion.class.getName());
    }

    private RuntimeVersion() {
    }

    private static boolean checkDisabled() {
        String str = System.getenv("TEMORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
        return str != null && str.equals(a.f20365i);
    }

    public static void validateProtobufGencodeVersion(RuntimeDomain runtimeDomain, int i10, int i11, int i12, String str, String str2) {
        if (checkDisabled()) {
            return;
        }
        validateProtobufGencodeVersionImpl(runtimeDomain, i10, i11, i12, str, str2);
    }

    private static void validateProtobufGencodeVersionImpl(RuntimeDomain runtimeDomain, int i10, int i11, int i12, String str, String str2) {
        if (checkDisabled()) {
            return;
        }
        String strVersionString = versionString(i10, i11, i12, str);
        if (i10 < 0 || i11 < 0 || i12 < 0) {
            throw new ProtobufRuntimeVersionException(N2.g("Invalid gencode version: ", strVersionString));
        }
        RuntimeDomain runtimeDomain2 = DOMAIN;
        if (runtimeDomain != runtimeDomain2) {
            throw new ProtobufRuntimeVersionException("Detected mismatched Protobuf Gencode/Runtime domains when loading " + str2 + ": gencode " + runtimeDomain + ", runtime " + runtimeDomain2 + ". Cross-domain usage of Protobuf is not supported.");
        }
        if (i10 != 4) {
            if (i10 != 3) {
                throw new ProtobufRuntimeVersionException(W.h(P.g("Detected mismatched Protobuf Gencode/Runtime major versions when loading ", str2, ": gencode ", strVersionString, ", runtime "), VERSION_STRING, ". Same major version is required."));
            }
            Logger logger2 = logger;
            StringBuilder sbG = P.g(" Protobuf gencode version ", strVersionString, " is exactly one major version older than the runtime version ", VERSION_STRING, " at ");
            sbG.append(str2);
            sbG.append(". Please update the gencode to avoid compatibility violations in the next runtime release.");
            logger2.warning(sbG.toString());
        }
        if (28 < i11 || (i11 == 28 && 2 < i12)) {
            throw new ProtobufRuntimeVersionException(W.h(P.g("Detected incompatible Protobuf Gencode/Runtime versions when loading ", str2, ": gencode ", strVersionString, ", runtime "), VERSION_STRING, ". Runtime version cannot be older than the linked gencode version."));
        }
        if (28 > i11 || 2 > i12) {
            Logger logger3 = logger;
            StringBuilder sbG2 = P.g(" Protobuf gencode version ", strVersionString, " is older than the runtime version ", VERSION_STRING, " at ");
            sbG2.append(str2);
            sbG2.append(". Please avoid checked-in Protobuf gencode that can be obsolete.");
            logger3.warning(sbG2.toString());
        }
        if (str.equals("")) {
            return;
        }
        throw new ProtobufRuntimeVersionException(W.h(P.g("Detected mismatched Protobuf Gencode/Runtime version suffixes when loading ", str2, ": gencode ", strVersionString, ", runtime "), VERSION_STRING, ". Version suffixes must be the same."));
    }

    private static String versionString(int i10, int i11, int i12, String str) {
        return String.format("%d.%d.%d%s", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), str);
    }
}
