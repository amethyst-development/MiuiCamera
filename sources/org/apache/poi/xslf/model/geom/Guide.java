package org.apache.poi.xslf.model.geom;

import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuide;

/* JADX INFO: loaded from: classes7.dex */
public class Guide extends Formula {
    private Expression expr;
    private String fmla;
    private String name;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Guide(CTGeomGuide cTGeomGuide) {
        this(cTGeomGuide.getName(), cTGeomGuide.getFmla());
    }

    @Override // org.apache.poi.xslf.model.geom.Formula
    public double evaluate(Context context) {
        return this.expr.evaluate(context);
    }

    public String getFormula() {
        return this.fmla;
    }

    @Override // org.apache.poi.xslf.model.geom.Formula
    public String getName() {
        return this.name;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Guide(String str, String str2) {
        this.name = str;
        this.fmla = str2;
        this.expr = ExpressionParser.parse(str2);
    }
}
