package miuix.animation.internal;

import A.N;
import miuix.animation.utils.ObjectPool;

/* JADX INFO: loaded from: classes6.dex */
class AnimStats implements ObjectPool.IPoolObject {
    public int animCount;
    public int cancelCount;
    public int endCount;
    public int failCount;
    public int focusCount;
    public int focusEndCount;
    public int prepareCount;
    public int startedCount;
    public int updateCount;

    public static void add(AnimStats animStats, AnimStats animStats2) {
        animStats.animCount += animStats2.animCount;
        animStats.prepareCount += animStats2.prepareCount;
        animStats.startedCount += animStats2.startedCount;
        animStats.failCount += animStats2.failCount;
        animStats.updateCount += animStats2.updateCount;
        animStats.cancelCount += animStats2.cancelCount;
        animStats.endCount += animStats2.endCount;
        animStats.focusCount += animStats2.focusCount;
        animStats.focusEndCount += animStats2.focusEndCount;
    }

    @Override // miuix.animation.utils.ObjectPool.IPoolObject
    public void clear() {
        this.animCount = 0;
        this.prepareCount = 0;
        this.startedCount = 0;
        this.failCount = 0;
        this.updateCount = 0;
        this.cancelCount = 0;
        this.endCount = 0;
        this.focusCount = 0;
        this.focusEndCount = 0;
    }

    public boolean isNeedSetup() {
        return this.animCount > 0 && !isStarted();
    }

    public boolean isRunning() {
        if (!isStarted()) {
            return false;
        }
        int i10 = this.focusCount;
        return (i10 <= 0 || i10 != this.focusEndCount) && (this.cancelCount + this.endCount) + this.failCount < this.animCount;
    }

    public boolean isStarted() {
        return this.startedCount > 0;
    }

    public void prepareOnFrameStart() {
        this.updateCount = 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AnimStats{total=");
        sb2.append(this.animCount);
        sb2.append(", p=");
        sb2.append(this.prepareCount);
        sb2.append(", s=");
        sb2.append(this.startedCount);
        sb2.append(", f=");
        sb2.append(this.failCount);
        sb2.append(", u=");
        sb2.append(this.updateCount);
        sb2.append(", c=");
        sb2.append(this.cancelCount);
        sb2.append(", e=");
        sb2.append(this.endCount);
        sb2.append(", fc=");
        sb2.append(this.focusCount);
        sb2.append(", fe=");
        return N.h(sb2, this.focusEndCount, '}');
    }
}
