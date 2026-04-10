package org.apache.poi.hmef.attribute;

import java.util.Date;
import org.apache.poi.hpsf.Util;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class MAPIDateAttribute extends MAPIAttribute {
    private static POILogger logger = POILogFactory.getLogger(MAPIDateAttribute.class);
    private Date data;

    public MAPIDateAttribute(MAPIProperty mAPIProperty, int i10, byte[] bArr) {
        super(mAPIProperty, i10, bArr);
        this.data = Util.filetimeToDate(LittleEndian.getLong(bArr, 0));
    }

    public static Date getAsDate(MAPIAttribute mAPIAttribute) {
        if (mAPIAttribute == null) {
            return null;
        }
        if (mAPIAttribute instanceof MAPIDateAttribute) {
            return ((MAPIDateAttribute) mAPIAttribute).getDate();
        }
        logger.log(5, "Warning, non date property found: " + mAPIAttribute.toString());
        return null;
    }

    public Date getDate() {
        return this.data;
    }

    @Override // org.apache.poi.hmef.attribute.MAPIAttribute
    public String toString() {
        return getProperty().toString() + " " + this.data.toString();
    }
}
