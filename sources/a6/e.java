package a6;

import A.C0594m2;
import K2.j;
import P0.f;
import W0.C1110b;
import W0.x;
import W0.y;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Ud.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Bitmap> f10707c;
    public final ArrayList<String> d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(int i10, int i11, int i12, int i13) {
        this(i10, i11, i12, i13, 3.0f, false);
    }

    public static void d(e eVar, PointF pointF, int i10) {
        eVar.getClass();
        int i11 = (i10 + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (i11 == 0) {
            float f10 = pointF.x;
            pointF.x = pointF.y;
            pointF.y = 1.0f - f10;
            return;
        }
        if (i11 == 90) {
            pointF.y = 1.0f - pointF.y;
            pointF.x = 1.0f - pointF.x;
            return;
        }
        if (i11 == 180) {
            float f11 = pointF.x;
            pointF.x = 1.0f - pointF.y;
            pointF.y = f11;
        } else {
            if (i11 != 270) {
                Log.d("MIVIRenderTag", j.g(i11, " rotatePoint: degree = ", " is not supported"), new Object[0]);
                return;
            }
            float f12 = pointF.x;
            pointF.x = pointF.y;
            pointF.y = 1.0f - f12;
        }
    }

    public static void e(e eVar, RectF rectF, int i10) {
        eVar.getClass();
        int i11 = (i10 + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        RectF rectF2 = new RectF(rectF);
        if (i11 != 0) {
            if (i11 == 90) {
                rectF.left = 1.0f - rectF2.bottom;
                rectF.top = rectF2.left;
                rectF.right = 1.0f - rectF2.top;
                rectF.bottom = rectF2.right;
                return;
            }
            if (i11 == 180) {
                rectF.left = 1.0f - rectF2.right;
                rectF.top = 1.0f - rectF2.bottom;
                rectF.right = 1.0f - rectF2.left;
                rectF.bottom = 1.0f - rectF2.top;
                return;
            }
            if (i11 != 270) {
                Log.d("MIVIRenderTag", j.g(i11, "rotateRect: degree = ", " is not supported"), new Object[0]);
                return;
            }
            rectF.left = rectF2.top;
            rectF.top = 1.0f - rectF2.right;
            rectF.right = rectF2.bottom;
            rectF.bottom = 1.0f - rectF2.left;
        }
    }

    public static C1110b f(int i10, int i11) {
        int i12 = P0.d.f6467j;
        int i13 = i10 & 65535;
        y yVar = (i13 <= -1 || i13 >= y.values().length) ? y.e4 : y.values()[i13];
        EffectController.q().getClass();
        return x.b(yVar, EffectController.C(), EffectController.q().g(), i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public e(int i10, int i11, int i12, int i13, float f10, boolean z4) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        W0.c cVar;
        ArrayList arrayList = new ArrayList();
        ArrayList<Bitmap> arrayList2 = new ArrayList<>();
        this.f10707c = arrayList2;
        ArrayList<String> arrayList3 = new ArrayList<>();
        this.d = arrayList3;
        int iL = EffectController.q().l();
        int iH = EffectController.q().h();
        int iU = EffectController.q().u();
        int iF = EffectController.q().f();
        int iE = EffectController.q().e();
        int iN = EffectController.q().n();
        int i28 = EffectController.q().i(iH);
        int iJ = EffectController.q().j(iU);
        int iV = EffectController.q().v(iF);
        int iR = EffectController.q().r(iE);
        boolean zE0 = v.e0();
        EffectController.c cVarT = EffectController.q().t(iL);
        if (iL != P0.d.f6479w) {
            this.f8792a |= 1;
        }
        if (iH != P0.d.f6481y) {
            this.f8792a |= 32;
        }
        if (iU != P0.d.f6464V) {
            this.f8792a |= 4;
        }
        if (iF != P0.d.f6465W) {
            this.f8792a |= 8;
        }
        if (iE != P0.d.f6466Y) {
            this.f8792a |= 16;
        }
        if (zE0) {
            this.f8792a |= 2;
        }
        if (this.f8792a != 0) {
            HashMap map = new HashMap();
            map.put("version", Float.valueOf(f10));
            map.put("renderType", Integer.valueOf(this.f8792a));
            map.put("lutPath", f10 < 3.001f ? "/mnt/vendor/persist/camera/" : "/data/vendor/camera/");
            StringBuilder sb2 = new StringBuilder();
            if ((this.f8792a & 1) != 0) {
                C1110b c1110bC = f.c(iL, iN);
                i16 = iE;
                StringBuilder sb3 = new StringBuilder();
                i15 = iF;
                if (cVarT != EffectController.c.f12959a) {
                    int iOrdinal = cVarT.ordinal();
                    if (iOrdinal == 1) {
                        sb3.append("BlackMistEffect;LumThresh=0.5;Raduis=4.0;MixRatio=1.0");
                    } else if (iOrdinal == 2) {
                        sb3.append("WhiteMistEffect;LumThresh=0.1;Raduis=4.0;MixRatio=1.0");
                    }
                }
                if ((this.f8792a & 1) == 0 || c1110bC == null) {
                    i14 = iU;
                    i17 = iN;
                    i18 = iJ;
                    i19 = iV;
                } else {
                    sb3.append("@CubeLutEffect;cube_strength=");
                    sb3.append(c1110bC.f9474k / 100.0f);
                    sb3.append(";lut_type=0;");
                    EffectController.q().getClass();
                    Fe.c cVarD = f.d(iL, EffectController.q().g(), iN, EffectController.C());
                    boolean z7 = cVarD.d;
                    i17 = iN;
                    float[] fArr = c1110bC.f9475l;
                    if (z7 || cVarD.f2928g) {
                        sb3.append("@CvEffect;");
                        i19 = iV;
                        if ((this.f8792a & 32) == 0 && cVarD.d) {
                            sb3.append("SmoothStartValue=");
                            sb3.append(fArr[0]);
                            sb3.append(";Falloff=");
                            i14 = iU;
                            sb3.append(fArr[1]);
                            sb3.append(";SmoothEndValue=");
                            sb3.append(fArr[2]);
                            sb3.append(";DarkStrength=");
                            sb3.append(fArr[3]);
                            sb3.append(";");
                        } else {
                            i14 = iU;
                        }
                        if (!cVarD.f2928g) {
                            i18 = iJ;
                        } else if (f.f(String.valueOf(iL))) {
                            sb3.append("NoiseStrength=");
                            sb3.append(fArr[4]);
                            sb3.append(";");
                            i18 = iJ;
                        } else {
                            int i29 = 65535 & iL;
                            i18 = iJ;
                            if (i29 <= -1 || i29 >= y.values().length) {
                                y yVar = y.d;
                                cVar = W0.c.b;
                            } else {
                                cVar = y.values()[i29].f9751a;
                            }
                            if (cVar != W0.c.f9487k) {
                                sb3.append("NoiseStrength=");
                                sb3.append(fArr[4]);
                                sb3.append(";");
                            } else {
                                sb3.append("NoiseStrength=");
                                sb3.append(R0.a.b[4]);
                                sb3.append(";");
                            }
                        }
                    } else {
                        i14 = iU;
                        i18 = iJ;
                        i19 = iV;
                    }
                    if (cVarD.f2930i) {
                        sb3.append("@SharpenEffect;SharpenIntensity=");
                        sb3.append(fArr[5]);
                    }
                }
                String string = sb3.toString();
                arrayList.add(c1110bC.f9473j);
                C1164c.a(iL);
                sb2.append(string);
                sb2.append("@");
                if (!z4) {
                    arrayList2.add(c1110bC.c(Global.getContext()));
                }
                if (f10 < 3.002f) {
                    map.put("filterCandyParams", string);
                    map.put("filterLutName", c1110bC.f9473j);
                }
            } else {
                i14 = iU;
                i15 = iF;
                i16 = iE;
                i17 = iN;
                i18 = iJ;
                i19 = iV;
            }
            if ((this.f8792a & 32) != 0) {
                C1110b c1110bF = f(iH, i28);
                StringBuilder sb4 = new StringBuilder();
                if ((this.f8792a & 32) != 0 && c1110bF != null) {
                    sb4.append("CubeLutEffect;cube_strength=");
                    sb4.append(c1110bF.f9474k / 100.0f);
                    sb4.append(";lut_type=0;@CvEffect;SmoothStartValue=");
                    EffectController.q().getClass();
                    EffectController.y();
                    float[] fArr2 = c1110bF.f9475l;
                    sb4.append(fArr2[0]);
                    sb4.append(";Falloff=");
                    sb4.append(fArr2[1]);
                    sb4.append(";SmoothEndValue=");
                    sb4.append(fArr2[2]);
                    sb4.append(";DarkStrength=");
                    sb4.append(fArr2[3]);
                    sb4.append(";");
                }
                String string2 = sb4.toString();
                arrayList.add(c1110bF.f9473j);
                C1164c.a(iH);
                if (!z4) {
                    arrayList2.add(c1110bF.c(Global.getContext()));
                }
                sb2.append(string2);
                sb2.append("@");
                if (f10 < 3.002f) {
                    map.put("cvFilterCandyParams", string2);
                    map.put("cvFilterLutName", c1110bF.f9473j);
                }
            }
            if ((this.f8792a & 4) != 0) {
                i20 = i14;
                i21 = i18;
                C1110b c1110bF2 = f(i20, i21);
                StringBuilder sb5 = new StringBuilder();
                if ((this.f8792a & 4) != 0 && c1110bF2 != null) {
                    sb5.append("CubeLutEffect;cube_strength=");
                    sb5.append(c1110bF2.f9474k / 100.0f);
                    sb5.append(";lut_type=0;");
                }
                String string3 = sb5.toString();
                arrayList.add(c1110bF2.f9473j);
                C1164c.a(i20);
                sb2.append(string3);
                sb2.append("@");
                if (!z4) {
                    arrayList2.add(c1110bF2.c(Global.getContext()));
                }
                if (f10 < 3.002f) {
                    map.put("toneCandyParams", string3);
                    map.put("toneLutName", c1110bF2.f9473j);
                }
            } else {
                i20 = i14;
                i21 = i18;
            }
            if ((this.f8792a & 8) != 0) {
                i22 = i15;
                i23 = i19;
                C1110b c1110bF3 = f(i22, i23);
                StringBuilder sb6 = new StringBuilder();
                if ((this.f8792a & 8) != 0 && c1110bF3 != null) {
                    sb6.append("CubeLutEffect;cube_strength=");
                    sb6.append(c1110bF3.f9474k / 100.0f);
                    sb6.append(";lut_type=0;");
                }
                String string4 = sb6.toString();
                arrayList.add(c1110bF3.f9473j);
                C1164c.a(i22);
                sb2.append(string4);
                sb2.append("@");
                if (!z4) {
                    arrayList2.add(c1110bF3.c(Global.getContext()));
                }
                if (f10 < 3.002f) {
                    map.put("vibranceCandyParams", string4);
                    map.put("vibranceLutName", c1110bF3.f9473j);
                }
            } else {
                i22 = i15;
                i23 = i19;
            }
            if ((this.f8792a & 16) != 0) {
                i27 = i16;
                C1110b c1110bC2 = f.c(i27, iR);
                StringBuilder sb7 = new StringBuilder();
                i26 = iR;
                if ((this.f8792a & 16) == 0 || c1110bC2 == null) {
                    i24 = i22;
                } else {
                    EffectController effectControllerQ = EffectController.q();
                    i24 = i22;
                    synchronized (effectControllerQ.f12934F) {
                        f15 = effectControllerQ.f12951t;
                    }
                    sb7.append("CubeLutEffect;cube_strength=");
                    sb7.append(f15 / 100.0f);
                    sb7.append(";lut_type=0;");
                }
                synchronized (EffectController.q().f12934F) {
                    f13 = r7.f12953v / 100.0f;
                }
                i25 = i23;
                synchronized (EffectController.q().f12934F) {
                    f14 = r13.f12954w / 100.0f;
                }
                if (f13 > 0.0f || f14 > 0.0f) {
                    sb7.append("@CvEffect;");
                    if (f13 > 0.0f) {
                        sb7.append("SmoothStartValue=");
                        sb7.append(c1110bC2.f9475l[0]);
                        sb7.append(";Falloff=");
                        sb7.append(c1110bC2.f9475l[1]);
                        sb7.append(";SmoothEndValue=");
                        sb7.append(c1110bC2.f9475l[2]);
                        sb7.append(";DarkStrength=");
                        sb7.append(f13);
                        sb7.append(";");
                    }
                    if (f14 > 0.0f) {
                        sb7.append("NoiseStrength=");
                        sb7.append(f14);
                        sb7.append(";");
                    }
                }
                String string5 = sb7.toString();
                arrayList.add(c1110bC2.f9473j);
                C1164c.a(i27);
                sb2.append(string5);
                sb2.append("@");
                if (!z4) {
                    arrayList2.add(c1110bC2.c(Global.getContext()));
                }
                if (f10 < 3.002f) {
                    map.put("portraitCandyParams", string5);
                    map.put("portraitLutName", c1110bC2.f9473j);
                }
            } else {
                i24 = i22;
                i25 = i23;
                i26 = iR;
                i27 = i16;
            }
            arrayList3.add(sb2.toString());
            map.put("filterScript", sb2);
            map.put("lutNames", arrayList);
            if ((this.f8792a & 2) != 0) {
                P0.c cVar2 = EffectController.q().f12956y;
                ComponentRunningTiltValue componentRunningTiltValue = (ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class);
                if (componentRunningTiltValue != null) {
                    StringBuilder sb8 = new StringBuilder();
                    if ("circle".equals(componentRunningTiltValue.getComponentValue(160))) {
                        sb8.append("TiltCircle;");
                        if (f10 < 3.0f) {
                            sb8.append("level=3;");
                        }
                        RectF rectF = new RectF(cVar2.f6462a);
                        e(this, rectF, i12 - i13);
                        sb8.append("left=");
                        sb8.append(rectF.left);
                        sb8.append(";top=");
                        sb8.append(rectF.top);
                        sb8.append(";right=");
                        sb8.append(rectF.right);
                        sb8.append(";bottom=");
                        sb8.append(rectF.bottom);
                        sb8.append(";");
                    } else {
                        sb8.append("TiltParallel;");
                        if (f10 < 3.0f) {
                            sb8.append("level=3;");
                        }
                        PointF pointFC = d.c(cVar2.b);
                        int i30 = i12 - i13;
                        d(this, pointFC, i30);
                        PointF pointFC2 = d.c(cVar2.f6463c);
                        d(this, pointFC2, i30);
                        sb8.append("start_x=");
                        sb8.append(pointFC.x);
                        sb8.append(";start_y=");
                        sb8.append(pointFC.y);
                        sb8.append(";end_x=");
                        sb8.append(pointFC2.x);
                        sb8.append(";end_y=");
                        sb8.append(pointFC2.y);
                        sb8.append(";effect_width=");
                        sb8.append(cVar2.e);
                        sb8.append(";");
                    }
                    sb8.append("centerClear=");
                    sb8.append(((double) cVar2.d) < 0.5d ? 1.0d : 0.0d);
                    sb8.append(";maskAlpha=0.0;");
                    String string6 = sb8.toString();
                    arrayList3.add(string6);
                    map.put("tiltCandyParams", string6);
                }
            }
            if (f10 < 3.0f) {
                HashMap map2 = new HashMap(2);
                C0594m2.l(i10, map2, "width", i11, "height");
                map.put("previewSize", map2);
                if ((this.f8792a & 1) != 0) {
                    C1110b c1110bC3 = f.c(iL, i17);
                    map.put("filterId", Integer.valueOf(iL));
                    EffectController.q().getClass();
                    map.put("needDark", Boolean.valueOf(EffectController.z(iL)));
                    EffectController.q().getClass();
                    map.put("needNoise", Boolean.valueOf(EffectController.A(iL)));
                    EffectController.q().getClass();
                    map.put("needSharpen", Boolean.valueOf(EffectController.B(iL)));
                    map.put("lookupTableName", c1110bC3.f9473j);
                    map.put("effects", c1110bC3.f9475l);
                    map.put("effectDegree", Integer.valueOf(c1110bC3.f9474k));
                }
                if ((this.f8792a & 32) != 0) {
                    C1110b c1110bF4 = f(iH, i28);
                    map.put("cvFilterEffectId", Integer.valueOf(iH));
                    map.put("cvFilterLookupTableName", c1110bF4.f9473j);
                    map.put("cvFilterEffectDegree", Integer.valueOf(c1110bF4.f9474k));
                    map.put("cvFilterEffects", c1110bF4.f9475l);
                    EffectController.q().getClass();
                    EffectController.y();
                    map.put("cvFilterNeedDark", Boolean.TRUE);
                }
                if ((this.f8792a & 4) != 0) {
                    C1110b c1110bF5 = f(i20, i21);
                    map.put("toneEffectId", Integer.valueOf(i20));
                    map.put("toneLookupTableName", c1110bF5.f9473j);
                    map.put("toneEffectDegree", Integer.valueOf(c1110bF5.f9474k));
                    map.put("toneEffects", c1110bF5.f9475l);
                }
                if ((this.f8792a & 8) != 0) {
                    int i31 = i24;
                    C1110b c1110bF6 = f(i31, i25);
                    map.put("vibranceEffectId", Integer.valueOf(i31));
                    map.put("vibranceLookupTableName", c1110bF6.f9473j);
                    map.put("vibranceEffectDegree", Integer.valueOf(c1110bF6.f9474k));
                    map.put("vibranceEffects", c1110bF6.f9475l);
                }
                if ((this.f8792a & 16) != 0) {
                    C1110b c1110bC4 = f.c(i27, i26);
                    map.put("portraitStyleEffectId", Integer.valueOf(i27));
                    map.put("portraitStyleLookupTableName", c1110bC4.f9473j);
                    map.put("portraitStyleEffectDegree", Integer.valueOf(c1110bC4.f9474k));
                    map.put("portraitStyleEffects", c1110bC4.f9475l);
                    synchronized (EffectController.q().f12934F) {
                        f11 = r1.f12953v / 100.0f;
                    }
                    map.put("portraitStyleNeedDark", Boolean.valueOf(f11 > 0.0f));
                    synchronized (EffectController.q().f12934F) {
                        f12 = r1.f12954w / 100.0f;
                    }
                    map.put("portraitStyleNeedNoise", Boolean.valueOf(f12 > 0.0f));
                }
                if ((this.f8792a & 2) != 0) {
                    P0.c cVar3 = EffectController.q().f12956y;
                    int i32 = "circle".equals(((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160)) ? 1 : 2;
                    map.put("tiltShiftMode", Integer.valueOf(i32));
                    map.put("invertFlag", Integer.valueOf(cVar3.d));
                    if (i32 == 1) {
                        HashMap map3 = new HashMap(4);
                        RectF rectF2 = new RectF(cVar3.f6462a);
                        e(this, rectF2, i12 - i13);
                        map3.put(TtmlNode.LEFT, Float.valueOf(rectF2.left));
                        map3.put("top", Float.valueOf(rectF2.top));
                        map3.put(TtmlNode.RIGHT, Float.valueOf(rectF2.right));
                        map3.put("bottom", Float.valueOf(rectF2.bottom));
                        map.put("effectRect", map3);
                    } else {
                        PointF pointFC3 = d.c(cVar3.b);
                        int i33 = i12 - i13;
                        d(this, pointFC3, i33);
                        PointF pointFC4 = d.c(cVar3.f6463c);
                        d(this, pointFC4, i33);
                        HashMap map4 = new HashMap(2);
                        map4.put("x", Float.valueOf(pointFC3.x));
                        map4.put("y", Float.valueOf(pointFC3.y));
                        map.put("startPoint", map4);
                        HashMap map5 = new HashMap(2);
                        map5.put("x", Float.valueOf(pointFC4.x));
                        map5.put("y", Float.valueOf(pointFC4.y));
                        map.put("endPoint", map5);
                        map.put("rangeWidth", Float.valueOf(cVar3.e));
                    }
                }
            }
            this.b = new JSONObject(map);
        }
    }
}
