package Oc;

import A.W3;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.ActivityBase;
import com.miui.support.drawable.CardStateDrawable;
import vi.k;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6221a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6222c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ e(Bitmap bitmap, int i10, ActivityBase activityBase) {
        this.f6222c = bitmap;
        this.b = i10;
        this.d = activityBase;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6221a) {
            case 0:
                W3 w3C = W3.c(null, (Bitmap) this.f6222c, this.b, true);
                w3C.d = true;
                ((ActivityBase) this.d).Vi().g(w3C, true, true, true);
                break;
            default:
                k kVar = (k) this.f6222c;
                kVar.getClass();
                PreferenceViewHolder preferenceViewHolder = (PreferenceViewHolder) this.d;
                Drawable foreground = preferenceViewHolder.itemView.getForeground();
                if (foreground instanceof CardStateDrawable) {
                    ((CardStateDrawable) foreground.mutate()).d(kVar.f29655u, this.b);
                    preferenceViewHolder.itemView.setForeground(foreground);
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ e(k kVar, PreferenceViewHolder preferenceViewHolder, int i10) {
        this.f6222c = kVar;
        this.d = preferenceViewHolder;
        this.b = i10;
    }
}
