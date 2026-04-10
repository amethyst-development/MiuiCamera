package org.apache.poi.hmef.attribute;

import A.C0644w3;
import A.S;
import java.io.UnsupportedEncodingException;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.hsmf.datatypes.Types;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class MAPIStringAttribute extends MAPIAttribute {
    private static final String CODEPAGE = "CP1252";
    private static POILogger logger = POILogFactory.getLogger(MAPIStringAttribute.class);
    private final String data;

    public MAPIStringAttribute(MAPIProperty mAPIProperty, int i10, byte[] bArr) {
        String str;
        super(mAPIProperty, i10, bArr);
        if (i10 == Types.ASCII_STRING.getId()) {
            try {
                str = new String(bArr, CODEPAGE);
            } catch (UnsupportedEncodingException unused) {
                throw new RuntimeException("JVM Broken - core encoding CP1252 missing");
            }
        } else {
            if (i10 != Types.UNICODE_STRING.getId()) {
                throw new IllegalArgumentException(C0644w3.i("Not a string type ", i10));
            }
            str = StringUtil.getFromUnicodeLE(bArr);
        }
        this.data = str.endsWith("\u0000") ? S.i(str, 1, 0) : str;
    }

    public static String getAsString(MAPIAttribute mAPIAttribute) {
        if (mAPIAttribute == null) {
            return null;
        }
        if (mAPIAttribute instanceof MAPIStringAttribute) {
            return ((MAPIStringAttribute) mAPIAttribute).getDataString();
        }
        if (mAPIAttribute instanceof MAPIRtfAttribute) {
            return ((MAPIRtfAttribute) mAPIAttribute).getDataString();
        }
        logger.log(5, "Warning, non string property found: " + mAPIAttribute.toString());
        return null;
    }

    public String getDataString() {
        return this.data;
    }

    @Override // org.apache.poi.hmef.attribute.MAPIAttribute
    public String toString() {
        return getProperty().toString() + " " + this.data;
    }
}
