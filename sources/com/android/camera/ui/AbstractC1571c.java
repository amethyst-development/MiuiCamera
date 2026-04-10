package com.android.camera.ui;

import A.C0542c0;
import A.C0624s3;
import A3.C0714o0;
import A3.J0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/* JADX INFO: renamed from: com.android.camera.ui.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1571c extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16833a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f16834c;
    public e d;
    public String e;

    /* JADX INFO: renamed from: com.android.camera.ui.c$a */
    public static abstract class a implements J {
        public static final int DEFALT = 0;
        public static final int FUZZY = 3;
        public static final int NONE = -1;
        public static final int SAMPLE = 2;
        public static final int VIRTUAL = 1;
        protected Context mContext;
        protected float mCurrentLineHalfHeight;
        protected float mCurrentLineIllegalHalfHeight;
        protected float mCurrentLineSelectHalfHeight;
        protected String mDefaultValue;
        protected int mDegree;
        private float mIllegalLineHalfHeight;
        protected Paint mIllegalLinePaint;
        protected boolean mIsLocaleChinese;
        protected boolean mIsRSL;
        protected b mLineColor;
        protected int mLineColorIllegal;
        protected int mLineColorNormal;
        protected int mLineColorSelect;
        protected int mLineColorStop;
        protected float mLineHalfHeight;
        protected float mLineIllegalMovingHalfHeight;
        protected float mLineMovingHalfHeight;
        protected float mLineSelectHalfHeight;
        protected float mLineSelectMovingHalfHeight;
        protected float mLineSelectWidth;
        protected float mLineStopHalfHeight;
        protected float mLineStopPointWidth;
        protected float mLineTextGap;
        protected float mLineTextWordGap;
        protected float mLineWidth;
        protected boolean mNeedFuzzy;
        protected boolean mNeedIllegalLine;
        protected boolean mNeedSample;
        protected boolean mNeedVirtual;
        protected Paint mNormalPaint;
        protected float mPointLineGap;
        protected Paint mPointPaint;
        protected float mPointRadius;
        protected float mSelectLineTextGap;
        protected Paint mSelectPaint;
        protected Paint mSelectStrokeTextPaint;
        protected int mSelectTextColor;
        protected Paint mSelectTextPaint;
        protected float mSelectTextSize;
        protected String mSelectTip;
        protected int mSlideForm;
        protected String mSlideType;
        protected Paint mStopPointPaint;
        protected Paint mStrokePaint;
        protected Paint mStrokeTextPaint;
        protected float mStrokeWidth;
        protected int mTextColor;
        protected Paint mTextPaint;
        protected float mTextSize;
        protected float mTextWordsSize;
        protected int mTipStringId;
        protected float mTotalWidth;
        protected b mLayoutType = b.f16843a;
        protected int mViewLastState = 0;
        protected int mViewCurrentState = 0;
        protected String mCurrentValue = "NONE";
        protected int mRealInterval = 4;
        protected int mSampleInterval = 2;
        protected int mShadowColor = 1023410176;

        /* JADX INFO: renamed from: com.android.camera.ui.c$a$a, reason: collision with other inner class name */
        public static class C0217a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public float f16835a;
            public float b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public float f16836c;
            public boolean d;
            public ArrayList<ZoomViewMM.c> e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f16837f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f16838g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public float f16839h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public float f16840i;
        }

        /* JADX INFO: renamed from: com.android.camera.ui.c$a$b */
        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f16841a;
            public final int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f16842c;
            public final int d;
            public final int e;

            public b(int i10, int i11, int i12, int i13, int i14) {
                this.f16841a = i10;
                this.b = i11;
                this.f16842c = i12;
                this.d = i13;
                this.e = i14;
            }
        }

        private void initStyleDefault(Context context) {
            Resources resources = context.getResources();
            this.mLineSelectMovingHalfHeight = resources.getDimension(R.dimen.bdc) / 2.0f;
            this.mLineSelectHalfHeight = resources.getDimension(R.dimen.bda) / 2.0f;
            this.mLineMovingHalfHeight = resources.getDimension(R.dimen.bd_) / 2.0f;
            this.mLineHalfHeight = resources.getDimension(R.dimen.bd7) / 2.0f;
            this.mLineStopHalfHeight = resources.getDimension(R.dimen.bd7) / 2.0f;
            this.mLineWidth = resources.getDimension(R.dimen.bdi);
            this.mLineStopPointWidth = resources.getDimension(R.dimen.bd6);
            this.mLineSelectWidth = resources.getDimension(R.dimen.bdd);
            this.mSelectTextSize = resources.getDimension(R.dimen.e22);
            this.mTextSize = resources.getDimension(R.dimen.e1c);
            this.mTextWordsSize = resources.getDimension(R.dimen.dig);
            this.mLineTextGap = resources.getDimension(R.dimen.e1_);
            this.mLineTextWordGap = resources.getDimension(R.dimen.e1a);
            this.mSelectLineTextGap = resources.getDimension(R.dimen.e1b);
            this.mPointRadius = resources.getDimension(R.dimen.di6);
            this.mPointLineGap = resources.getDimension(R.dimen.dia);
            this.mStrokeWidth = resources.getDimension(R.dimen.dif);
            this.mLineColorSelect = com.android.camera.data.data.o.x();
            this.mLineColorIllegal = 1560281087;
            this.mLineColorNormal = Y.d.f10231c.a(R.color.zoom_slider_normal_color, true);
            this.mLineColorStop = Y.d.f10231c.a(R.color.zoom_slider_stop_color, true);
            this.mTextColor = resources.getColor(R.color.zoom_popup_normal_color_new_default);
            this.mSelectTextColor = resources.getColor(R.color.zoom_slide_tip_text_color);
            Paint paint = new Paint(1);
            this.mStrokePaint = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.mStrokePaint.setColor(resources.getColor(R.color.alpha24_black));
            this.mStrokePaint.setStrokeWidth(this.mStrokeWidth);
            Paint paint2 = new Paint(1);
            this.mPointPaint = paint2;
            Paint.Style style2 = Paint.Style.FILL;
            paint2.setStyle(style2);
            this.mPointPaint.setColor(this.mLineColorNormal);
            Paint paint3 = new Paint(1);
            this.mNormalPaint = paint3;
            paint3.setStyle(style2);
            Paint paint4 = new Paint(1);
            this.mStopPointPaint = paint4;
            paint4.setStyle(style2);
            this.mNormalPaint.setColor(this.mLineColorNormal);
            this.mStopPointPaint.setColor(this.mLineColorStop);
            Paint paint5 = new Paint(1);
            this.mSelectPaint = paint5;
            paint5.setStyle(style2);
            this.mSelectPaint.setColor(this.mLineColorSelect);
            Paint paint6 = new Paint(this.mNormalPaint);
            this.mIllegalLinePaint = paint6;
            paint6.setColor(this.mLineColorIllegal);
            TextPaint textPaint = new TextPaint(1);
            this.mTextPaint = textPaint;
            textPaint.setTextSize(this.mTextSize);
            this.mTextPaint.setColor(this.mTextColor);
            C2634a.e(this.mTextPaint, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), 1);
            TextPaint textPaint2 = new TextPaint(1);
            this.mSelectTextPaint = textPaint2;
            textPaint2.setAntiAlias(true);
            this.mSelectTextPaint.setTextSize(this.mSelectTextSize);
            this.mSelectTextPaint.setColor(this.mSelectTextColor);
            C2634a.e(this.mSelectTextPaint, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), LongExposureModule.NEXT_UPDATE_DELAY);
            Paint paint7 = this.mTextPaint;
            Paint.Align align = Paint.Align.CENTER;
            paint7.setTextAlign(align);
            this.mSelectTextPaint.setTextAlign(align);
            TextPaint textPaint3 = new TextPaint(this.mTextPaint);
            this.mStrokeTextPaint = textPaint3;
            textPaint3.setAntiAlias(true);
            this.mStrokeTextPaint.setStyle(style);
            this.mStrokeTextPaint.setColor(resources.getColor(R.color.alpha24_black));
            this.mStrokeTextPaint.setStrokeWidth(this.mStrokeWidth);
            TextPaint textPaint4 = new TextPaint(this.mSelectTextPaint);
            this.mSelectStrokeTextPaint = textPaint4;
            textPaint4.setAntiAlias(true);
            this.mSelectStrokeTextPaint.setStyle(style);
            this.mSelectStrokeTextPaint.setColor(resources.getColor(R.color.alpha24_black));
            this.mSelectStrokeTextPaint.setStrokeWidth(this.mStrokeWidth);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean lambda$drawLineLite$0(C0217a c0217a, C0217a c0217a2) {
            ArrayList<ZoomViewMM.c> arrayList = c0217a.e;
            return (arrayList == null || arrayList.isEmpty()) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean lambda$drawLineLite$1(int i10, ZoomViewMM.c cVar) {
            float f10 = cVar.f16829a;
            return f10 % 1.0f == 0.0f && ((int) f10) == i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Optional lambda$drawLineLite$2(int i10, ArrayList arrayList) {
            return arrayList.stream().filter(new J0(i10, 1)).findFirst();
        }

        private void updateConfig(s5.d dVar) {
            String str = dVar.f28268c;
            if (str != null) {
                this.mCurrentValue = str;
            }
            int i10 = dVar.b;
            if (i10 != 0) {
                this.mTipStringId = i10;
            }
            int i11 = dVar.d;
            if (i11 != -1) {
                this.mNeedFuzzy = false;
                this.mNeedSample = false;
                this.mNeedVirtual = false;
                this.mRealInterval = 0;
                this.mSampleInterval = 0;
                int i12 = dVar.e;
                if (i11 == 1) {
                    this.mNeedVirtual = true;
                    this.mRealInterval = i12;
                } else if (i11 == 2) {
                    this.mNeedSample = true;
                    this.mSampleInterval = i12;
                } else if (i11 == 3) {
                    this.mNeedFuzzy = true;
                }
            }
            this.mLineColor = dVar.f28269f;
            String str2 = dVar.f28267a;
            if (str2 != null) {
                this.mSlideType = str2;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void draw(int i10, Canvas canvas, boolean z4, int i11, float f10) {
            draw(null, i10, canvas, z4, i11, f10, -1);
        }

        public void drawBefore(C0217a c0217a, Canvas canvas) {
        }

        public void drawEdge(C0217a c0217a, Canvas canvas) {
        }

        @JacocoForceIgnore
        public void drawImage(Drawable drawable, Canvas canvas, boolean z4) {
            if (drawable == null) {
                return;
            }
            drawable.setColorFilter(null);
            canvas.save();
            drawable.setColorFilter(new PorterDuffColorFilter(z4 ? com.android.camera.data.data.o.x() : this.mLineColorNormal, PorterDuff.Mode.MULTIPLY));
            drawable.setBounds((-drawable.getIntrinsicWidth()) / 2, Math.round((-drawable.getIntrinsicHeight()) / 2), Math.round(drawable.getIntrinsicWidth() / 2), Math.round(drawable.getIntrinsicHeight() / 2));
            if (this.mLayoutType != b.f16843a) {
                canvas.rotate(90.0f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
            } else if (this.mDegree == 180) {
                canvas.rotate(180.0f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
            }
            drawable.draw(canvas);
            canvas.restore();
        }

        public void drawLine(int i10, Canvas canvas, boolean z4, float f10) {
            if (z4) {
                b bVar = this.mLayoutType;
                if (bVar == b.f16844c) {
                    canvas.save();
                    float f11 = this.mCurrentLineSelectHalfHeight;
                    float f12 = this.mStrokeWidth;
                    float f13 = (-f10) / 2.0f;
                    float f14 = f10 / 2.0f;
                    canvas.drawRect((((-f11) * 2.0f) * 0.65f) - (f12 / 2.0f), f13 - (f12 / 2.0f), (f12 / 2.0f) + (f11 * 2.0f * 0.35f), (f12 / 2.0f) + f14, this.mStrokePaint);
                    float f15 = this.mCurrentLineSelectHalfHeight;
                    canvas.drawRect((-f15) * 2.0f * 0.65f, f13, f15 * 2.0f * 0.35f, f14, this.mSelectPaint);
                    canvas.restore();
                    return;
                }
                if (bVar == b.b) {
                    canvas.save();
                    float f16 = this.mCurrentLineSelectHalfHeight;
                    float f17 = this.mStrokeWidth;
                    float f18 = (-f10) / 2.0f;
                    float f19 = f10 / 2.0f;
                    canvas.drawRect((((-f16) * 2.0f) * 0.35f) - (f17 / 2.0f), f18 - (f17 / 2.0f), (f17 / 2.0f) + (f16 * 2.0f * 0.65f), (f17 / 2.0f) + f19, this.mStrokePaint);
                    float f20 = this.mCurrentLineSelectHalfHeight;
                    canvas.drawRect((-f20) * 2.0f * 0.35f, f18, f20 * 2.0f * 0.65f, f19, this.mSelectPaint);
                    canvas.restore();
                    return;
                }
                canvas.save();
                float f21 = (-f10) / 2.0f;
                float f22 = this.mStrokeWidth;
                float f23 = this.mCurrentLineSelectHalfHeight;
                float f24 = f10 / 2.0f;
                canvas.drawRect(f21 - (f22 / 2.0f), (((-f23) * 2.0f) * 0.65f) - (f22 / 2.0f), (f22 / 2.0f) + f24, (f22 / 2.0f) + (f23 * 2.0f * 0.35f), this.mStrokePaint);
                float f25 = this.mCurrentLineSelectHalfHeight;
                canvas.drawRect(f21, (-f25) * 2.0f * 0.65f, f24, f25 * 2.0f * 0.35f, this.mSelectPaint);
                canvas.restore();
                return;
            }
            boolean zIsStopPoint = isStopPoint(i10);
            b bVar2 = b.f16843a;
            if (zIsStopPoint) {
                if (this.mLayoutType != bVar2) {
                    float f26 = this.mCurrentLineHalfHeight;
                    float f27 = this.mStrokeWidth;
                    float f28 = (-f10) / 2.0f;
                    float f29 = f10 / 2.0f;
                    canvas.drawRect((-f26) - (f27 / 2.0f), f28 - (f27 / 2.0f), (f27 / 2.0f) + f26, (f27 / 2.0f) + f29, this.mStrokePaint);
                    float f30 = this.mCurrentLineHalfHeight;
                    canvas.drawRect(-f30, f28, f30, f29, this.mStopPointPaint);
                    return;
                }
                float f31 = (-f10) / 2.0f;
                float f32 = this.mStrokeWidth;
                float f33 = this.mCurrentLineHalfHeight;
                float f34 = f10 / 2.0f;
                canvas.drawRect(f31 - (f32 / 2.0f), (-f33) - (f32 / 2.0f), (f32 / 2.0f) + f34, (f32 / 2.0f) + f33, this.mStrokePaint);
                float f35 = this.mCurrentLineHalfHeight;
                canvas.drawRect(f31, -f35, f34, f35, this.mStopPointPaint);
                return;
            }
            if (needVirtual()) {
                if (this.mLayoutType != bVar2) {
                    float f36 = this.mCurrentLineHalfHeight;
                    float f37 = this.mStrokeWidth;
                    float f38 = (-f10) / 2.0f;
                    float f39 = f10 / 2.0f;
                    canvas.drawRect((-f36) - (f37 / 2.0f), f38 - (f37 / 2.0f), (f37 / 2.0f) + f36, (f37 / 2.0f) + f39, this.mStrokePaint);
                    float f40 = this.mCurrentLineHalfHeight;
                    canvas.drawRect(-f40, f38, f40, f39, this.mIllegalLinePaint);
                    return;
                }
                float f41 = (-f10) / 2.0f;
                float f42 = this.mStrokeWidth;
                float f43 = this.mCurrentLineHalfHeight;
                float f44 = f10 / 2.0f;
                canvas.drawRect(f41 - (f42 / 2.0f), (-f43) - (f42 / 2.0f), (f42 / 2.0f) + f44, (f42 / 2.0f) + f43, this.mStrokePaint);
                float f45 = this.mCurrentLineHalfHeight;
                canvas.drawRect(f41, -f45, f44, f45, this.mIllegalLinePaint);
                return;
            }
            if (this.mLayoutType != bVar2) {
                float f46 = this.mCurrentLineHalfHeight;
                float f47 = this.mStrokeWidth;
                float f48 = (-f10) / 2.0f;
                float f49 = f10 / 2.0f;
                canvas.drawRect((-f46) - (f47 / 2.0f), f48 - (f47 / 2.0f), (f47 / 2.0f) + f46, (f47 / 2.0f) + f49, this.mStrokePaint);
                float f50 = this.mCurrentLineHalfHeight;
                canvas.drawRect(-f50, f48, f50, f49, this.mNormalPaint);
                return;
            }
            float f51 = (-f10) / 2.0f;
            float f52 = this.mStrokeWidth;
            float f53 = this.mCurrentLineHalfHeight;
            float f54 = f10 / 2.0f;
            canvas.drawRect(f51 - (f52 / 2.0f), (-f53) - (f52 / 2.0f), (f52 / 2.0f) + f54, (f52 / 2.0f) + f53, this.mStrokePaint);
            float f55 = this.mCurrentLineHalfHeight;
            canvas.drawRect(f51, -f55, f54, f55, this.mNormalPaint);
        }

        @JacocoForceIgnore
        public void drawLineLite(C0217a c0217a, int i10, Canvas canvas, boolean z4, float f10) {
            Optional optionalFlatMap = Optional.ofNullable(c0217a).filter(new O1.e(c0217a, 1)).map(new C0714o0(19)).flatMap(new Za.a(i10, 2));
            float fMin = Math.min(optionalFlatMap.isPresent() ? ((ZoomViewMM.c) optionalFlatMap.get()).b : 1.0f, 1.0f);
            b bVar = b.f16843a;
            if (z4) {
                if (this.mLayoutType != bVar) {
                    canvas.save();
                    float f11 = this.mLineSelectHalfHeight;
                    canvas.drawRect(-f11, (-f10) / 2.0f, f11, f10 / 2.0f, this.mSelectPaint);
                    canvas.restore();
                    return;
                }
                canvas.save();
                float f12 = this.mLineSelectHalfHeight;
                canvas.drawRect((-f10) / 2.0f, -f12, f10 / 2.0f, f12, this.mSelectPaint);
                canvas.restore();
                return;
            }
            if (isStopPoint(i10)) {
                if (this.mLayoutType != bVar) {
                    float f13 = this.mLineSelectHalfHeight;
                    float f14 = f13 - ((f13 - this.mLineStopHalfHeight) * fMin);
                    canvas.drawRect(-f14, (-f10) / 2.0f, f14, f10 / 2.0f, this.mStopPointPaint);
                    return;
                } else {
                    float f15 = this.mLineSelectHalfHeight;
                    float f16 = f15 - ((f15 - this.mLineStopHalfHeight) * fMin);
                    canvas.drawRect((-f10) / 2.0f, -f16, f10 / 2.0f, f16, this.mStopPointPaint);
                    return;
                }
            }
            if (this.mLayoutType != bVar) {
                float f17 = this.mLineSelectHalfHeight;
                float f18 = f17 - ((f17 - this.mLineHalfHeight) * fMin);
                canvas.drawRect(-f18, (-f10) / 2.0f, f18, f10 / 2.0f, this.mNormalPaint);
            } else {
                float f19 = this.mLineSelectHalfHeight;
                float f20 = f19 - ((f19 - this.mLineHalfHeight) * fMin);
                canvas.drawRect((-f10) / 2.0f, -f20, f10 / 2.0f, f20, this.mNormalPaint);
            }
        }

        public void drawText(Canvas canvas, boolean z4, String str) {
            String tip = setTip(z4, str);
            Rect rect = new Rect();
            canvas.save();
            b bVar = b.b;
            b bVar2 = b.f16844c;
            if (z4) {
                this.mSelectTextPaint.getTextBounds(tip, 0, tip.length(), rect);
                b bVar3 = this.mLayoutType;
                if (bVar3 == bVar2) {
                    if (tip.matches(".*\\d.*") || !this.mIsLocaleChinese) {
                        canvas.rotate(-90.0f, ((-this.mSelectLineTextGap) - ((this.mLineSelectHalfHeight * 2.0f) * 0.65f)) - (rect.height() / 2.0f), 0.0f);
                    }
                    canvas.drawText(tip, ((-this.mSelectLineTextGap) - ((this.mLineSelectHalfHeight * 2.0f) * 0.65f)) - (rect.height() / 2.0f), rect.height() / 2.0f, this.mSelectStrokeTextPaint);
                    canvas.drawText(tip, ((-this.mSelectLineTextGap) - ((this.mLineSelectHalfHeight * 2.0f) * 0.65f)) - (rect.height() / 2.0f), rect.height() / 2.0f, this.mSelectTextPaint);
                } else if (bVar3 == bVar) {
                    if (tip.matches(".*\\d.*") || !this.mIsLocaleChinese) {
                        canvas.rotate(90.0f, (rect.height() / 2.0f) + (this.mLineSelectHalfHeight * 2.0f * 0.65f) + this.mSelectLineTextGap, 0.0f);
                    }
                    canvas.drawText(tip, (rect.height() / 2.0f) + (this.mLineSelectHalfHeight * 2.0f * 0.65f) + this.mSelectLineTextGap, rect.height() / 2.0f, this.mSelectStrokeTextPaint);
                    canvas.drawText(tip, (rect.height() / 2.0f) + (this.mLineSelectHalfHeight * 2.0f * 0.65f) + this.mSelectLineTextGap, rect.height() / 2.0f, this.mSelectTextPaint);
                } else if (this.mDegree == 180) {
                    canvas.rotate(180.0f);
                    canvas.drawText(tip, 0.0f, -((((-this.mSelectLineTextGap) - ((this.mLineSelectHalfHeight * 2.0f) * 0.65f)) - rect.bottom) - rect.height()), this.mSelectStrokeTextPaint);
                    canvas.drawText(tip, 0.0f, -((((-this.mSelectLineTextGap) - ((this.mLineSelectHalfHeight * 2.0f) * 0.65f)) - rect.bottom) - rect.height()), this.mSelectTextPaint);
                } else {
                    canvas.drawText(tip, 0.0f, ((-this.mSelectLineTextGap) - ((this.mLineSelectHalfHeight * 2.0f) * 0.65f)) - rect.bottom, this.mSelectStrokeTextPaint);
                    canvas.drawText(tip, 0.0f, ((-this.mSelectLineTextGap) - ((this.mLineSelectHalfHeight * 2.0f) * 0.65f)) - rect.bottom, this.mSelectTextPaint);
                }
            } else {
                this.mTextPaint.getTextBounds(tip, 0, tip.length(), rect);
                b bVar4 = this.mLayoutType;
                if (bVar4 == bVar2) {
                    canvas.rotate(-90.0f, ((-this.mLineTextGap) - this.mLineHalfHeight) - (rect.height() / 2.0f), 0.0f);
                    canvas.drawText(tip, ((-this.mLineTextGap) - this.mLineHalfHeight) - (rect.height() / 2.0f), rect.height() / 2.0f, this.mStrokeTextPaint);
                    canvas.drawText(tip, ((-this.mLineTextGap) - this.mLineHalfHeight) - (rect.height() / 2.0f), rect.height() / 2.0f, this.mTextPaint);
                } else if (bVar4 == bVar) {
                    canvas.rotate(90.0f, (rect.height() / 2.0f) + this.mLineTextGap + this.mLineHalfHeight, 0.0f);
                    canvas.drawText(tip, (rect.height() / 2.0f) + this.mLineTextGap + this.mLineHalfHeight, rect.height() / 2.0f, this.mStrokeTextPaint);
                    canvas.drawText(tip, (rect.height() / 2.0f) + this.mLineTextGap + this.mLineHalfHeight, rect.height() / 2.0f, this.mTextPaint);
                } else if (this.mDegree == 180) {
                    canvas.rotate(180.0f);
                    canvas.drawText(tip, 0.0f, -((((-this.mLineTextGap) - this.mLineHalfHeight) - rect.bottom) - rect.height()), this.mStrokeTextPaint);
                    canvas.drawText(tip, 0.0f, -((((-this.mLineTextGap) - this.mLineHalfHeight) - rect.bottom) - rect.height()), this.mTextPaint);
                } else {
                    canvas.drawText(tip, 0.0f, ((-this.mLineTextGap) - this.mLineHalfHeight) - rect.bottom, this.mStrokeTextPaint);
                    canvas.drawText(tip, 0.0f, ((-this.mLineTextGap) - this.mLineHalfHeight) - rect.bottom, this.mTextPaint);
                }
            }
            canvas.restore();
        }

        public abstract int getCount();

        @Override // com.android.camera.ui.J
        @NonNull
        public String getCurrentValue() {
            return "";
        }

        public Range<Integer> getDefaultPositionRange() {
            return null;
        }

        public float getIndicatorHeight(float f10) {
            b bVar = this.mLayoutType;
            if (bVar != b.f16844c && bVar == b.b) {
                return (this.mLineSelectHalfHeight * 2.0f * 0.65f) + f10 + this.mSelectLineTextGap;
            }
            float f11 = f10 - this.mSelectLineTextGap;
            float f12 = this.mLineSelectHalfHeight;
            return f11 - ((f12 * 2.0f) * 0.65f);
        }

        @Override // com.android.camera.ui.J
        public int getRealCount() {
            return getCount();
        }

        @Override // com.android.camera.ui.J
        public int getRotate() {
            return this.mDegree;
        }

        public String getSelectTip() {
            return TextUtils.isEmpty(this.mSelectTip) ? this.mCurrentValue : this.mSelectTip;
        }

        @Override // com.android.camera.ui.J
        public void initDataList(@NonNull s5.d dVar, @NonNull List<String> list, @NonNull String str) {
            if (dVar != null) {
                updateConfig(dVar);
            }
        }

        public void initStyle(Context context) {
            this.mIsLocaleChinese = C2797b.b();
            boolean z4 = false;
            boolean z7 = this.mSlideForm != 0;
            if (!z7 && Xb.I.b(context) && this.mLayoutType != b.f16843a) {
                z4 = true;
            }
            this.mIsRSL = z4;
            this.mContext = context;
            if (z7) {
                initStyleLite(context);
            } else {
                initStyleDefault(context);
            }
        }

        public void initStyleLite(Context context) {
            Resources resources = context.getResources();
            boolean zIsSupportNewSlideLite = MiThemeCompat.getImpl().getOperationZoom().isSupportNewSlideLite();
            this.mLineSelectHalfHeight = resources.getDimension(R.dimen.bdb) / 2.0f;
            this.mLineHalfHeight = resources.getDimension(zIsSupportNewSlideLite ? R.dimen.bd9 : R.dimen.bd8) / 2.0f;
            this.mLineStopHalfHeight = resources.getDimension(zIsSupportNewSlideLite ? R.dimen.bdh : R.dimen.bdg) / 2.0f;
            int i10 = R.dimen.bdj;
            this.mLineWidth = resources.getDimension(zIsSupportNewSlideLite ? R.dimen.bdk : R.dimen.bdj);
            if (zIsSupportNewSlideLite) {
                i10 = R.dimen.bdk;
            }
            this.mLineStopPointWidth = resources.getDimension(i10);
            this.mLineSelectWidth = resources.getDimension(zIsSupportNewSlideLite ? R.dimen.bdf : R.dimen.bde);
            this.mPointRadius = resources.getDimension(R.dimen.di7);
            this.mPointLineGap = resources.getDimension(R.dimen.dib);
            this.mLineColorSelect = com.android.camera.data.data.o.x();
            this.mLineColorNormal = Y.d.f10231c.a(R.color.zoom_slider_normal_color, true);
            this.mLineColorStop = Y.d.f10231c.a(R.color.zoom_slider_stop_color, true);
            Paint paint = new Paint(1);
            this.mPointPaint = paint;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            this.mPointPaint.setColor(this.mLineColorNormal);
            Paint paint2 = new Paint(1);
            this.mNormalPaint = paint2;
            paint2.setStyle(style);
            Paint paint3 = new Paint(1);
            this.mStopPointPaint = paint3;
            paint3.setStyle(style);
            this.mNormalPaint.setColor(this.mLineColorNormal);
            this.mStopPointPaint.setColor(this.mLineColorStop);
            Paint paint4 = new Paint(1);
            this.mSelectPaint = paint4;
            paint4.setStyle(style);
            this.mSelectPaint.setColor(this.mLineColorSelect);
        }

        public boolean isFlagPosition(int i10) {
            return false;
        }

        public boolean isIndexSample(float f10) {
            return true;
        }

        public boolean isIndexVirtual(int i10) {
            return false;
        }

        public boolean isSingleValueLine(int i10) {
            return true;
        }

        public boolean isStopPoint(int i10) {
            return false;
        }

        public float mapRealToLineIndex(float f10) {
            return f10;
        }

        public String mapShowTextByValue(String str, boolean z4) {
            return str;
        }

        public float measureGap(int i10) {
            boolean z4 = this.mIsRSL;
            if (!z4 && i10 == 0) {
                return 0.0f;
            }
            if (z4 && i10 == getCount() - 1) {
                return 0.0f;
            }
            return ((this.mTotalWidth - (measureWidth(0) / 2.0f)) - (measureWidth(getCount() - 1) / 2.0f)) / (getCount() - 1);
        }

        public float measureGapMm(int i10) {
            if (i10 == 0) {
                return 0.0f;
            }
            int count = getCount();
            Context context = this.mContext;
            kotlin.jvm.internal.l.f(context, "context");
            return context.getResources().getDimensionPixelSize(count < 20 ? R.dimen.dic : count < 40 ? R.dimen.did : R.dimen.die);
        }

        public float measureWidth(int i10) {
            return this.mLineWidth;
        }

        @Override // com.android.camera.ui.J
        public boolean needFuzzy() {
            return this.mNeedFuzzy;
        }

        public boolean needSample() {
            return this.mNeedSample;
        }

        public boolean needVirtual() {
            return this.mNeedVirtual;
        }

        public void performValueChangedVibrator(int i10, int i11) {
            if (i10 == i11 || Z3.a.h()) {
                return;
            }
            C0624s3.a().j(8);
            if (isStopPoint(i11)) {
                C1439d.f().w();
            } else {
                C1439d.f().h();
            }
        }

        public void setAvailableWidth(float f10) {
            this.mTotalWidth = f10;
        }

        public void setCurrentValue(String str) {
            this.mCurrentValue = str;
        }

        public void setLayoutType(b bVar) {
            this.mLayoutType = bVar;
            this.mIsRSL = bVar != b.f16843a && this.mSlideForm == 0;
        }

        public void setOnTouchUpStateListener(e eVar) {
        }

        public void setRotate(int i10) {
            this.mDegree = i10;
        }

        public void setSlideForm(int i10) {
            if (this.mSlideForm != i10) {
                this.mSlideForm = i10;
                initStyle(this.mContext);
            }
        }

        public String setTip(boolean z4, String str) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            int i10 = this.mTipStringId;
            if (i10 != 0 && z4) {
                str = String.format(this.mContext.getString(i10), str);
            }
            String strMapShowTextByValue = mapShowTextByValue(str, z4);
            if (z4) {
                this.mSelectTip = strMapShowTextByValue;
            }
            return strMapShowTextByValue;
        }

        @Override // com.android.camera.ui.J
        public void updateColor(boolean z4) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void draw(@Nullable C0217a c0217a, int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
            draw(i10, canvas, z4, i11, f10, i12);
        }

        public void draw(int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
            this.mViewCurrentState = i11;
            if (i11 == 0) {
                this.mCurrentLineSelectHalfHeight = this.mLineSelectHalfHeight;
                this.mCurrentLineHalfHeight = this.mLineHalfHeight;
                this.mCurrentLineIllegalHalfHeight = this.mIllegalLineHalfHeight;
                return;
            }
            if (i11 == 1) {
                float f11 = this.mLineSelectHalfHeight;
                this.mCurrentLineSelectHalfHeight = C0542c0.d(this.mLineSelectMovingHalfHeight, f11, f10, f11);
                this.mCurrentLineHalfHeight = this.mLineHalfHeight;
                this.mCurrentLineIllegalHalfHeight = this.mIllegalLineHalfHeight;
                return;
            }
            if (i11 != 2) {
                return;
            }
            float f12 = this.mLineSelectHalfHeight;
            this.mCurrentLineSelectHalfHeight = C0542c0.d(this.mLineSelectMovingHalfHeight, f12, f10, f12);
            float f13 = this.mLineHalfHeight;
            this.mCurrentLineHalfHeight = C0542c0.d(this.mLineMovingHalfHeight, f13, f10, f13);
            if (this.mNeedIllegalLine) {
                float f14 = this.mIllegalLineHalfHeight;
                this.mCurrentLineIllegalHalfHeight = C0542c0.d(this.mLineIllegalMovingHalfHeight, f14, f10, f14);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.android.camera.ui.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16843a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f16844c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("LAYOUT_H", 0);
            f16843a = bVar;
            b bVar2 = new b("LAYOUT_V_LEFT", 1);
            b = bVar2;
            b bVar3 = new b("LAYOUT_V_RIGHT", 2);
            f16844c = bVar3;
            d = new b[]{bVar, bVar2, bVar3};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.camera.ui.c$c, reason: collision with other inner class name */
    public interface InterfaceC0218c {
        void onChangeValue(String str, int i10);

        void onPositionSelect(View view, float f10, int i10, int i11);

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        default void onPositionSelect(View view, float f10, int i10, int i11, int i12) {
            onPositionSelect(view, f10, 3, i11);
        }
    }

    /* JADX INFO: renamed from: com.android.camera.ui.c$d */
    public interface d {
    }

    /* JADX INFO: renamed from: com.android.camera.ui.c$e */
    public interface e {
        default void onClickViewScaleValue(float f10, int i10) {
        }

        default boolean onInterceptOtherAction() {
            return false;
        }

        default void onTouchDownState(int i10) {
        }

        void onTouchUpState(int i10);
    }

    public AbstractC1571c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() != 0 && motionEvent.getAction() != 2) || !Z3.a.b()) {
            return true;
        }
        Log.d("BaseHorizontalZoomView", "cannot scroll to apply zoom value, do not process the down event.", new Object[0]);
        return false;
    }

    public void setEvent(MotionEvent motionEvent) {
        onTouchEvent(motionEvent);
    }

    public void setLayoutType(b bVar) {
        this.f16834c = bVar;
        a aVar = this.b;
        if (aVar != null) {
            aVar.setLayoutType(bVar);
        }
        requestLayout();
    }

    public void setListener(e eVar) {
        this.d = eVar;
    }

    public void setRotate(int i10) {
    }

    public void setSelectOffset(float f10) {
    }

    public void setSelection(float f10) {
    }

    public abstract void setTipsStatesChangesListener(d dVar);
}
