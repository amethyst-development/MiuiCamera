package org.apache.poi.hsmf.datatypes;

import V1.A;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class Types {
    public static final MAPIType APP_TIME;
    public static final MAPIType ASCII_STRING;
    public static final MAPIType BINARY;
    public static final MAPIType BOOLEAN;
    public static final MAPIType CLS_ID;
    public static final MAPIType CURRENCY;
    public static final MAPIType DIRECTORY;
    public static final MAPIType DOUBLE;
    public static final MAPIType ERROR;
    public static final MAPIType FLOAT;
    public static final MAPIType LONG;
    public static final MAPIType LONG_LONG;
    public static final int MULTIVALUED_FLAG = 4096;
    public static final MAPIType NULL;
    public static final MAPIType SHORT;
    public static final MAPIType TIME;
    public static final MAPIType UNICODE_STRING;
    public static final MAPIType UNKNOWN;
    public static final MAPIType UNSPECIFIED;
    private static Map<Integer, MAPIType> builtInTypes = new HashMap();
    private static Map<Integer, MAPIType> customTypes = new HashMap();

    static {
        int i10 = 0;
        int i11 = -1;
        UNSPECIFIED = new MAPIType(i10, "Unspecified", i11);
        UNKNOWN = new MAPIType(i11, "Unknown", i11);
        NULL = new MAPIType(1, "Null", i10);
        int i12 = 2;
        SHORT = new MAPIType(i12, "Short", i12);
        int i13 = 4;
        LONG = new MAPIType(3, "Long", i13);
        FLOAT = new MAPIType(i13, "Float", i13);
        int i14 = 8;
        DOUBLE = new MAPIType(5, "Double", i14);
        CURRENCY = new MAPIType(6, "Currency", i14);
        APP_TIME = new MAPIType(7, "Application Time", i14);
        ERROR = new MAPIType(10, "Error", i13);
        BOOLEAN = new MAPIType(11, "Boolean", i12);
        DIRECTORY = new MAPIType(13, "Directory", i11);
        LONG_LONG = new MAPIType(20, "Long Long", i14);
        TIME = new MAPIType(64, "Time", i14);
        CLS_ID = new MAPIType(72, "CLS ID GUID", 16);
        BINARY = new MAPIType(258, "Binary", i11);
        ASCII_STRING = new MAPIType(30, "ASCII String", i11);
        UNICODE_STRING = new MAPIType(31, "Unicode String", i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String asCustomName(int i10) {
        return A.b(i10, new StringBuilder("0x"));
    }

    public static String asFileEnding(int i10) {
        String upperCase = Integer.toHexString(i10).toUpperCase();
        while (upperCase.length() < 4) {
            upperCase = SessionDescription.SUPPORTED_SDP_VERSION.concat(upperCase);
        }
        return upperCase;
    }

    public static String asName(int i10) {
        MAPIType mAPIType = builtInTypes.get(Integer.valueOf(i10));
        return mAPIType != null ? mAPIType.name : asCustomName(i10);
    }

    public static MAPIType createCustom(int i10) {
        if (getById(i10) != null) {
            return getById(i10);
        }
        MAPIType mAPIType = customTypes.get(Integer.valueOf(i10));
        if (mAPIType == null) {
            synchronized (customTypes) {
                try {
                    mAPIType = customTypes.get(Integer.valueOf(i10));
                    if (mAPIType == null) {
                        mAPIType = new MAPIType(i10, -1);
                    }
                } finally {
                }
            }
        }
        return mAPIType;
    }

    public static MAPIType getById(int i10) {
        return builtInTypes.get(Integer.valueOf(i10));
    }

    public static final class MAPIType {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f27279id;
        private final int length;
        private final String name;

        public String asFileEnding() {
            return Types.asFileEnding(this.f27279id);
        }

        public int getId() {
            return this.f27279id;
        }

        public int getLength() {
            return this.length;
        }

        public String getName() {
            return this.name;
        }

        public boolean isFixedLength() {
            return this.length != -1;
        }

        public String toString() {
            return this.f27279id + " / 0x" + asFileEnding() + " - " + this.name + " @ " + this.length;
        }

        private MAPIType(int i10, String str, int i11) {
            this.f27279id = i10;
            this.name = str;
            this.length = i11;
            Types.builtInTypes.put(Integer.valueOf(i10), this);
        }

        private MAPIType(int i10, int i11) {
            this.f27279id = i10;
            this.name = Types.asCustomName(i10);
            this.length = i11;
            Types.customTypes.put(Integer.valueOf(i10), this);
        }
    }
}
