package o9;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.cam.watermark.b;

/* JADX INFO: renamed from: o9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3101a extends b {
    @Override // com.xiaomi.cam.watermark.b
    public final void R(String str) {
        super.R(str);
        if (str.equals("location_off")) {
            O("layout_loc_off");
        } else {
            O(TtmlNode.TAG_LAYOUT);
        }
    }

    @Override // com.xiaomi.cam.watermark.b
    public final void h(boolean z4) {
        super.h(z4);
        if (z4) {
            O(TtmlNode.TAG_LAYOUT);
        } else {
            O("layout_loc_off");
        }
    }
}
