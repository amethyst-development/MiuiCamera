package f0;

import A.B2;
import A.C0589l2;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import f0.w0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f21902a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21903c;
    public boolean d;
    public int e;

    public m0(s0 s0Var) {
        super(s0Var);
        this.b = 160;
        this.f21903c = false;
        this.d = false;
        this.e = -1;
        this.f21902a = new SparseIntArray();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        this.f21903c = false;
        if (aVar2.e == 4) {
            this.f21902a.clear();
        }
        int i10 = this.mCurrentMode;
        int i11 = aVar2.f12821a;
        if (i11 != i10) {
            this.b = i10;
            this.mCurrentMode = i11;
            this.d = ((b0.D) Z.a.a().v(b0.D.class)).isEmpty() || this.b == 254;
        }
        Log.i(this.TAG, "reInit: mLastMode = " + this.b + " mCurrentMode = " + this.mCurrentMode + " isLastModeFlashEmpty = " + this.d, new Object[0]);
    }

    public final int g(int i10) {
        int i11 = this.f21902a.get(i10, -1);
        Log.i(this.TAG, B2.e(i10, i11, "getTopItemImageAnim: configItem = ", " animRes = "), new Object[0]);
        return i11;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.portrait_repair_tips;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningTopItemAnim";
    }

    public final void h(int i10, int i11) {
        this.f21902a.put(i10, i11);
        Log.i(this.TAG, B2.e(i10, i11, "setTopItemImageAnim: configItem = ", " newAnimRes = "), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(int i10, int i11) {
        int iG = g(i10);
        String str = this.TAG;
        StringBuilder sbB = C0589l2.b(i10, iG, "configItem = ", " lastAnimId = ", " newAnimId = ");
        sbB.append(i11);
        boolean z4 = false;
        Log.d(str, sbB.toString(), new Object[0]);
        if (i11 <= 0) {
            h(i10, i11);
            return false;
        }
        if (iG == -1) {
            h(i10, i11);
            return false;
        }
        if (i11 == iG) {
            h(i10, i11);
            return false;
        }
        boolean z7 = true;
        if (i10 == 205) {
            int i12 = O9.e.top_anim_portraitrepair_off;
            int i13 = O9.e.top_anim_portraitrepair_on;
            int i14 = O9.e.top_anim_portraitrepair_off_halo;
            int i15 = O9.e.top_anim_portraitrepair_on_halo;
            if (iG == i12 && i11 == i14) {
                Log.w(this.TAG, "no anim! portrait repair off -> portrait repair halo off", new Object[0]);
            } else if (iG == i14 && i11 == i12) {
                Log.w(this.TAG, "no anim! portrait repair halo off -> portrait repair off", new Object[0]);
            } else if (iG == i13 && i11 == i15) {
                Log.w(this.TAG, "no anim! portrait repair on -> portrait repair halo on", new Object[0]);
            } else if (iG == i15 && i11 == i13) {
                Log.w(this.TAG, "no anim! portrait repair halo on -> portrait repair on", new Object[0]);
            }
            z7 = z4;
        } else if (i10 == 206) {
            c4.j jVar = c4.i.f11670a;
            int iF = jVar.f(false, false);
            int iF2 = jVar.f(true, false);
            int iF3 = jVar.f(false, true);
            int iF4 = jVar.f(true, true);
            if (iG == iF && i11 == iF3) {
                Log.w(this.TAG, "no anim! live shot off -> live shot halo off", new Object[0]);
            } else if (iG == iF3 && i11 == iF) {
                Log.w(this.TAG, "no anim! live shot halo off -> live shot off", new Object[0]);
            } else if (iG == iF2 && i11 == iF4) {
                Log.w(this.TAG, "no anim! live shot on -> live shot halo on", new Object[0]);
            } else if (iG == iF4 && i11 == iF2) {
                Log.w(this.TAG, "no anim! live shot halo on -> live shot on", new Object[0]);
            } else {
                z4 = true;
            }
            z7 = z4;
        }
        this.e = g(i10);
        h(i10, i11);
        return z7;
    }

    public final void j() {
        int i10 = this.mCurrentMode;
        if (i10 == 160) {
            return;
        }
        this.b = i10;
        this.d = ((b0.D) Z.a.a().v(b0.D.class)).isEmpty();
        Log.d(this.TAG, "updateData: mLastMode = " + this.b + " isLastModeFlashEmpty = " + this.d, new Object[0]);
    }
}
