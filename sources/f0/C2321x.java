package f0;

import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import w7.C3593b;

/* JADX INFO: renamed from: f0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2321x extends com.android.camera.data.data.c implements w0 {
    public static final List<Integer> e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0996g f21983a;
    public String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21984c;
    public int d;

    static {
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{171}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        e = Collections.unmodifiableList(arrayList);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        C0996g c0996g = aVar2.f12822c;
        int i10 = aVar2.f12821a;
        int i11 = aVar2.b;
        this.d = com.android.camera.data.data.m.a();
        boolean z4 = false;
        if (isSupportMode(i10)) {
            if (i11 == 0) {
                this.f21983a = c0996g;
                if (c0996g.s().byteValue() <= 0) {
                    this.f21984c = false;
                    return;
                }
                this.mItems = initItems();
                if (this.mItems != null && this.mItems.size() > 1) {
                    z4 = true;
                }
                this.f21984c = z4;
                return;
            }
            C3593b.C0436b.f29857a.e.getClass();
        }
        this.f21984c = false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        List<com.android.camera.data.data.d> items = getItems();
        if (items != null) {
            Iterator<com.android.camera.data.data.d> it = items.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(str, it.next().f12804p)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        boolean z4;
        String str2;
        String str3;
        if (!this.f21984c) {
            return new Pair<>(1, str);
        }
        z4 = this.d == 4;
        str.getClass();
        str2 = ExifInterface.GPS_MEASUREMENT_2D;
        str3 = null;
        switch (str) {
            case "SOFT":
                if (z4) {
                    str2 = "4";
                }
                str3 = str2;
                break;
            case "WIDE":
                if (z4) {
                    str3 = "5";
                    break;
                }
                break;
            case "FOCUS":
                if (!z4) {
                    str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                }
                str3 = str2;
                break;
            case "HUMANITIES":
                if (!z4) {
                    str3 = ExifInterface.GPS_MEASUREMENT_3D;
                    break;
                }
                break;
            case "PORTRAIT":
                str3 = z4 ? null : "4";
                break;
            case "BUBBLE":
                if (z4) {
                    str3 = "6";
                    break;
                }
                break;
            case "STANDARD":
                str3 = SessionDescription.SUPPORTED_SDP_VERSION;
                break;
        }
        return (str3 == null || !Arrays.asList(this.b).contains(str3)) ? new Pair<>(1, str) : new Pair<>(0, str3);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return this.d == 21 ? O9.f.beauty_lens : O9.f.cv_lens_title;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            this.mItems = initItems();
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return C0644w3.i("pref_portrait_cv_lens_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningCvLens";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<com.android.camera.data.data.d> initItems() {
        String[] strArr;
        List<com.android.camera.data.data.d> listInitCvLens4Items;
        int i10;
        char c6;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = -1;
        int i16 = 4;
        int i17 = 3;
        if (this.f21983a == null) {
            return new ArrayList();
        }
        int i18 = this.d;
        char c10 = 21;
        if (i18 == 21) {
            strArr = new String[]{SessionDescription.SUPPORTED_SDP_VERSION, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D};
        } else if (i18 == 1) {
            strArr = new String[]{SessionDescription.SUPPORTED_SDP_VERSION, ExifInterface.GPS_MEASUREMENT_3D, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D};
        } else if (i18 == 4) {
            b0 b0Var = (b0) Z.a.i().v(b0.class);
            if (b0Var.k() == null) {
                this.b = new String[0];
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<Integer> it = b0Var.k().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toString());
                }
                this.b = (String[]) arrayList.toArray(new String[0]);
            }
            strArr = this.b;
        } else {
            HashMap<Integer, Float> mapH = C0998h.h();
            if (mapH == null) {
                strArr = new String[0];
                this.b = strArr;
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(SessionDescription.SUPPORTED_SDP_VERSION);
                if (mapH.getOrDefault(4, Float.valueOf(0.0f)).floatValue() > 0.0f) {
                    arrayList2.add(ExifInterface.GPS_MEASUREMENT_3D);
                }
                if (mapH.getOrDefault(2, Float.valueOf(0.0f)).floatValue() > 0.0f) {
                    arrayList2.add(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                }
                if (mapH.getOrDefault(5, Float.valueOf(0.0f)).floatValue() > 0.0f) {
                    arrayList2.add("4");
                }
                if (mapH.getOrDefault(3, Float.valueOf(0.0f)).floatValue() > 0.0f) {
                    arrayList2.add(ExifInterface.GPS_MEASUREMENT_2D);
                }
                String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
                this.b = strArr2;
                strArr = strArr2;
            }
        }
        if (this.d == 4) {
            listInitCvLens4Items = ComponentThemeCompat.getImpl().getComponentThemeCVLens().initCvLens4Items(strArr);
        } else {
            ArrayList arrayList3 = new ArrayList();
            int length = strArr.length;
            int i19 = 0;
            while (i19 < length) {
                String str = strArr[i19];
                str.getClass();
                switch (str.hashCode()) {
                    case 48:
                        i10 = !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? i15 : 0;
                        break;
                    case 49:
                        i10 = !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? i15 : 1;
                        break;
                    case 50:
                        i10 = !str.equals(ExifInterface.GPS_MEASUREMENT_2D) ? i15 : 2;
                        break;
                    case 51:
                        i10 = !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? i15 : i17;
                        break;
                    case 52:
                        i10 = !str.equals("4") ? i15 : i16;
                        break;
                    default:
                        i10 = i15;
                        break;
                }
                switch (i10) {
                    case 0:
                        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                        dVar.f12793c = i15;
                        dVar.d = i15;
                        dVar.e = i15;
                        dVar.f12794f = i15;
                        dVar.f12797i = i15;
                        dVar.f12798j = i15;
                        dVar.f12799k = i15;
                        dVar.f12814z = 0;
                        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                        int i20 = this.d;
                        c6 = 21;
                        dVar.f12793c = i20 == 21 ? O9.c.ic_2_lighting_none_cv : i20 == 4 ? O9.c.ic_cv_lens_four_none : O9.c.ic_cv_lens_none;
                        dVar.f12794f = O9.c.ic_vector_cv_lens;
                        dVar.f12799k = (i20 == 3 && com.android.camera.data.data.m.a() == 4) ? O9.f.cv_lens_none : O9.f.cv_lens_standard;
                        i11 = 3;
                        if (this.d == 3) {
                            i12 = 4;
                            if (com.android.camera.data.data.m.a() == 4) {
                                i13 = O9.f.cv_lens_none;
                            }
                            dVar.f12801m = i13;
                            arrayList3.add(dVar);
                            i14 = 1;
                            continue;
                            i19 += i14;
                            i16 = i12;
                            i15 = -1;
                            int i21 = i11;
                            c10 = c6;
                            i17 = i21;
                        } else {
                            i12 = 4;
                        }
                        i13 = O9.f.cv_lens_standard;
                        dVar.f12801m = i13;
                        arrayList3.add(dVar);
                        i14 = 1;
                        continue;
                        i19 += i14;
                        i16 = i12;
                        i15 = -1;
                        int i212 = i11;
                        c10 = c6;
                        i17 = i212;
                        break;
                    case 1:
                        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                        dVar2.f12793c = i15;
                        dVar2.d = i15;
                        dVar2.e = i15;
                        dVar2.f12794f = i15;
                        dVar2.f12797i = i15;
                        dVar2.f12798j = i15;
                        dVar2.f12799k = i15;
                        dVar2.f12814z = 0;
                        dVar2.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                        dVar2.f12793c = this.d == 21 ? O9.c.ic_beauty_lens_swirly_bokeh : O9.c.ic_cv_lens_50mm;
                        dVar2.f12794f = O9.c.ic_vector_cv_lens;
                        int i22 = O9.f.cv_lens_rotary_focus;
                        dVar2.f12799k = i22;
                        String.format(Global.getContext().getString(O9.f.cv_lens_50mm), 50);
                        dVar2.f12801m = i22;
                        arrayList3.add(dVar2);
                        break;
                    case 2:
                        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                        dVar3.f12793c = i15;
                        dVar3.d = i15;
                        dVar3.e = i15;
                        dVar3.f12794f = i15;
                        dVar3.f12797i = i15;
                        dVar3.f12798j = i15;
                        dVar3.f12799k = i15;
                        dVar3.f12814z = 0;
                        dVar3.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
                        dVar3.f12793c = this.d == 21 ? O9.c.ic_beauty_lens_soft_focus : O9.c.ic_cv_lens_90mm;
                        dVar3.f12794f = O9.c.ic_vector_cv_lens;
                        int i23 = O9.f.cv_lens_soft_focus;
                        dVar3.f12799k = i23;
                        String.format(Global.getContext().getString(O9.f.cv_lens_90mm), 90);
                        dVar3.f12801m = i23;
                        arrayList3.add(dVar3);
                        break;
                    case 3:
                        com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                        dVar4.d = i15;
                        dVar4.e = i15;
                        dVar4.f12797i = i15;
                        dVar4.f12798j = i15;
                        dVar4.f12814z = 0;
                        dVar4.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
                        dVar4.f12793c = O9.c.ic_cv_lens_35mm;
                        dVar4.f12794f = O9.c.ic_vector_cv_lens;
                        int i24 = O9.f.cv_lens_humanities;
                        dVar4.f12799k = i24;
                        String.format(Global.getContext().getString(O9.f.cv_lens_35mm), 35);
                        dVar4.f12801m = i24;
                        arrayList3.add(dVar4);
                        break;
                    case 4:
                        com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                        dVar5.d = i15;
                        dVar5.e = i15;
                        dVar5.f12797i = i15;
                        dVar5.f12798j = i15;
                        dVar5.f12814z = 0;
                        dVar5.f12804p = "4";
                        dVar5.f12793c = O9.c.ic_cv_lens_75mm;
                        dVar5.f12794f = O9.c.ic_vector_cv_lens;
                        int i25 = O9.f.cv_lens_portrait;
                        dVar5.f12799k = i25;
                        String.format(Global.getContext().getString(O9.f.cv_lens_35mm), 75);
                        dVar5.f12801m = i25;
                        arrayList3.add(dVar5);
                        break;
                    default:
                        i12 = i16;
                        i14 = 1;
                        char c11 = c10;
                        i11 = i17;
                        c6 = c11;
                        continue;
                        i19 += i14;
                        i16 = i12;
                        i15 = -1;
                        int i2122 = i11;
                        c10 = c6;
                        i17 = i2122;
                        break;
                }
                i12 = 4;
                i14 = 1;
                c6 = 21;
                i11 = 3;
                i19 += i14;
                i16 = i12;
                i15 = -1;
                int i21222 = i11;
                c10 = c6;
                i17 = i21222;
            }
            listInitCvLens4Items = arrayList3;
        }
        this.mItems = Collections.unmodifiableList(listInitCvLens4Items);
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 171;
    }
}
