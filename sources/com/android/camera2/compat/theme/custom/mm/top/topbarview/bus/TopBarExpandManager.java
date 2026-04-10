package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import A.N2;
import A.S3;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.VideoQualityFpsColorImageView;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.expandview.TopBarExpandAdapter;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.expandview.TopBarExpandView;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarExpandManager implements View.OnClickListener {
    private static final String TAG = "TopBarExpandManager";
    private ViewInfo mAnchorViewInfo;
    private Callback mCallback;
    private c mComponentData;
    private int mCurrentExpandConfigItem;
    private String mCurrentSelectValue;
    private int mDegree;
    private boolean mIsItemAnimateRunning;
    private ExpandItemAnimator mItemAnimator = new MoveExpandItemAnimator();
    private Runnable mItemAnimatorRunner = new S3(this, 28);
    private TopBarExpandAdapter mTopBarExpandAdapter;
    private TopBarExpandView mTopBarExpandView;

    public interface Callback {
        void onExpandClickFlash(View view, String str);

        void onExpandClickMeter(View view, String str);

        void onExpandClickRatio(View view, String str);

        void onExpandClickRaw(View view, String str);

        void onExpandClickSlowVideoFps(View view, String str);

        void onExpandClickSlowVideoQuality(View view, String str);

        void onExpandClickTimer(View view, String str);

        void onExpandClickUltraPixel(View view, String str);

        void onExpandClickVideoFps(View view, String str);

        void onExpandClickVideoQuality(View view, String str);

        void onExpandViewEnd();

        void onExpandViewStart();

        void onUnexpandViewEnd();

        void onUnexpandViewStart();
    }

    public static class ViewInfo {
        public int left;
        public int top;

        public ViewInfo(View view) {
            if (!(view instanceof VideoQualityFpsColorImageView)) {
                this.left = view.getLeft();
                this.top = view.getTop();
            } else {
                VideoQualityFpsColorImageView videoQualityFpsColorImageView = (VideoQualityFpsColorImageView) view;
                this.left = videoQualityFpsColorImageView.getAnimateLeft();
                this.top = videoQualityFpsColorImageView.getAnimateTop();
            }
        }
    }

    public TopBarExpandManager(TopBarExpandView topBarExpandView, Callback callback) {
        this.mTopBarExpandView = topBarExpandView;
        this.mCallback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideExpandView() {
        this.mTopBarExpandView.removeAllViews();
        this.mTopBarExpandView.setVisibility(8);
        this.mCurrentSelectValue = null;
        this.mAnchorViewInfo = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandView$1(View view) {
        this.mTopBarExpandView.setLayoutCallable(null);
        if (view == null) {
            return;
        }
        ViewInfo viewInfo = new ViewInfo(view);
        this.mAnchorViewInfo = viewInfo;
        int i10 = viewInfo.left;
        int i11 = viewInfo.top;
        for (int i12 = 0; i12 < this.mTopBarExpandView.getChildCount(); i12++) {
            View childAt = this.mTopBarExpandView.getChildAt(i12);
            this.mItemAnimator.animate(childAt, i10, i11, childAt.getLeft(), childAt.getTop(), (childAt.getTag() == null || !Objects.equals(((d) childAt.getTag()).f12804p, this.mCurrentSelectValue)) ? 0.0f : childAt.getAlpha(), childAt.getAlpha());
        }
        this.mItemAnimator.setAnimatorListener(new ExpandItemAnimator.ItemAnimatorListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.1
            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator.ItemAnimatorListener
            public void onAnimationFinished(@NonNull View view2) {
                TopBarExpandManager.this.mItemAnimator.setAnimatorListener(null);
                if (TopBarExpandManager.this.mCallback != null) {
                    TopBarExpandManager.this.mCallback.onExpandViewEnd();
                }
                TopBarExpandManager.this.mIsItemAnimateRunning = false;
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator.ItemAnimatorListener
            public void onAnimationStart(@NonNull View view2) {
                if (TopBarExpandManager.this.mCallback != null) {
                    TopBarExpandManager.this.mCallback.onExpandViewStart();
                }
            }
        });
        ViewCompat.postOnAnimation(this.mTopBarExpandView, this.mItemAnimatorRunner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        ExpandItemAnimator expandItemAnimator = this.mItemAnimator;
        if (expandItemAnimator != null) {
            expandItemAnimator.runPendingAnimations();
        }
    }

    public void expandView(c cVar, View view, int i10, int i11, int i12) {
        TopBarExpandView topBarExpandView = this.mTopBarExpandView;
        if (topBarExpandView == null || topBarExpandView.getVisibility() == 0) {
            return;
        }
        this.mIsItemAnimateRunning = true;
        this.mComponentData = cVar;
        this.mCurrentSelectValue = cVar.getComponentValue(i12);
        this.mCurrentExpandConfigItem = i10;
        this.mTopBarExpandView.removeAllViews();
        this.mTopBarExpandView.setVisibility(0);
        TopBarExpandAdapter topBarExpandAdapter = new TopBarExpandAdapter(cVar.getItems(), this.mCurrentSelectValue, i11, this);
        this.mTopBarExpandAdapter = topBarExpandAdapter;
        topBarExpandAdapter.setDegree(this.mDegree);
        this.mTopBarExpandView.setLayoutCallable(new N1.a(this, view));
        this.mTopBarExpandView.setAdapter(this.mTopBarExpandAdapter);
    }

    public boolean isItemAnimateRunning() {
        ExpandItemAnimator expandItemAnimator = this.mItemAnimator;
        if (expandItemAnimator == null) {
            return false;
        }
        return this.mIsItemAnimateRunning || expandItemAnimator.isRunning();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = ((d) view.getTag()).f12804p;
        if (this.mCallback == null || TextUtils.equals(this.mCurrentSelectValue, str)) {
            unexpandViews(true);
            return;
        }
        if (isItemAnimateRunning()) {
            Log.d(TAG, "topbar expand onclick itemAnimateRunning", new Object[0]);
            return;
        }
        Log.d(TAG, N2.g("topbar expand onclick value=", str), new Object[0]);
        this.mTopBarExpandAdapter.setCurrentSelectValue(str);
        this.mCurrentSelectValue = str;
        int i10 = this.mCurrentExpandConfigItem;
        if (i10 == 173) {
            this.mCallback.onExpandClickVideoQuality(view, str);
        } else if (i10 == 174) {
            this.mCallback.onExpandClickVideoFps(view, str);
        } else if (i10 == 193) {
            this.mCallback.onExpandClickFlash(view, str);
        } else if (i10 == 204) {
            this.mCallback.onExpandClickSlowVideoFps(view, str);
        } else if (i10 == 226) {
            this.mCallback.onExpandClickTimer(view, str);
        } else if (i10 == 237) {
            this.mCallback.onExpandClickRaw(view, str);
        } else if (i10 == 209) {
            this.mCallback.onExpandClickUltraPixel(view, str);
        } else if (i10 == 210) {
            this.mCallback.onExpandClickRatio(view, str);
        } else if (i10 == 213) {
            this.mCallback.onExpandClickSlowVideoQuality(view, str);
        } else if (i10 == 214) {
            this.mCallback.onExpandClickMeter(view, str);
        }
        unexpandViews(true);
    }

    public void reCheckSelectedValueWhileExpand(int i10) {
        if (this.mComponentData == null || this.mTopBarExpandView.getVisibility() != 0) {
            return;
        }
        String componentValue = this.mComponentData.getComponentValue(i10);
        this.mCurrentSelectValue = componentValue;
        TopBarExpandAdapter topBarExpandAdapter = this.mTopBarExpandAdapter;
        if (topBarExpandAdapter != null) {
            topBarExpandAdapter.setCurrentSelectValue(componentValue);
        }
        TopBarExpandView topBarExpandView = this.mTopBarExpandView;
        if (topBarExpandView != null) {
            topBarExpandView.notifyDataChanged(true);
        }
    }

    public void setDegree(int i10) {
        this.mDegree = i10;
        TopBarExpandAdapter topBarExpandAdapter = this.mTopBarExpandAdapter;
        if (topBarExpandAdapter != null) {
            topBarExpandAdapter.setDegree(i10);
        }
    }

    public boolean unexpandViews(boolean z4) {
        TopBarExpandView topBarExpandView = this.mTopBarExpandView;
        if (topBarExpandView == null || topBarExpandView.getVisibility() != 0) {
            return false;
        }
        this.mItemAnimator.cancelAnimate();
        this.mComponentData = null;
        if (z4) {
            ViewInfo viewInfo = this.mAnchorViewInfo;
            if (viewInfo == null) {
                return false;
            }
            this.mIsItemAnimateRunning = true;
            int i10 = viewInfo.left;
            int i11 = viewInfo.top;
            for (int i12 = 0; i12 < this.mTopBarExpandView.getChildCount(); i12++) {
                View childAt = this.mTopBarExpandView.getChildAt(i12);
                this.mItemAnimator.animate(childAt, childAt.getLeft(), childAt.getTop(), i10, i11, childAt.getAlpha(), (childAt.getTag() == null || !Objects.equals(((d) childAt.getTag()).f12804p, this.mCurrentSelectValue)) ? 0.0f : childAt.getAlpha());
            }
            this.mItemAnimator.setAnimatorListener(new ExpandItemAnimator.ItemAnimatorListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.2
                @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator.ItemAnimatorListener
                public void onAnimationFinished(@NonNull View view) {
                    TopBarExpandManager.this.mItemAnimator.setAnimatorListener(null);
                    if (TopBarExpandManager.this.mCallback != null) {
                        TopBarExpandManager.this.mCallback.onUnexpandViewEnd();
                    }
                    TopBarExpandManager.this.hideExpandView();
                    TopBarExpandManager.this.mIsItemAnimateRunning = false;
                }

                @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator.ItemAnimatorListener
                public void onAnimationStart(@NonNull View view) {
                    if (TopBarExpandManager.this.mCallback != null) {
                        TopBarExpandManager.this.mCallback.onUnexpandViewStart();
                    }
                }
            });
            ViewCompat.postOnAnimation(this.mTopBarExpandView, this.mItemAnimatorRunner);
        } else {
            Callback callback = this.mCallback;
            if (callback != null) {
                callback.onUnexpandViewStart();
                this.mCallback.onUnexpandViewEnd();
            }
            hideExpandView();
            this.mIsItemAnimateRunning = false;
        }
        return true;
    }
}
