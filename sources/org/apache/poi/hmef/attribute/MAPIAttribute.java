package org.apache.poi.hmef.attribute;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.hsmf.datatypes.Types;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MAPIAttribute {
    private final byte[] data;
    private final MAPIProperty property;
    private final int type;

    public MAPIAttribute(MAPIProperty mAPIProperty, int i10, byte[] bArr) {
        this.property = mAPIProperty;
        this.type = i10;
        this.data = bArr;
    }

    public static List<MAPIAttribute> create(TNEFAttribute tNEFAttribute) throws IOException {
        boolean z4;
        String str;
        if (tNEFAttribute.getProperty() != TNEFProperty.ID_MAPIPROPERTIES && tNEFAttribute.getProperty() != TNEFProperty.ID_ATTACHMENT) {
            throw new IllegalArgumentException("Can only create from a MAPIProperty attribute, instead received a " + tNEFAttribute.getProperty() + " one");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(tNEFAttribute.getData());
        int i10 = LittleEndian.readInt(byteArrayInputStream);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            int uShort = LittleEndian.readUShort(byteArrayInputStream);
            int uShort2 = LittleEndian.readUShort(byteArrayInputStream);
            if ((uShort & 4096) > 0) {
                uShort -= 4096;
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z7 = uShort == Types.ASCII_STRING.getId() || uShort == Types.UNICODE_STRING.getId() || uShort == Types.BINARY.getId() || uShort == Types.DIRECTORY.getId();
            Types.MAPIType byId = Types.getById(uShort);
            if (byId == null) {
                byId = Types.createCustom(uShort);
            }
            MAPIProperty mAPIPropertyCreateCustom = MAPIProperty.get(uShort2);
            if (uShort2 >= 32768 && uShort2 <= 65535) {
                IOUtils.readFully(byteArrayInputStream, new byte[16]);
                if (LittleEndian.readInt(byteArrayInputStream) == 0) {
                    str = MAPIProperty.get(LittleEndian.readInt(byteArrayInputStream)).name;
                } else {
                    int i12 = LittleEndian.readInt(byteArrayInputStream);
                    byte[] bArr = new byte[i12];
                    IOUtils.readFully(byteArrayInputStream, bArr);
                    String fromUnicodeLE = StringUtil.getFromUnicodeLE(bArr, 0, (i12 / 2) - 1);
                    skipToBoundary(i12, byteArrayInputStream);
                    str = fromUnicodeLE;
                }
                mAPIPropertyCreateCustom = MAPIProperty.createCustom(uShort2, byId, str);
            }
            if (mAPIPropertyCreateCustom == MAPIProperty.UNKNOWN) {
                mAPIPropertyCreateCustom = MAPIProperty.createCustom(uShort2, byId, "(unknown " + Integer.toHexString(uShort2) + ")");
            }
            int i13 = (z4 || z7) ? LittleEndian.readInt(byteArrayInputStream) : 1;
            for (int i14 = 0; i14 < i13; i14++) {
                int length = getLength(byId, byteArrayInputStream);
                byte[] bArr2 = new byte[length];
                IOUtils.readFully(byteArrayInputStream, bArr2);
                skipToBoundary(length, byteArrayInputStream);
                arrayList.add((byId == Types.UNICODE_STRING || byId == Types.ASCII_STRING) ? new MAPIStringAttribute(mAPIPropertyCreateCustom, uShort, bArr2) : (byId == Types.APP_TIME || byId == Types.TIME) ? new MAPIDateAttribute(mAPIPropertyCreateCustom, uShort, bArr2) : uShort2 == MAPIProperty.RTF_COMPRESSED.f27278id ? new MAPIRtfAttribute(mAPIPropertyCreateCustom, uShort, bArr2) : new MAPIAttribute(mAPIPropertyCreateCustom, uShort, bArr2));
            }
        }
        return arrayList;
    }

    private static int getLength(Types.MAPIType mAPIType, InputStream inputStream) throws IOException {
        if (mAPIType.isFixedLength()) {
            return mAPIType.getLength();
        }
        if (mAPIType == Types.ASCII_STRING || mAPIType == Types.UNICODE_STRING || mAPIType == Types.DIRECTORY || mAPIType == Types.BINARY) {
            return LittleEndian.readInt(inputStream);
        }
        throw new IllegalArgumentException("Unknown type " + mAPIType);
    }

    private static void skipToBoundary(int i10, InputStream inputStream) throws IOException {
        int i11 = i10 % 4;
        if (i11 != 0) {
            IOUtils.readFully(inputStream, new byte[4 - i11]);
        }
    }

    public byte[] getData() {
        return this.data;
    }

    public MAPIProperty getProperty() {
        return this.property;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        String hex;
        byte[] bArr = this.data;
        if (bArr.length <= 16) {
            hex = HexDump.toHex(bArr);
        } else {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 0, 16);
            hex = HexDump.toHex(bArr2).substring(0, r0.length() - 1) + ", ....]";
        }
        return this.property.toString() + " " + hex;
    }
}
