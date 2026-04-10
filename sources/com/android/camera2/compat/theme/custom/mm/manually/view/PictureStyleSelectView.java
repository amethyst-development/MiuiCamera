package com.android.camera2.compat.theme.custom.mm.manually.view;

import A.C0628t2;
import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.data.data.c;
import com.android.camera.ui.PictureStyleView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleSelectView extends DiverseRecyclerView {
    protected int mBackgroundColor;
    private int mBigRadius;
    protected c mComponentData;
    protected int mCurrentPointIndex;
    protected Paint mDrawBackgroundPaint;
    private int mInnerHeight;
    protected int mInnerMarginHorizontal;
    private int mInnerMarginVertical;
    private boolean mIsRLT;
    protected int mMiniSmallColor;
    protected int mMiniSmallRadius;
    private PictureStyleView.a mPictureStyleListener;
    protected int mPointCount;
    protected List<Float> mPointsXList;
    protected float mPointsY;
    private int mSmallColor;
    private int mSmallRadius;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PictureStyleSelectView(@NonNull Context context) {
        super(context);
        this.mCurrentPointIndex = 1;
        this.mBigRadius = 0;
        this.mSmallRadius = 0;
        this.mMiniSmallRadius = 0;
        this.mPointsXList = new ArrayList();
        this.mPointCount = 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.view.DiverseRecyclerView
    public void scrollToCenter(View view) {
        int[] iArrCalculateDistanceToFinalSnap = this.mSnapHelper.calculateDistanceToFinalSnap(getLayoutManager(), view);
        scroll(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
    }

    public void setData(c cVar) {
        this.mComponentData = cVar;
        this.mPointCount = cVar.getItems().size();
        requestLayout();
        if (C0628t2.f402f.d) {
            setClickable(true);
        }
    }

    public PictureStyleSelectView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentPointIndex = 1;
        this.mBigRadius = 0;
        this.mSmallRadius = 0;
        this.mMiniSmallRadius = 0;
        this.mPointsXList = new ArrayList();
        this.mPointCount = 0;
    }

    public PictureStyleSelectView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mCurrentPointIndex = 1;
        this.mBigRadius = 0;
        this.mSmallRadius = 0;
        this.mMiniSmallRadius = 0;
        this.mPointsXList = new ArrayList();
        this.mPointCount = 0;
    }
}
