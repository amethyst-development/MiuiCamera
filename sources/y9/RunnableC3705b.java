package y9;

import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;

/* JADX INFO: renamed from: y9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC3705b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30312a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC3705b(Object obj, int i10) {
        this.f30312a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.widget.RelativeLayout, y9.h$c] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30312a) {
            case 0:
                ?? r12 = ((C3706c) this.b).f30334l;
                if (r12 != 0) {
                    r12.onVideoRenderStart();
                }
                break;
            default:
                FragmentOCRContent.Cb((FragmentOCRContent) this.b);
                break;
        }
    }
}
