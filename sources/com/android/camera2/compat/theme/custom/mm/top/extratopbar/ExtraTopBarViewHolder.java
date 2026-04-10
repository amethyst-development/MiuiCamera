package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.jacoco.JacocoForceIgnore;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ExtraTopBarViewHolder extends RecyclerView.ViewHolder {
    @JacocoForceIgnore
    public ExtraTopBarViewHolder(@NonNull View view) {
        super(view);
    }

    public abstract void updateView(h hVar);
}
