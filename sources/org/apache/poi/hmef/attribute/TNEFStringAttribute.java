package org.apache.poi.hmef.attribute;

import A.S;
import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class TNEFStringAttribute extends TNEFAttribute {
    private static POILogger logger = POILogFactory.getLogger(TNEFStringAttribute.class);
    private String data;

    public TNEFStringAttribute(int i10, int i11, InputStream inputStream) throws IOException {
        super(i10, i11, inputStream);
        byte[] data = getData();
        String fromUnicodeLE = getType() == 2 ? StringUtil.getFromUnicodeLE(data) : StringUtil.getFromCompressedUnicode(data, 0, data.length);
        this.data = fromUnicodeLE.endsWith("\u0000") ? S.i(fromUnicodeLE, 1, 0) : fromUnicodeLE;
    }

    public static String getAsString(TNEFAttribute tNEFAttribute) {
        if (tNEFAttribute == null) {
            return null;
        }
        if (tNEFAttribute instanceof TNEFStringAttribute) {
            return ((TNEFStringAttribute) tNEFAttribute).getString();
        }
        logger.log(5, "Warning, non string property found: " + tNEFAttribute.toString());
        return null;
    }

    public String getString() {
        return this.data;
    }

    @Override // org.apache.poi.hmef.attribute.TNEFAttribute
    public String toString() {
        return "Attribute " + getProperty().toString() + ", type=" + getType() + ", data=" + getString();
    }
}
