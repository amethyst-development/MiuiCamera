package com.android.camera.panorama;

import Ag.a;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewGroup;
import com.android.camera.log.Log;
import com.android.camera.panorama.MorphoPanoramaGP3;

/* JADX INFO: loaded from: classes2.dex */
public class PositionDetector {
    public static final int COMPLETED = 1;
    public static final int OK = 0;
    private static final int SPEED_CHECK_CONTINUOUSLY_TIMES = 5;
    private static final int SPEED_CHECK_IGNORE_TIMES = 15;
    private static final int SPEED_CHECK_MODE = 1;
    private static final int SPEED_CHECK_MODE_AVERAGE = 1;
    private static final String TAG = "PositionDetector";
    private static final double TOO_FAST_THRES_RATIO = 0.8d;
    private static final double TOO_SLOW_THRES_RATIO = 0.05d;
    public static final int WARNING_TOO_FAST = 2;
    public static final int WARNING_TOO_SLOW = 3;
    private long count;
    private volatile double cur_x;
    private volatile double cur_y;
    private final int direction;
    private final RectF frame_rect = new RectF();
    private final DiffManager mDiffManager = new DiffManager();
    private final MorphoPanoramaGP3.InitParam mInitParam;
    private final Rect mPreviewFrameRect;
    private final int mPreviewViewHeight;
    private final int mPreviewViewWidth;
    private final int mPreviewWidth;
    private final int output_height;
    private final int output_width;
    private double prev_x;
    private double prev_y;
    private int too_fast_count;
    private double too_fast_thres;
    private int too_slow_count;
    private double too_slow_thres;

    public static class DiffManager {
        private static final int NUM = 5;
        private int add_num;
        private double ave;
        private int index;
        private final double[] pos = new double[5];

        public DiffManager() {
            clear();
        }

        private void calc() {
            double d = 0.0d;
            int i10 = 0;
            while (true) {
                int i11 = this.add_num;
                if (i10 >= i11) {
                    this.ave = d / ((double) i11);
                    return;
                } else {
                    d += this.pos[i10];
                    i10++;
                }
            }
        }

        public void add(double d) {
            double[] dArr = this.pos;
            int i10 = this.index;
            dArr[i10] = d;
            int i11 = i10 + 1;
            this.index = i11;
            if (i11 >= 5) {
                this.index = 0;
            }
            int i12 = this.add_num;
            if (i12 < 5) {
                this.add_num = i12 + 1;
            }
            calc();
        }

        public void clear() {
            for (int i10 = 0; i10 < 5; i10++) {
                this.pos[i10] = 0.0d;
            }
            this.index = 0;
            this.add_num = 0;
        }

        public double getDiff() {
            return this.ave;
        }
    }

