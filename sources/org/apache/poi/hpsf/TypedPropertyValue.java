package org.apache.poi.hpsf;

import A.B2;
import androidx.core.view.InputDeviceCompat;
import androidx.fragment.app.FragmentTransaction;
import miuix.animation.styles.ForegroundColorStyle;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class TypedPropertyValue {
    private static final POILogger logger = POILogFactory.getLogger(TypedPropertyValue.class);
    private int _type;
    private Object _value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TypedPropertyValue() {
    }

    public Object getValue() {
        return this._value;
    }

    public int read(byte[] bArr, int i10) {
        this._type = LittleEndian.getShort(bArr, i10);
        short s9 = LittleEndian.getShort(bArr, i10 + 2);
        int i11 = i10 + 4;
        if (s9 != 0) {
            logger.log(5, B2.e(i11, s9, "TypedPropertyValue padding at offset ", " MUST be 0, but it's value is "));
        }
        return (i11 + readValue(bArr, i11)) - i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x010c A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int readValue(byte[] bArr, int i10) {
        int i11 = this._type;
        if (i11 == 10) {
            this._value = Long.valueOf(LittleEndian.getUInt(bArr, i10));
            return 4;
        }
        if (i11 == 11) {
            this._value = new VariantBool(bArr, i10);
            return 2;
        }
        if (i11 == 30) {
            CodePageString codePageString = new CodePageString(bArr, i10);
            this._value = codePageString;
            return codePageString.getSize();
        }
        if (i11 == 31) {
            UnicodeString unicodeString = new UnicodeString(bArr, i10);
            this._value = unicodeString;
            return unicodeString.getSize();
        }
        if (i11 != 4126 && i11 != 4127 && i11 != 4167 && i11 != 4168) {
            switch (i11) {
                case 0:
                case 1:
                    this._value = null;
                    return 0;
                case 2:
                    this._value = Short.valueOf(LittleEndian.getShort(bArr, i10));
                    return 4;
                case 3:
                    this._value = Integer.valueOf(LittleEndian.getInt(bArr, i10));
                    return 4;
                case 4:
                    this._value = Short.valueOf(LittleEndian.getShort(bArr, i10));
                    return 4;
                case 5:
                    this._value = Double.valueOf(LittleEndian.getDouble(bArr, i10));
                    return 8;
                case 6:
                    this._value = new Currency(bArr, i10);
                    return 8;
                case 7:
                    this._value = new Date(bArr, i10);
                    return 8;
                case 8:
                    CodePageString codePageString2 = new CodePageString(bArr, i10);
                    this._value = codePageString2;
                    return codePageString2.getSize();
                default:
                    if (i11 == 14) {
                        this._value = new Decimal(bArr, i10);
                        return 16;
                    }
                    if (i11 != 4160) {
                        if (i11 != 8206 && i11 != 8214 && i11 != 8215) {
                            switch (i11) {
                                case 64:
                                    this._value = new Filetime(bArr, i10);
                                    return 8;
                                case 65:
                                    Blob blob = new Blob(bArr, i10);
                                    this._value = blob;
                                    return blob.getSize();
                                case 66:
                                case 67:
                                case 68:
                                case 69:
                                    IndirectPropertyName indirectPropertyName = new IndirectPropertyName(bArr, i10);
                                    this._value = indirectPropertyName;
                                    return indirectPropertyName.getSize();
                                case 70:
                                    Blob blob2 = new Blob(bArr, i10);
                                    this._value = blob2;
                                    return blob2.getSize();
                                case 71:
                                    ClipboardData clipboardData = new ClipboardData(bArr, i10);
                                    this._value = clipboardData;
                                    return clipboardData.getSize();
                                case 72:
                                    this._value = new GUID(bArr, i10);
                                    return 16;
                                case 73:
                                    VersionedStream versionedStream = new VersionedStream(bArr, i10);
                                    this._value = versionedStream;
                                    return versionedStream.getSize();
                                default:
                                    switch (i11) {
                                        default:
                                            switch (i11) {
                                                default:
                                                    switch (i11) {
                                                        case 8208:
                                                        case 8209:
                                                        case 8210:
                                                        case 8211:
                                                            break;
                                                        default:
                                                            switch (i11) {
                                                                case 16:
                                                                    this._value = Byte.valueOf(bArr[i10]);
                                                                    return 1;
                                                                case 17:
                                                                    this._value = Short.valueOf(LittleEndian.getUByte(bArr, i10));
                                                                    return 2;
                                                                case 18:
                                                                    this._value = Integer.valueOf(LittleEndian.getUShort(bArr, i10));
                                                                    return 4;
                                                                case 19:
                                                                    this._value = Long.valueOf(LittleEndian.getUInt(bArr, i10));
                                                                    return 4;
                                                                case 20:
                                                                    this._value = Long.valueOf(LittleEndian.getLong(bArr, i10));
                                                                    return 8;
                                                                case 21:
                                                                    this._value = LittleEndian.getByteArray(bArr, i10, 8);
                                                                    return 8;
                                                                case 22:
                                                                    this._value = Integer.valueOf(LittleEndian.getInt(bArr, i10));
                                                                    return 4;
                                                                case 23:
                                                                    this._value = Long.valueOf(LittleEndian.getUInt(bArr, i10));
                                                                    return 4;
                                                                default:
                                                                    switch (i11) {
                                                                        case InputDeviceCompat.SOURCE_TOUCHSCREEN /* 4098 */:
                                                                        case FragmentTransaction.TRANSIT_FRAGMENT_FADE /* 4099 */:
                                                                        case FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN /* 4100 */:
                                                                        case 4101:
                                                                        case 4102:
                                                                        case 4103:
                                                                        case ForegroundColorStyle.MIUIX_TOUCH_RECT_LOCATION_MODE_RELATIVE /* 4104 */:
                                                                            break;
                                                                        default:
                                                                            switch (i11) {
                                                                                case 4106:
                                                                                case 4107:
                                                                                case 4108:
                                                                                    break;
                                                                                default:
                                                                                    switch (i11) {
                                                                                        case 4112:
                                                                                        case 4113:
                                                                                        case 4114:
                                                                                        case 4115:
                                                                                        case 4116:
                                                                                        case 4117:
                                                                                            break;
                                                                                        default:
                                                                                            throw new UnsupportedOperationException("Unknown (possibly, incorrect) TypedPropertyValue type: " + this._type);
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                case 8202:
                                                case 8203:
                                                case 8204:
                                                    Array array = new Array();
                                                    this._value = array;
                                                    return array.read(bArr, i10);
                                            }
                                        case 8194:
                                        case 8195:
                                        case 8196:
                                        case FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_CLOSE /* 8197 */:
                                        case 8198:
                                        case 8199:
                                        case 8200:
                                            break;
                                    }
                                    break;
                            }
                        }
                        Array array2 = new Array();
                        this._value = array2;
                        return array2.read(bArr, i10);
                    }
                    break;
            }
        }
        Vector vector = new Vector((short) (i11 & 4095));
        this._value = vector;
        return vector.read(bArr, i10);
    }

    public int readValuePadded(byte[] bArr, int i10) {
        int value = readValue(bArr, i10);
        int i11 = value & 3;
        return i11 == 0 ? value : value + (4 - i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TypedPropertyValue(byte[] bArr, int i10) {
        read(bArr, i10);
    }

    public TypedPropertyValue(int i10, Object obj) {
        this._type = i10;
        this._value = obj;
    }
}
