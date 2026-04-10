package q5;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.camera.ui.j0;
import f0.v0;

/* JADX INFO: renamed from: q5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3182c {
    int getIsBack();

    View getParentView();

    boolean getSnapFromSuspendShutter();

    Drawable getSuspendShutterAnimateDrawable();

    int getSuspendShutterVisibility();

    void setParameters(v0 v0Var);

    void setSnapAnimateListener(InterfaceC3181b interfaceC3181b);

    void setSuspendShutterSnapListener(j0 j0Var);

    void setSuspendShutterVisibility(int i10);
}
