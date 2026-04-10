package d5;

/* JADX INFO: renamed from: d5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2197a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20664a;
    public String b = "value_focus_frame_undefined";

    public final void a(m mVar) {
        int i10 = mVar.f20684c;
        if (i10 == 4) {
            this.b = "value_focus_frame_face";
            return;
        }
        if (i10 == 1) {
            this.b = "value_focus_frame_manual";
        } else if (mVar.a()) {
            this.b = "value_focus_frame_auto";
        } else {
            this.b = "value_focus_frame_undefined";
        }
    }
}
