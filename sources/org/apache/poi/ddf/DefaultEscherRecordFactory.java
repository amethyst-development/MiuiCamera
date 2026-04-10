package org.apache.poi.ddf;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultEscherRecordFactory implements EscherRecordFactory {
    private static Class<?>[] escherRecordClasses;
    private static Map<Short, Constructor<? extends EscherRecord>> recordsMap;

    static {
        Class<?>[] clsArr = {EscherBSERecord.class, EscherOptRecord.class, EscherTertiaryOptRecord.class, EscherClientAnchorRecord.class, EscherDgRecord.class, EscherSpgrRecord.class, EscherSpRecord.class, EscherClientDataRecord.class, EscherDggRecord.class, EscherSplitMenuColorsRecord.class, EscherChildAnchorRecord.class, EscherTextboxRecord.class};
        escherRecordClasses = clsArr;
        recordsMap = recordsToMap(clsArr);
    }

    public static boolean isContainer(short s9, short s10) {
        if (s10 < -4096 || s10 > -4091) {
            return s10 != -4083 && (s9 & 15) == 15;
        }
        return true;
    }

    private static Map<Short, Constructor<? extends EscherRecord>> recordsToMap(Class<?>[] clsArr) {
        HashMap map = new HashMap();
        for (Class<?> cls : clsArr) {
            try {
                try {
                    map.put(Short.valueOf(cls.getField("RECORD_ID").getShort(null)), cls.getConstructor(null));
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (IllegalArgumentException e4) {
                throw new RuntimeException(e4);
            } catch (NoSuchFieldException e7) {
                throw new RuntimeException(e7);
            }
        }
        return map;
    }

    @Override // org.apache.poi.ddf.EscherRecordFactory
    public EscherRecord createRecord(byte[] bArr, int i10) {
        short s9 = LittleEndian.getShort(bArr, i10);
        short s10 = LittleEndian.getShort(bArr, i10 + 2);
        if (isContainer(s9, s10)) {
            EscherContainerRecord escherContainerRecord = new EscherContainerRecord();
            escherContainerRecord.setRecordId(s10);
            escherContainerRecord.setOptions(s9);
            return escherContainerRecord;
        }
        if (s10 >= -4072 && s10 <= -3817) {
            EscherRecord escherBitmapBlip = (s10 == -4065 || s10 == -4067 || s10 == -4066) ? new EscherBitmapBlip() : (s10 == -4070 || s10 == -4069 || s10 == -4068) ? new EscherMetafileBlip() : new EscherBlipRecord();
            escherBitmapBlip.setRecordId(s10);
            escherBitmapBlip.setOptions(s9);
            return escherBitmapBlip;
        }
        Constructor<? extends EscherRecord> constructor = recordsMap.get(Short.valueOf(s10));
        if (constructor == null) {
            return new UnknownEscherRecord();
        }
        try {
            EscherRecord escherRecordNewInstance = constructor.newInstance(null);
            escherRecordNewInstance.setRecordId(s10);
            escherRecordNewInstance.setOptions(s9);
            return escherRecordNewInstance;
        } catch (Exception unused) {
            return new UnknownEscherRecord();
        }
    }
}
