package b0;

import A.C0542c0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/* JADX INFO: renamed from: b0.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1334y0 extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11327a;
    public int b;

    public final String g(int i10, int i11) {
        this.b = i11;
        return super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getContentDescriptionString() {
        return O9.f.street_portraitstyle_custom_dark;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.street_portraitstyle_custom_dark;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            com.android.camera.data.data.d[] dVarArr = this.f11327a;
            if (dVarArr == null) {
                dVarArr = (com.android.camera.data.data.d[]) ((List) IntStream.range(100, 1).mapToObj(new C1332x0()).collect(Collectors.toList())).toArray(new com.android.camera.data.data.d[-99]);
                this.f11327a = dVarArr;
            }
            this.mItems = Arrays.asList(dVarArr);
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return C0542c0.k(new StringBuilder(), "_pref_street_style_dark_key", this.b);
    }

    @Override // com.android.camera.data.data.c
    public final String getRangeUpperInView() {
        return "100";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyDark";
    }
}