    public PositionDetector(MorphoPanoramaGP3.InitParam initParam, ViewGroup viewGroup, int i10, int i11, int i12, int i13) {
        Rect rect = new Rect();
        this.mPreviewFrameRect = rect;
        this.mInitParam = initParam;
        viewGroup.getGlobalVisibleRect(rect);
        this.mPreviewViewWidth = viewGroup.getWidth();
        this.mPreviewViewHeight = viewGroup.getHeight();
        this.mPreviewWidth = i10;
        this.count = 0L;
        this.direction = i11;
        this.output_width = i12;
        this.output_height = i13;
        this.too_fast_count = 0;
        this.too_slow_count = 0;
        this.prev_y = 0.0d;
        this.prev_x = 0.0d;
        this.cur_y = 0.0d;
        this.cur_x = 0.0d;
        if (i11 == 0 || i11 == 1) {
            double d = i12;
            this.too_slow_thres = 5.0E-4d * d;
            this.too_fast_thres = d * 0.008d;
        } else if (i11 == 2 || i11 == 3) {
            double d10 = i13;
            this.too_slow_thres = 5.0E-4d * d10;
            this.too_fast_thres = d10 * 0.008d;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int checkSpeed() {
        double d;
        double d10;
        int i10 = this.direction;
        int i11 = 3;
        if (i10 == 2 || i10 == 3) {
            d = this.cur_y;
            d10 = this.prev_y;
        } else {
            d = this.cur_x;
            d10 = this.prev_x;
        }
        this.mDiffManager.add(Math.abs(d - d10));
        if (15 >= this.count) {
            i11 = 0;
        } else if (this.mDiffManager.getDiff() >= this.too_slow_thres) {
            if (this.mDiffManager.getDiff() > this.too_fast_thres) {
                i11 = 2;
            }
        }
        if (this.too_slow_count > 0) {
            this.too_slow_count = 0;
        }
        if (this.too_fast_count > 0) {
            this.too_fast_count = 0;
        }
        return i11;
    }

    private boolean isComplete() {
        double d;
        int i10;
        int i11 = this.direction;
        if (i11 == 2 || i11 == 3) {
            d = this.cur_y;
            i10 = this.output_height;
        } else {
            d = this.cur_x;
            i10 = this.output_width;
        }
        int i12 = this.mInitParam.output_rotation;
        int i13 = this.direction;
        if ((i13 == 0 && i12 == 270) || ((i13 == 2 && i12 == 180) || ((i13 == 1 && i12 == 90) || (i13 == 3 && i12 == 0)))) {
            return d > ((double) (((float) i10) - (((float) this.mPreviewWidth) / 4.0f)));
        }
        if ((i13 == 0 && i12 == 90) || ((i13 == 2 && i12 == 0) || ((i13 == 1 && i12 == 270) || (i13 == 3 && i12 == 180)))) {
            return d < ((double) (((float) this.mPreviewWidth) / 4.0f));
        }
        if ((i13 == 0 && i12 == 180) || ((i13 == 2 && i12 == 270) || ((i13 == 1 && i12 == 0) || (i13 == 3 && i12 == 90)))) {
            return d > ((double) (((float) i10) - (((float) this.mPreviewWidth) / 2.0f)));
        }
        if ((i13 == 0 && i12 == 0) || ((i13 == 2 && i12 == 90) || ((i13 == 1 && i12 == 180) || (i13 == 3 && i12 == 270)))) {
            return d < ((double) (((float) this.mPreviewWidth) / 2.0f));
        }
        Log.w(TAG, "isComplete: no match case", new Object[0]);
        return true;
    }

    private void updateFrame() {
        float f10;
        float f11;
        int i10;
        float f12;
        int i11;
        float f13;
        float f14;
        int i12;
        float f15;
        if (this.mPreviewFrameRect.width() <= 0) {
            return;
        }
        MorphoPanoramaGP3.InitParam initParam = this.mInitParam;
        int i13 = initParam.output_rotation;
        if (i13 == 90) {
            int i14 = initParam.direction;
            if (i14 == 3 || i14 == 4 || i14 == 1) {
                f10 = this.mPreviewViewWidth / this.output_width;
                f11 = (float) (this.cur_x * ((double) f10));
                double d = this.cur_y / ((double) this.output_height);
                i10 = this.mPreviewViewHeight;
                f12 = (float) (d * ((double) i10));
                i11 = this.mInitParam.input_height;
                f14 = (i11 / 2.0f) * f10;
                f15 = i10 / 2.0f;
            } else {
                f13 = this.mPreviewViewHeight / this.output_height;
                f11 = (float) ((this.cur_x / ((double) this.output_width)) * ((double) this.mPreviewViewWidth));
                f12 = (float) (this.cur_y * ((double) f13));
                f14 = this.mPreviewViewWidth / 2.0f;
                i12 = this.mInitParam.input_width;
                f15 = (i12 / 2.0f) * f13;
            }
        } else if (i13 == 180) {
            int i15 = initParam.direction;
            if (i15 == 3 || i15 == 4 || i15 == 1) {
                f10 = this.mPreviewViewWidth / this.output_height;
                f11 = (float) (this.cur_y * ((double) f10));
                double d10 = this.cur_x / ((double) this.output_width);
                i10 = this.mPreviewViewHeight;
                f12 = (float) (d10 * ((double) i10));
                i11 = this.mInitParam.input_height;
                f14 = (i11 / 2.0f) * f10;
                f15 = i10 / 2.0f;
            } else {
                f13 = this.mPreviewViewHeight / this.output_width;
                f11 = (float) ((this.cur_y / ((double) this.output_height)) * ((double) this.mPreviewViewWidth));
                f12 = (float) ((((double) this.output_width) - this.cur_x) * ((double) f13));
                f14 = this.mPreviewViewWidth / 2.0f;
                i12 = this.mInitParam.input_width;
                f15 = (i12 / 2.0f) * f13;
            }
        } else if (i13 != 270) {
            int i16 = initParam.direction;
            if (i16 == 3 || i16 == 4 || i16 == 1) {
                float f16 = this.mPreviewViewWidth;
                int i17 = this.output_height;
                f10 = f16 / i17;
                f11 = ((float) (((double) i17) - this.cur_y)) * f10;
                double d11 = this.cur_x / ((double) this.output_width);
                i10 = this.mPreviewViewHeight;
                f12 = (float) (d11 * ((double) i10));
                i11 = this.mInitParam.input_height;
                f14 = (i11 / 2.0f) * f10;
                f15 = i10 / 2.0f;
            } else {
                f13 = this.mPreviewViewHeight / this.output_width;
                f11 = (float) ((this.cur_y / ((double) this.output_height)) * ((double) this.mPreviewViewWidth));
                f12 = (float) (this.cur_x * ((double) f13));
                f14 = this.mPreviewViewWidth / 2.0f;
                i12 = this.mInitParam.input_width;
                f15 = (i12 / 2.0f) * f13;
            }
        } else {
            int i18 = initParam.direction;
            if (i18 == 3 || i18 == 4 || i18 == 1) {
                float f17 = this.mPreviewViewWidth;
                int i19 = this.output_width;
                f10 = f17 / i19;
                f11 = ((float) (((double) i19) - this.cur_x)) * f10;
                double d12 = this.cur_y / ((double) this.output_height);
                i10 = this.mPreviewViewHeight;
                f12 = (float) (d12 * ((double) i10));
                i11 = this.mInitParam.input_height;
                f14 = (i11 / 2.0f) * f10;
                f15 = i10 / 2.0f;
            } else {
                f13 = this.mPreviewViewHeight / this.output_height;
                f11 = (float) ((this.cur_x / ((double) this.output_width)) * ((double) this.mPreviewViewWidth));
                f12 = (float) (((((double) this.output_height) - this.cur_y) / ((double) this.output_height)) * ((double) this.mPreviewViewHeight));
                f14 = this.mPreviewViewWidth / 2.0f;
                i12 = this.mInitParam.input_width;
                f15 = (i12 / 2.0f) * f13;
            }
        }
        this.frame_rect.set(f11 - f14, f12 - f15, f11 + f14, f12 + f15);
    }

    public int detect(double d, double d10) {
        this.count++;
        if (a.u(this.cur_x) && a.u(this.prev_x)) {
            this.prev_x = d;
            this.cur_x = d;
        } else {
            this.prev_x = this.cur_x;
            this.cur_x = d;
        }
        if (a.u(this.cur_y) && a.u(this.prev_y)) {
            this.prev_y = d10;
            this.cur_y = d10;
        } else {
            this.prev_y = this.cur_y;
            this.cur_y = d10;
        }
        if (isComplete()) {
            Log.d(TAG, "isComplete", new Object[0]);
            return 1;
        }
        int iCheckSpeed = checkSpeed();
        updateFrame();
        return iCheckSpeed;
    }

    public RectF getFrameRect() {
        return this.frame_rect;
    }
}
