package org.apache.poi.ss.formula.eval;

import A.X;
import Mf.f;

/* JADX INFO: loaded from: classes7.dex */
public final class NameEval implements ValueEval {
    private final String _functionName;

    public NameEval(String str) {
        this._functionName = str;
    }

    public String getFunctionName() {
        return this._functionName;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        X.l(NameEval.class, stringBuffer, " [");
        return f.f(stringBuffer, this._functionName, "]");
    }
}
