package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import A.C0644w3;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.OpReorderer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AdapterHelper implements OpReorderer.Callback {
    private static final boolean DEBUG = false;
    private static final String TAG = "AdapterHelper";
    final Callback mCallback;
    final ArrayList<UpdateOp> mPendingUpdates = new ArrayList<>();

    public interface Callback {
        void markViewHoldersUpdated(int i10, int i11, Object obj);

        void offsetPositionsForAdd(int i10, int i11);

        void offsetPositionsForMove(int i10, int i11);

        void offsetPositionsForRemovingLaidOutOrNewView(int i10, int i11);
    }

    public static final class UpdateOp {
        static final int ADD = 1;
        static final int MOVE = 8;
        static final int REMOVE = 2;
        static final int UPDATE = 4;
        int cmd;
        int itemCount;
        Object payload;
        int positionStart;

        public UpdateOp(int i10, int i11, int i12, Object obj) {
            this.cmd = i10;
            this.positionStart = i11;
            this.itemCount = i12;
            this.payload = obj;
        }

        public String cmdToString() {
            int i10 = this.cmd;
            return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : com.xiaomi.onetrack.h.d.a.f20301j : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateOp)) {
                return false;
            }
            UpdateOp updateOp = (UpdateOp) obj;
            int i10 = this.cmd;
            if (i10 != updateOp.cmd) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.itemCount - this.positionStart) == 1 && this.itemCount == updateOp.positionStart && this.positionStart == updateOp.itemCount) {
                return true;
            }
            if (this.itemCount != updateOp.itemCount || this.positionStart != updateOp.positionStart) {
                return false;
            }
            Object obj2 = this.payload;
            if (obj2 != null) {
                if (!obj2.equals(updateOp.payload)) {
                    return false;
                }
            } else if (updateOp.payload != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.cmd * 31) + this.positionStart) * 31) + this.itemCount;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + cmdToString() + ",s:" + this.positionStart + "c:" + this.itemCount + ",p:" + this.payload + "]";
        }
    }

    public AdapterHelper(Callback callback) {
        this.mCallback = callback;
    }

    private void applyAdd(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyMove(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyRemove(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyUpdate(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void postponeAndUpdateViewHolders(UpdateOp updateOp) {
        int i10 = updateOp.cmd;
        if (i10 == 1) {
            this.mCallback.offsetPositionsForAdd(updateOp.positionStart, updateOp.itemCount);
            return;
        }
        if (i10 == 2) {
            this.mCallback.offsetPositionsForRemovingLaidOutOrNewView(updateOp.positionStart, updateOp.itemCount);
            return;
        }
        if (i10 == 4) {
            this.mCallback.markViewHoldersUpdated(updateOp.positionStart, updateOp.itemCount, updateOp.payload);
        } else if (i10 == 8) {
            this.mCallback.offsetPositionsForMove(updateOp.positionStart, updateOp.itemCount);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + updateOp);
        }
    }

    public boolean hasPendingUpdates() {
        return this.mPendingUpdates.size() > 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.OpReorderer.Callback
    public UpdateOp obtainUpdateOp(int i10, int i11, int i12, Object obj) {
        return new UpdateOp(i10, i11, i12, obj);
    }

    public boolean onItemRangeChanged(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.mPendingUpdates.add(obtainUpdateOp(4, i10, i11, obj));
        return this.mPendingUpdates.size() == 1;
    }

    public boolean onItemRangeInserted(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.mPendingUpdates.add(obtainUpdateOp(1, i10, i11, null));
        return this.mPendingUpdates.size() == 1;
    }

    public boolean onItemRangeMoved(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.mPendingUpdates.add(obtainUpdateOp(8, i10, i11, null));
        return this.mPendingUpdates.size() == 1;
    }

    public boolean onItemRangeRemoved(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.mPendingUpdates.add(obtainUpdateOp(2, i10, i11, null));
        return this.mPendingUpdates.size() == 1;
    }

    public void preProcess() {
        int size = this.mPendingUpdates.size();
        Log.d(TopBarView.TAG, C0644w3.i("dispatchLayoutStep1::AdapterHelper::preProcess: mPendingUpdates.size=", size), new Object[0]);
        for (int i10 = 0; i10 < size; i10++) {
            UpdateOp updateOp = this.mPendingUpdates.get(i10);
            int i11 = updateOp.cmd;
            if (i11 == 1) {
                Log.d(TopBarView.TAG, "TopBarView_inserted_item::AdapterHelper::preProcess::ADD", new Object[0]);
                applyAdd(updateOp);
            } else if (i11 == 2) {
                Log.d(TopBarView.TAG, "TopBarView_removed_item::AdapterHelper::preProcess::REMOVE", new Object[0]);
                applyRemove(updateOp);
            } else if (i11 == 4) {
                Log.d(TopBarView.TAG, "TopBarView_changed_item::AdapterHelper::preProcess::UPDATE", new Object[0]);
                applyUpdate(updateOp);
            } else if (i11 == 8) {
                Log.d(TopBarView.TAG, "TopBarView_moved_item::AdapterHelper::preProcess::MOVE", new Object[0]);
                applyMove(updateOp);
            }
        }
        this.mPendingUpdates.clear();
    }

    public void reset() {
        this.mPendingUpdates.clear();
    }
}
