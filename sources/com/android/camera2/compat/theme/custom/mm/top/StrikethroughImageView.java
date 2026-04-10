package com.android.camera2.compat.theme.custom.mm.top;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera2.compat.theme.custom.mm.top.IStrikethrough;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class StrikethroughImageView extends LottieAnimationView implements IStrikethrough {
    private final RectF mLayerRect;
    private Optional<StrikethroughDrawable> mStrikethroughDrawable;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StrikethroughImageView(Context context) {
        this(context, null);
    }

    public void clear() {
        setVisibility(8);
        setTag(null);
        setOnClickListener(null);
        setImageResource(0);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void init() {
        this.mStrikethroughDrawable.ifPresent(new com.android.camera.features.mode.capture.j(19));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.mLayerRect.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.saveLayer(this.mLayerRect, null);
        super.onDraw(canvas);
        this.mStrikethroughDrawable.ifPresent(new com.android.camera.module.P(1, canvas, getColorFilter()));
        canvas.restore();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void reset() {
        this.mStrikethroughDrawable.ifPresent(new Uc.b(26));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void showStrikethrough(IStrikethrough.IStrikethroughCallable iStrikethroughCallable, int i10) {
        this.mStrikethroughDrawable.ifPresent(new b2.f(iStrikethroughCallable, i10, 2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public StrikethroughImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLayerRect = new RectF();
        setFocusable(false);
        this.mStrikethroughDrawable = Optional.of(new StrikethroughDrawable(this));
    }
}
