package miuix.animation.utils;

import android.os.SystemClock;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class VelocityMonitor {
    private static final long MAX_DELTA = 100;
    private static final int MAX_RECORD_COUNT = 10;
    private static final long MIN_DELTA = 30;
    private static final long TIME_THRESHOLD = 50;
    private float[] mVelocity;
    private Long mMinDeltaTime = Long.valueOf(MIN_DELTA);
    private Long mMaxDeltaTime = Long.valueOf(MAX_DELTA);
    private MoveRecord[] mHistory = new MoveRecord[10];
    private int mWriteIndex = 0;
    private int mReadIndex = 0;
    private int mSize = 0;

    public static class MoveRecord {
        long timeStamp;
        double[] values;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private MoveRecord() {
        }
    }

    private void addAndUpdate(MoveRecord moveRecord) {
        MoveRecord[] moveRecordArr = this.mHistory;
        int i10 = this.mWriteIndex;
        moveRecordArr[i10] = moveRecord;
        int i11 = (i10 + 1) % 10;
        this.mWriteIndex = i11;
        int i12 = this.mSize;
        if (i12 < 10) {
            this.mSize = i12 + 1;
        } else {
            this.mReadIndex = i11;
        }
        updateVelocity();
    }

    private float calVelocity(int i10, MoveRecord moveRecord, MoveRecord moveRecord2) {
        float velocity;
        double d = moveRecord.values[i10];
        long j10 = moveRecord.timeStamp;
        double velocity2 = getVelocity(d, moveRecord2.values[i10], j10 - moveRecord2.timeStamp);
        int i11 = (this.mWriteIndex + 8) % 10;
        while (true) {
            if (i11 == this.mReadIndex) {
                velocity = Float.MAX_VALUE;
                break;
            }
            MoveRecord moveRecord3 = this.mHistory[i11];
            long j11 = j10 - moveRecord3.timeStamp;
            if (j11 <= this.mMinDeltaTime.longValue() || j11 >= this.mMaxDeltaTime.longValue()) {
                i11 = (i11 + 9) % 10;
            } else {
                velocity = getVelocity(d, moveRecord3.values[i10], j11);
                double d10 = velocity;
                if (velocity2 * d10 > 0.0d) {
                    velocity = (float) (velocity > 0.0f ? Math.max(velocity2, d10) : Math.min(velocity2, d10));
                }
            }
        }
        if (velocity == Float.MAX_VALUE && i11 != this.mReadIndex) {
            int i12 = (this.mWriteIndex + 8) % 10;
            long j12 = j10 - this.mHistory[i12].timeStamp;
            if (j12 > this.mMinDeltaTime.longValue() && j12 < this.mMaxDeltaTime.longValue()) {
                velocity = getVelocity(d, this.mHistory[i12].values[i10], j12);
            }
        }
        if (velocity == Float.MAX_VALUE) {
            return 0.0f;
        }
        return velocity;
    }

    private void clearVelocity() {
        float[] fArr = this.mVelocity;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
        }
    }

    private MoveRecord getMoveRecord() {
        MoveRecord moveRecord = new MoveRecord();
        moveRecord.timeStamp = SystemClock.uptimeMillis();
        return moveRecord;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private float getVelocity(double d, double d10, long j10) {
        return (float) (j10 == 0 ? 0.0d : (d - d10) / ((double) (j10 / 1000.0f)));
    }

    private void updateVelocity() {
        if (this.mSize < 2) {
            clearVelocity();
            return;
        }
        MoveRecord[] moveRecordArr = this.mHistory;
        int i10 = this.mWriteIndex;
        MoveRecord moveRecord = moveRecordArr[(i10 + 9) % 10];
        MoveRecord moveRecord2 = moveRecordArr[(i10 + 8) % 10];
        float[] fArr = this.mVelocity;
        if (fArr == null || fArr.length < moveRecord.values.length) {
            this.mVelocity = new float[moveRecord.values.length];
        }
        for (int i11 = 0; i11 < moveRecord.values.length; i11++) {
            this.mVelocity[i11] = calVelocity(i11, moveRecord, moveRecord2);
        }
    }

    public void clear() {
        this.mWriteIndex = 0;
        this.mReadIndex = 0;
        this.mSize = 0;
        this.mHistory = new MoveRecord[10];
        clearVelocity();
    }

    public void setMaxFeedbackTime(long j10) {
        this.mMaxDeltaTime = Long.valueOf(j10);
    }

    public void setMinFeedbackTime(long j10) {
        this.mMinDeltaTime = Long.valueOf(j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void update(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        MoveRecord moveRecord = getMoveRecord();
        moveRecord.values = new double[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            moveRecord.values[i10] = fArr[i10];
        }
        addAndUpdate(moveRecord);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public float getVelocity(int i10) {
        float[] fArr;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.mSize == 0 || Math.abs(jUptimeMillis - this.mHistory[(this.mWriteIndex + 9) % 10].timeStamp) > TIME_THRESHOLD || (fArr = this.mVelocity) == null || fArr.length <= i10) {
            return 0.0f;
        }
        return fArr[i10];
    }

    public void update(double... dArr) {
        if (dArr == null || dArr.length == 0) {
            return;
        }
        MoveRecord moveRecord = getMoveRecord();
        moveRecord.values = dArr;
        addAndUpdate(moveRecord);
    }
}
