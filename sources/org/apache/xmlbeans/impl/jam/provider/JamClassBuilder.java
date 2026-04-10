package org.apache.xmlbeans.impl.jam.provider;

import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.jam.internal.elements.ClassImpl;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementContext;
import org.apache.xmlbeans.impl.jam.mutable.MClass;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JamClassBuilder {
    private ElementContext mContext = null;

    public final void assertInitialized() {
        if (this.mContext != null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this);
        stringBuffer.append(" not yet initialized.");
        throw new IllegalStateException(stringBuffer.toString());
    }

    public abstract MClass build(String str, String str2);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MClass createClassToBuild(String str, String str2, String[] strArr, JamClassPopulator jamClassPopulator) {
        if (this.mContext == null) {
            throw new IllegalStateException("init not called");
        }
        if (str == null) {
            throw new IllegalArgumentException("null pkg");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("null class");
        }
        if (jamClassPopulator == null) {
            throw new IllegalArgumentException("null pop");
        }
        assertInitialized();
        return new ClassImpl(str, str2.replace(NameUtil.PERIOD, '$'), this.mContext, strArr, jamClassPopulator);
    }

    public JamLogger getLogger() {
        return this.mContext;
    }

    public void init(ElementContext elementContext) {
        if (this.mContext != null) {
            throw new IllegalStateException("init called more than once");
        }
        if (elementContext == null) {
            throw new IllegalArgumentException("null ctx");
        }
        this.mContext = elementContext;
    }

    public MClass createClassToBuild(String str, String str2, String[] strArr) {
        if (this.mContext == null) {
            throw new IllegalStateException("init not called");
        }
        if (str == null) {
            throw new IllegalArgumentException("null pkg");
        }
        if (str2 != null) {
            assertInitialized();
            return new ClassImpl(str, str2.replace(NameUtil.PERIOD, '$'), this.mContext, strArr);
        }
        throw new IllegalArgumentException("null class");
    }
}
