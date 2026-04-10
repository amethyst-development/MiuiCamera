package org.apache.xmlbeans.impl.jam.annotation;

import org.apache.xmlbeans.impl.jam.JAnnotationValue;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;
import org.apache.xmlbeans.impl.jam.provider.JamServiceContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AnnotationProxy {
    private static final String DEFAULT_NVPAIR_DELIMS = "\n\r";
    public static final String SINGLE_MEMBER_NAME = "value";
    protected JamServiceContext mContext;

    public JamLogger getLogger() {
        return this.mContext.getLogger();
    }

    public JAnnotationValue getValue(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null name");
        }
        String strTrim = str.trim();
        JAnnotationValue[] values = getValues();
        for (int i10 = 0; i10 < values.length; i10++) {
            if (strTrim.equals(values[i10].getName())) {
                return values[i10];
            }
        }
        return null;
    }

    public abstract JAnnotationValue[] getValues();

    public void init(JamServiceContext jamServiceContext) {
        if (jamServiceContext == null) {
            throw new IllegalArgumentException("null logger");
        }
        this.mContext = jamServiceContext;
    }

    public abstract void setValue(String str, Object obj, JClass jClass);
}
