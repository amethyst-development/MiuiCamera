package com.faceunity.core.entity;

import A.C0542c0;
import android.graphics.Color;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B)\b\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\u0006\u0010\u0013\u001a\u00020\u0000J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0000J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J\u0006\u0010\"\u001a\u00020 J\u0006\u0010#\u001a\u00020 J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006&"}, d2 = {"Lcom/faceunity/core/entity/FUColorRGBData;", "", "color", "", "(I)V", "colors", "", "([I)V", "red", "", "green", "blue", "alpha", "(DDDD)V", "getAlpha", "()D", "getBlue", "getGreen", "getRed", "clone", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "isEqual", "data", "toRGBAArray", "", "toRGBArray", "toScaleRGBAArray", "toScaleRGBArray", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUColorRGBData {
    private final double alpha;
    private final double blue;
    private final double green;
    private final double red;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUColorRGBData(double d, double d10, double d11) {
        this(d, d10, d11, 0.0d, 8, null);
    }

    public final FUColorRGBData clone() {
        return new FUColorRGBData(this.red, this.green, this.blue, this.alpha);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getRed() {
        return this.red;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getGreen() {
        return this.green;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getBlue() {
        return this.blue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAlpha() {
        return this.alpha;
    }

    public final FUColorRGBData copy(double red, double green, double blue, double alpha) {
        return new FUColorRGBData(red, green, blue, alpha);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUColorRGBData)) {
            return false;
        }
        FUColorRGBData fUColorRGBData = (FUColorRGBData) other;
        return Double.compare(this.red, fUColorRGBData.red) == 0 && Double.compare(this.green, fUColorRGBData.green) == 0 && Double.compare(this.blue, fUColorRGBData.blue) == 0 && Double.compare(this.alpha, fUColorRGBData.alpha) == 0;
    }

    public final double getAlpha() {
        return this.alpha;
    }

    public final double getBlue() {
        return this.blue;
    }

    public final double getGreen() {
        return this.green;
    }

    public final double getRed() {
        return this.red;
    }

    public int hashCode() {
        return Double.hashCode(this.alpha) + ((Double.hashCode(this.blue) + ((Double.hashCode(this.green) + (Double.hashCode(this.red) * 31)) * 31)) * 31);
    }

    public final boolean isEqual(FUColorRGBData data) {
        l.f(data, "data");
        return FUDecimalUtils.doubleEquals(data.alpha, this.alpha) && FUDecimalUtils.doubleEquals(data.blue, this.blue) && FUDecimalUtils.doubleEquals(data.green, this.green) && FUDecimalUtils.doubleEquals(data.red, this.red);
    }

    public final double[] toRGBAArray() {
        return new double[]{this.red, this.green, this.blue, this.alpha};
    }

    public final double[] toRGBArray() {
        return new double[]{this.red, this.green, this.blue};
    }

    public final double[] toScaleRGBAArray() {
        double d = 255;
        return new double[]{this.red / d, this.green / d, this.blue / d, this.alpha / d};
    }

    public final double[] toScaleRGBArray() {
        double d = 255;
        return new double[]{this.red / d, this.green / d, this.blue / d};
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUColorRGBData(red=");
        sb2.append(this.red);
        sb2.append(", green=");
        sb2.append(this.green);
        sb2.append(", blue=");
        sb2.append(this.blue);
        sb2.append(", alpha=");
        return C0542c0.j(sb2, this.alpha, ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUColorRGBData(double d, double d10, double d11, double d12) {
        this.red = d;
        this.green = d10;
        this.blue = d11;
        this.alpha = d12;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0012: CONSTRUCTOR 
      (r12v0 double)
      (r14v0 double)
      (r16v0 double)
      (wrap:double:?: TERNARY null = ((wrap:int:0x0000: ARITH (r20v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (255.0d double) : (r18v0 double))
     A[MD:(double, double, double, double):void (m)] (LINE:3) call: com.faceunity.core.entity.FUColorRGBData.<init>(double, double, double, double):void type: THIS */
    public /* synthetic */ FUColorRGBData(double d, double d10, double d11, double d12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d10, d11, (i10 & 8) != 0 ? 255.0d : d12);
    }

    public FUColorRGBData(int i10) {
        this(Color.red(i10), Color.green(i10), Color.blue(i10), Color.alpha(i10));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FUColorRGBData(int[] colors) {
        this(colors[0], colors[1], colors[2], colors.length == 4 ? colors[3] : 255.0d);
        l.f(colors, "colors");
    }
}
