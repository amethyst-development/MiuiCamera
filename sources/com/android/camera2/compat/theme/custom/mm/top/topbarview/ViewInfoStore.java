package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import A.N;
import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;

/* JADX INFO: loaded from: classes2.dex */
public class ViewInfoStore {
    private static final boolean DEBUG = false;
    private static final String TAG = "TopBarView";
    private final ArrayMap<TopBarView.TopBarViewHolder, InfoRecord> mLayoutHolderMap = new ArrayMap<>();
    final LongSparseArray<TopBarView.TopBarViewHolder> mOldChangedHolders = new LongSparseArray<>();

    public static class InfoRecord {
        static final int FLAG_APPEAR = 2;
        static final int FLAG_DISAPPEARED = 1;
        static final int FLAG_POST = 8;
        static final int FLAG_PRE = 4;
        static final int FLAG_PRE_AND_POST = 12;
        int flags;

        @Nullable
        TopBarView.ItemAnimator.ItemHolderInfo postInfo;

        @Nullable
        TopBarView.ItemAnimator.ItemHolderInfo preInfo;

        private InfoRecord() {
        }

        public static InfoRecord obtain() {
            return new InfoRecord();
        }

        public static void recycle(InfoRecord infoRecord) {
            infoRecord.flags = 0;
            infoRecord.preInfo = null;
            infoRecord.postInfo = null;
        }
    }

    public interface ProcessCallback {
        void processAppeared(TopBarView.TopBarViewHolder topBarViewHolder, @Nullable TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo, TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        void processDisappeared(TopBarView.TopBarViewHolder topBarViewHolder, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        void processPersistent(TopBarView.TopBarViewHolder topBarViewHolder, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo2);
    }

    private TopBarView.ItemAnimator.ItemHolderInfo popFromLayoutStep(TopBarView.TopBarViewHolder topBarViewHolder, int i10) {
        InfoRecord infoRecordValueAt;
        TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        int iIndexOfKey = this.mLayoutHolderMap.indexOfKey(topBarViewHolder);
        if (iIndexOfKey >= 0 && (infoRecordValueAt = this.mLayoutHolderMap.valueAt(iIndexOfKey)) != null) {
            int i11 = infoRecordValueAt.flags;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                infoRecordValueAt.flags = i12;
                if (i10 == 4) {
                    itemHolderInfo = infoRecordValueAt.preInfo;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    itemHolderInfo = infoRecordValueAt.postInfo;
                }
                if ((i12 & 12) == 0) {
                    this.mLayoutHolderMap.removeAt(iIndexOfKey);
                    InfoRecord.recycle(infoRecordValueAt);
                }
                return itemHolderInfo;
            }
        }
        return null;
    }

    public void addToOldChangeHolders(long j10, TopBarView.TopBarViewHolder topBarViewHolder) {
        this.mOldChangedHolders.put(j10, topBarViewHolder);
        if (TopBarView.DEBUG_LOG) {
            Log.d("TopBarView", N.f(topBarViewHolder, new StringBuilder("ViewInfoStore::addToOldChangeHolders,")), new Object[0]);
        }
    }

    public void addToPostLayout(TopBarView.TopBarViewHolder topBarViewHolder, TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordObtain = this.mLayoutHolderMap.get(topBarViewHolder);
        if (infoRecordObtain == null) {
            infoRecordObtain = InfoRecord.obtain();
            this.mLayoutHolderMap.put(topBarViewHolder, infoRecordObtain);
        }
        infoRecordObtain.postInfo = itemHolderInfo;
        infoRecordObtain.flags |= 8;
        if (TopBarView.DEBUG_LOG) {
            Log.d("TopBarView", N.f(topBarViewHolder, new StringBuilder("ViewInfoStore::addToPostLayout,")), new Object[0]);
        }
    }

    public void addToPreLayout(TopBarView.TopBarViewHolder topBarViewHolder, TopBarView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordObtain = this.mLayoutHolderMap.get(topBarViewHolder);
        if (infoRecordObtain == null) {
            infoRecordObtain = InfoRecord.obtain();
            this.mLayoutHolderMap.put(topBarViewHolder, infoRecordObtain);
        }
        infoRecordObtain.preInfo = itemHolderInfo;
        infoRecordObtain.flags |= 4;
        if (TopBarView.DEBUG_LOG) {
            Log.d("TopBarView", N.f(topBarViewHolder, new StringBuilder("ViewInfoStore::addToPreLayout,")), new Object[0]);
        }
    }

    public void clear() {
        this.mLayoutHolderMap.clear();
        this.mOldChangedHolders.clear();
    }

    public TopBarView.TopBarViewHolder getFromOldChangeHolders(long j10) {
        return this.mOldChangedHolders.get(j10);
    }

    @Nullable
    public TopBarView.ItemAnimator.ItemHolderInfo popFromPostLayout(TopBarView.TopBarViewHolder topBarViewHolder) {
        return popFromLayoutStep(topBarViewHolder, 8);
    }

    @Nullable
    public TopBarView.ItemAnimator.ItemHolderInfo popFromPreLayout(TopBarView.TopBarViewHolder topBarViewHolder) {
        return popFromLayoutStep(topBarViewHolder, 4);
    }

    public void process(ProcessCallback processCallback) {
        Log.d("TopBarView", "dispatchLayoutStep3::ViewInfoStore::process", new Object[0]);
        for (int size = this.mLayoutHolderMap.size() - 1; size >= 0; size--) {
            TopBarView.TopBarViewHolder topBarViewHolderKeyAt = this.mLayoutHolderMap.keyAt(size);
            InfoRecord infoRecordRemoveAt = this.mLayoutHolderMap.removeAt(size);
            int i10 = infoRecordRemoveAt.flags;
            if ((i10 & 12) == 12) {
                Log.d("TopBarView_moved_item", N.f(topBarViewHolderKeyAt, new StringBuilder("ViewInfoStore:process:FLAG_PRE_AND_POST,")), new Object[0]);
                processCallback.processPersistent(topBarViewHolderKeyAt, infoRecordRemoveAt.preInfo, infoRecordRemoveAt.postInfo);
            } else if ((i10 & 4) != 0) {
                Log.d("TopBarView_removed_item", N.f(topBarViewHolderKeyAt, new StringBuilder("ViewInfoStore:process:FLAG_PRE,")), new Object[0]);
                processCallback.processDisappeared(topBarViewHolderKeyAt, infoRecordRemoveAt.preInfo, null);
            } else if ((i10 & 8) != 0) {
                Log.d("TopBarView", N.f(topBarViewHolderKeyAt, new StringBuilder("TopBarView_inserted_item::ViewInfoStore::process::FLAG_POST: holder=")), new Object[0]);
                processCallback.processAppeared(topBarViewHolderKeyAt, infoRecordRemoveAt.preInfo, infoRecordRemoveAt.postInfo);
            }
            InfoRecord.recycle(infoRecordRemoveAt);
        }
    }

    public void removeViewHolder(TopBarView.TopBarViewHolder topBarViewHolder) {
        int size = this.mOldChangedHolders.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (topBarViewHolder == this.mOldChangedHolders.valueAt(size)) {
                this.mOldChangedHolders.removeAt(size);
                break;
            }
            size--;
        }
        InfoRecord infoRecordRemove = this.mLayoutHolderMap.remove(topBarViewHolder);
        if (infoRecordRemove != null) {
            InfoRecord.recycle(infoRecordRemove);
        }
    }
}
