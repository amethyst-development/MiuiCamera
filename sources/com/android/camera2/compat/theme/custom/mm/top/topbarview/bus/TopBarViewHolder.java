package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarViewHolder extends TopBarView.TopBarViewHolder {
    @JacocoForceIgnore
    public TopBarViewHolder(@NonNull View view) {
        super(view);
    }

    public static LiveVideoQualityImageViewHolder createLiveVideoQualityImageViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new LiveVideoQualityImageViewHolder(createView(viewGroup, i10));
    }

    public static StrikethroughImageViewHolder createStrikethroughImageViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new StrikethroughImageViewHolder(createView(viewGroup, i10));
    }

    @JacocoForceIgnore
    public static StrikethroughTextViewHolder createStrikethroughTextViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new StrikethroughTextViewHolder(createView(viewGroup, i10));
    }

    public static TimerBurstViewHolder createTimerBurstViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new TimerBurstViewHolder(createView(viewGroup, i10));
    }

    public static VideoQualityImageViewHolder createVideoQualityImageViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new VideoQualityImageViewHolder(createView(viewGroup, i10));
    }

    public static VideoQualityTextViewHolder createVideoQualityTextViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new VideoQualityTextViewHolder(createView(viewGroup, i10));
    }

    public static View createView(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 6 ? i10 != 7 ? i10 != 8 ? androidx.appcompat.widget.a.d(viewGroup, R.layout.ena, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.en_, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.en9, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.end, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.enb, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.enc, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.ene, viewGroup, false);
    }

    public static TopBarViewHolder createViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 6 ? i10 != 7 ? createStrikethroughImageViewHolder(viewGroup, i10) : createLiveVideoQualityImageViewHolder(viewGroup, i10) : createVideoQualityImageViewHolder(viewGroup, i10) : createStrikethroughTextViewHolder(viewGroup, i10) : createTimerBurstViewHolder(viewGroup, i10) : createVideoQualityTextViewHolder(viewGroup, i10);
    }

    public void updateView(h hVar) {
    }
}
