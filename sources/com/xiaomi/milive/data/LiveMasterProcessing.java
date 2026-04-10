package com.xiaomi.milive.data;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.view.LifecycleOwner;
import com.android.camera.data.observeable.RxData;
import h0.AbstractC2668c;
import io.reactivex.functions.Consumer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class LiveMasterProcessing extends AbstractC2668c {
    public static final int EXECUTE_COMBINE = 13;
    public static final int EXECUTE_CONCAT = 6;
    public static final int IDLE = 1;
    public static final int PREVIEW_PAUSE = 7;
    public static final int PREVIEW_PENDING_PLAY = 9;
    public static final int PREVIEW_PENDING_STOP = 11;
    public static final int PREVIEW_PLAYING = 10;
    public static final int PREVIEW_PREPARED = 8;
    public static final int PREVIEW_STOP = 12;
    public static final int RECORDING_DONE = 5;
    public static final int RECORDING_PAUSE = 3;
    public static final int RECORDING_PREPARE = 2;
    public static final int RECORDING_PROGRESS = 4;
    public static final int SAVE_COMPLETE = 14;
    public static final int SAVE_ERROR = 15;
    private LiveWorkspaceItem mCurrentWorkspaceItem;
    private EffectItem mEffectItem;
    private boolean mIsEspDisplayOn;
    private boolean mIsWorkSpaceRecording;
    private RxData<Integer> mRxProcessingState = new RxData<>(1);
    private String mType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LiveMasterState {
    }

    @Override // h0.AbstractC2668c
    public boolean achieveEndOfCycle() {
        return ((Integer) this.mRxProcessingState.b).intValue() == 14 || ((Integer) this.mRxProcessingState.b).intValue() == 15;
    }

    public EffectItem getCurrentEffect() {
        return this.mEffectItem;
    }

    @SuppressLint({"WrongConstant"})
    public int getCurrentState() {
        return ((Integer) this.mRxProcessingState.b).intValue();
    }

    public LiveWorkspaceItem getCurrentWorkspaceItem() {
        if (this.mCurrentWorkspaceItem == null) {
            this.mCurrentWorkspaceItem = LiveWorkspaceItem.createNew(Oc.a.d);
        }
        return this.mCurrentWorkspaceItem;
    }

    public String getType() {
        return TextUtils.isEmpty(this.mType) ? String.valueOf(1) : this.mType;
    }

    public boolean isEspDisplayOn() {
        return this.mIsEspDisplayOn;
    }

    public boolean isInWorkSpaceRecording() {
        return this.mIsWorkSpaceRecording;
    }

    public void reset() {
        rollbackData();
    }

    @Override // h0.AbstractC2668c
    public void rollbackData() {
        this.mRxProcessingState.c(1);
    }

    public void setCurrentEffect(EffectItem effectItem) {
        this.mEffectItem = effectItem;
    }

    public void setCurrentType(String str) {
        this.mType = str;
    }

    public void setCurrentWorkspaceItem(LiveWorkspaceItem liveWorkspaceItem) {
        this.mCurrentWorkspaceItem = liveWorkspaceItem;
    }

    public void setEspDisplay(boolean z4) {
        this.mIsEspDisplayOn = z4;
    }

    public void setWorkSpaceRecording(boolean z4) {
        this.mIsWorkSpaceRecording = z4;
    }

    public void startObservable(LifecycleOwner lifecycleOwner, Consumer<RxData.c<Integer>> consumer) {
        this.mRxProcessingState.a(lifecycleOwner).subscribe(consumer);
    }

    @MainThread
    public void updateState(int i10) {
        this.mRxProcessingState.b(Integer.valueOf(i10));
        judge();
    }
}
