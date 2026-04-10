package m3;

import com.android.camera.litegallery.RecyclerVideo2ItemHolder;
import miuix.miuixbasewidget.widget.HyperProgressSeekBar;

/* JADX INFO: renamed from: m3.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC2948D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24021a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC2948D(Object obj, int i10) {
        this.f24021a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.b;
        switch (this.f24021a) {
            case 0:
                RecyclerVideo2ItemHolder recyclerVideo2ItemHolder = (RecyclerVideo2ItemHolder) obj;
                if (recyclerVideo2ItemHolder.f15523f.c()) {
                    HyperProgressSeekBar hyperProgressSeekBar = recyclerVideo2ItemHolder.f15526i;
                    int currentPosition = recyclerVideo2ItemHolder.f15523f.getCurrentPosition();
                    String str = g.f24032a;
                    hyperProgressSeekBar.setProgress(currentPosition / 1000);
                }
                recyclerVideo2ItemHolder.f15530m.postDelayed(this, 500L);
                break;
            default:
                qh.e eVar = ((rh.h) obj).f28046j;
                if (eVar != null) {
                    eVar.j();
                }
                break;
        }
    }
}
