package miuix.animation.function;

import A.M;

/* JADX INFO: loaded from: classes6.dex */
public class Scale implements Function {
    private final Function base;
    private final double pivotX;
    private final double pivotY;
    private final double scaleX;
    private final double scaleY;

    public Scale(Function function, double d, double d10, double d11, double d12) {
        this.base = function;
        this.scaleX = d;
        this.scaleY = d10;
        this.pivotX = d11;
        this.pivotY = d12;
    }

    private double convertX(double d) {
        double d10 = this.scaleX;
        if (d10 == 1.0d) {
            return d;
        }
        double d11 = this.pivotX;
        return d11 == 0.0d ? d * d10 : M.b(d, d11, d10, d11);
    }

    private double convertY(double d) {
        double d10 = this.scaleY;
        if (d10 == 1.0d) {
            return d;
        }
        double d11 = this.pivotY;
        return d11 == 0.0d ? d * d10 : M.b(d, d11, d10, d11);
    }

    private double revertX(double d) {
        double d10 = this.scaleX;
        if (d10 == 1.0d) {
            return d;
        }
        double d11 = this.pivotX;
        return d11 == 0.0d ? d / d10 : ((d - d11) / d10) + d11;
    }

    private double revertY(double d) {
        double d10 = this.scaleY;
        if (d10 == 1.0d) {
            return d;
        }
        double d11 = this.pivotY;
        return d11 == 0.0d ? d / d10 : ((d - d11) / d10) + d11;
    }

    @Override // miuix.animation.function.Function
    public double apply(double d) {
        return convertY(this.base.apply(revertX(d)));
    }

    public Function getBase() {
        return this.base;
    }

    public double getPivotX() {
        return this.pivotX;
    }

    public double getPivotY() {
        return this.pivotY;
    }

    public double getScaleX() {
        return this.scaleX;
    }

    public double getScaleY() {
        return this.scaleY;
    }
}
