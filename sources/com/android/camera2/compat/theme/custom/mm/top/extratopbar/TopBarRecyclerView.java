package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarRecyclerView extends RecyclerView {
    private int mDegree;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public TopBarRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public int getDegree() {
        return this.mDegree;
    }

    public void setDegree(int i10) {
        this.mDegree = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @JacocoForceIgnore
    public TopBarRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
