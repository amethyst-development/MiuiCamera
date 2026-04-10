package gd;

import android.view.KeyEvent;
import android.widget.TextView;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: renamed from: gd.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2645d implements TextView.OnEditorActionListener {
    @Override // android.widget.TextView.OnEditorActionListener
    @JacocoForceIgnore
    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return keyEvent != null && (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 61);
    }
}
