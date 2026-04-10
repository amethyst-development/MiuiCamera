package org.apache.poi.xslf.model.geom;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class TanExpression implements Expression {
    private String arg1;
    private String arg2;

    public TanExpression(Matcher matcher) {
        this.arg1 = matcher.group(1);
        this.arg2 = matcher.group(2);
    }

    @Override // org.apache.poi.xslf.model.geom.Expression
    public double evaluate(Context context) {
        return Math.tan(Math.toRadians(context.getValue(this.arg2) / 60000.0d)) * context.getValue(this.arg1);
    }
}
