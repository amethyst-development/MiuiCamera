package org.apache.poi.xslf.model.geom;

import A.N2;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class ExpressionParser {
    static final HashMap<String, Class> impls;

    static {
        HashMap<String, Class> map = new HashMap<>();
        impls = map;
        map.put("\\*/ +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)", MultiplyDivideExpression.class);
        map.put("\\+- +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)( 0)?", AddSubtractExpression.class);
        map.put("\\+/ +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)", AddDivideExpression.class);
        map.put("\\?: +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)", IfElseExpression.class);
        map.put("val +([\\-\\w]+)", LiteralValueExpression.class);
        map.put("abs +([\\-\\w]+)", AbsExpression.class);
        map.put("sqrt +([\\-\\w]+)", SqrtExpression.class);
        map.put("max +([\\-\\w]+) +([\\-\\w]+)", MaxExpression.class);
        map.put("min +([\\-\\w]+) +([\\-\\w]+)", MinExpression.class);
        map.put("at2 +([\\-\\w]+) +([\\-\\w]+)", ArcTanExpression.class);
        map.put("sin +([\\-\\w]+) +([\\-\\w]+)", SinExpression.class);
        map.put("cos +([\\-\\w]+) +([\\-\\w]+)", CosExpression.class);
        map.put("tan +([\\-\\w]+) +([\\-\\w]+)", TanExpression.class);
        map.put("cat2 +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)", CosineArcTanExpression.class);
        map.put("sat2 +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)", SinArcTanExpression.class);
        map.put("pin +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)", PinExpression.class);
        map.put("mod +([\\-\\w]+) +([\\-\\w]+) +([\\-\\w]+)", ModExpression.class);
    }

    public static Expression parse(String str) {
        for (String str2 : impls.keySet()) {
            Matcher matcher = Pattern.compile(str2).matcher(str);
            if (matcher.matches()) {
                try {
                    return (Expression) impls.get(str2).getDeclaredConstructor(Matcher.class).newInstance(matcher);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
        throw new RuntimeException(N2.g("Unsupported formula: ", str));
    }
}
