package F0;

import A.S;
import Me.C;
import android.view.Surface;
import com.android.camera.log.Log;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements C {
    @Override // Me.C
    public final void a(Ge.a aVar, Surface surface, int i10, int i11, boolean z4) {
        try {
            Surface.class.getDeclaredMethod("setScalingMode", Integer.TYPE).invoke(surface, 1);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("ScreenOrientationManager", S.h(e, new StringBuilder("createScalingModeListener: ")), new Object[0]);
        }
    }
}
