package org.apache.poi.hslf.model;

import java.lang.reflect.Field;
import java.util.HashMap;
import org.apache.poi.hslf.exceptions.HSLFException;

/* JADX INFO: loaded from: classes7.dex */
public final class ShapeTypes implements org.apache.poi.sl.usermodel.ShapeTypes {
    public static HashMap types = new HashMap();

    static {
        try {
            Field[] fields = org.apache.poi.sl.usermodel.ShapeTypes.class.getFields();
            for (int i10 = 0; i10 < fields.length; i10++) {
                Object obj = fields[i10].get(null);
                if (obj instanceof Integer) {
                    types.put(obj, fields[i10].getName());
                }
            }
        } catch (IllegalAccessException unused) {
            throw new HSLFException("Failed to initialize shape types");
        }
    }

    public static String typeName(int i10) {
        return (String) types.get(Integer.valueOf(i10));
    }
}
