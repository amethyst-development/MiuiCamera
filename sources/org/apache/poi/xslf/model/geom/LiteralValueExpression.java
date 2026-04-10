package org.apache.poi.xslf.model.geom;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class LiteralValueExpression implements Expression {
    private String arg;

    public LiteralValueExpression(Matcher matcher) {
        this.arg = matcher.group(1);
    }

    @Override // org.apache.poi.xslf.model.geom.Expression
    public double evaluate(Context context) {
        return context.getValue(this.arg);
    }
}
