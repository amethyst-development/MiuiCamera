package w9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f29886a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f29887c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29889g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29893k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<Integer> f29888f = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<Float> f29890h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap<Integer, Float> f29891i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f29892j = new HashMap();

    public final String toString() {
        return "BokehInfo{zoomFocalStart=" + this.f29886a + ", zoomFocalEnd=" + this.b + ", equivalentFocalLength135=" + this.f29887c + ", zoomFocalGroup=" + this.d + ", isSupportZoom=" + this.e + ", madridModeList=" + this.f29888f + ", defaultMadridMode=" + this.f29889g + ", apertures=" + this.f29890h + ", defaultaperture=" + Arrays.toString(this.f29891i.values().toArray()) + ", previewSizes=" + this.f29892j + '}';
    }
}
