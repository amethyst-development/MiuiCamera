package org.apache.xmlbeans.impl.jam.internal.parser;

import java.util.ArrayList;
import java.util.List;
import org.apache.xmlbeans.impl.jam.mutable.MInvokable;

/* JADX INFO: loaded from: classes7.dex */
public class ParamStructPool {
    private static final boolean VERBOSE = true;
    private List mList = new ArrayList();
    private int mLength = 0;

    public void add(String str, String str2) {
        int i10 = this.mLength + 1;
        this.mLength = i10;
        if (i10 >= this.mList.size()) {
            this.mList.add(new ParamStruct(str, str2));
        } else {
            ((ParamStruct) this.mList.get(this.mLength)).init(str, str2);
        }
    }

    public void clear() {
        this.mLength = 0;
    }

    public void setParametersOn(MInvokable mInvokable) {
        for (int i10 = 0; i10 < this.mLength; i10++) {
            ((ParamStruct) this.mList.get(i10)).createParameter(mInvokable);
        }
    }
}
