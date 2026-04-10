package com.xiaomi.milab.videosdk.utils;

import A.Q;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.util.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.gson.Gson;
import com.xiaomi.milab.videosdk.XmsAnimProperties;
import com.xiaomi.milab.videosdk.utils.TextAnim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DrawText {
    private float centerPointX;
    private float centerPointY;
    private double fps;
    private int mHeight;
    private ArrayList<TextAnim.Anim> mTextAnimList;
    private int mWidth;
    private float textWidth;
    private Map<TextAnim.Anim, Paint> mPaintMap = new HashMap();
    private Map<TextAnim.Anim, XmsAnimProperties> mAnimPropertiesMap = new HashMap();
    private HashMap<TextAnim.Anim, Bitmap> mBitmapMap = new HashMap<>();
    private HashMap<TextAnim.Anim, Path> mPathMap = new HashMap<>();
    private Map<TextAnim.Anim, Matrix> mMatrixMap = new HashMap();
    private Map<TextAnim.Cue, XmsAnimProperties> mCuePropertiesMap = new HashMap();
    private Map<TextAnim.Cue, CueDiffInfo> cueDiffInfoMap = new HashMap();

    /* JADX INFO: renamed from: com.xiaomi.milab.videosdk.utils.DrawText$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type;

        static {
            int[] iArr = new int[TextAnim.Type.values().length];
            $SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type = iArr;
            try {
                iArr[TextAnim.Type.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.CUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.LINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.PNG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public DrawText(String str, double d) {
        this.fps = d;
        TextAnim textAnim = (TextAnim) new Gson().fromJson(str, TextAnim.class);
        this.mTextAnimList = textAnim.animList;
        this.mWidth = textAnim.width;
        this.mHeight = textAnim.height;
        initPaint();
        initPoint();
        initAnim(d);
    }

    private TextAnim.Cue getCueByPts(List<TextAnim.Cue> list, long j10) {
        for (TextAnim.Cue cue : list) {
            if (cue.start <= j10 && cue.end > j10) {
                return cue;
            }
        }
        return null;
    }

    private CueDiffInfo getCueDiffInfo(TextAnim.Cue cue, TextAnim.Cue cue2, TextPaint textPaint) {
        if (this.cueDiffInfoMap.containsKey(cue)) {
            return this.cueDiffInfoMap.get(cue);
        }
        CueDiffInfo cueDiffInfo = new CueDiffInfo(cue.text, cue2.text, textPaint);
        this.cueDiffInfoMap.put(cue, cueDiffInfo);
        return cueDiffInfo;
    }

    private TextAnim.Cue getOldCue(List<TextAnim.Cue> list, TextAnim.Cue cue) {
        long j10 = cue.index - 1;
        if (j10 < 0) {
            return null;
        }
        for (TextAnim.Cue cue2 : list) {
            if (cue2.index == j10) {
                return cue2;
            }
        }
        return null;
    }

    private long getPts(long j10) {
        return (long) ((j10 * 1000.0d) / this.fps);
    }

    private void initAnim(double d) {
        for (TextAnim.Anim anim : this.mTextAnimList) {
            XmsAnimProperties xmsAnimProperties = new XmsAnimProperties(d);
            xmsAnimProperties.setString("transX", anim.transX);
            xmsAnimProperties.setString("transY", anim.transY);
            xmsAnimProperties.setString("scale", anim.scale);
            xmsAnimProperties.setString("alpha", anim.alpha);
            xmsAnimProperties.setString("rotate", anim.rotate);
            if (anim.type == TextAnim.Type.CUE.getValue()) {
                List<TextAnim.Cue> list = anim.cues;
                if (list != null && list.size() > 0) {
                    for (TextAnim.Cue cue : list) {
                        XmsAnimProperties xmsAnimProperties2 = new XmsAnimProperties(d);
                        String str = cue.evaporate;
                        if (!StringUtils.isEmpty(str)) {
                            xmsAnimProperties2.setString("evaporate", str);
                        }
                        this.mCuePropertiesMap.put(cue, xmsAnimProperties2);
                    }
                }
            } else {
                String str2 = anim.evaporate;
                if (!StringUtils.isEmpty(str2)) {
                    xmsAnimProperties.setString("evaporate", str2);
                }
            }
            this.mAnimPropertiesMap.put(anim, xmsAnimProperties);
        }
    }

    private void initPaint() {
        for (TextAnim.Anim anim : this.mTextAnimList) {
            switch (AnonymousClass1.$SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.valueOf(anim.type).ordinal()]) {
                case 1:
                case 2:
                    TextPaint textPaint = new TextPaint();
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setAntiAlias(true);
                    textPaint.setFilterBitmap(true);
                    textPaint.setLetterSpacing(anim.letterSpacing);
                    String str = anim.color;
                    if (str != null) {
                        textPaint.setColor(Color.parseColor(str));
                    }
                    textPaint.setTextSize(anim.textSize);
                    textPaint.setUnderlineText(anim.underline);
                    textPaint.setFakeBoldText(anim.bold);
                    textPaint.setStrikeThruText(anim.thrutext);
                    textPaint.setTextSkewX(0.0f);
                    this.mPaintMap.put(anim, textPaint);
                    break;
                case 3:
                    Paint paint = new Paint();
                    paint.setStyle(Paint.Style.FILL);
                    paint.setAntiAlias(true);
                    paint.setFilterBitmap(true);
                    String str2 = anim.color;
                    if (str2 != null) {
                        paint.setColor(Color.parseColor(str2));
                    }
                    paint.setTextSize(anim.textSize);
                    paint.setStrokeWidth(anim.textSize);
                    paint.setUnderlineText(anim.underline);
                    paint.setFakeBoldText(anim.bold);
                    paint.setStrikeThruText(anim.thrutext);
                    paint.setTextSkewX(0.0f);
                    this.mPaintMap.put(anim, paint);
                    break;
                case 4:
                    TextPaint textPaint2 = new TextPaint();
                    textPaint2.setStyle(Paint.Style.FILL);
                    textPaint2.setAntiAlias(true);
                    textPaint2.setFilterBitmap(true);
                    String str3 = anim.color;
                    if (str3 != null) {
                        textPaint2.setColor(Color.parseColor(str3));
                    }
                    textPaint2.setTextSize(anim.textSize);
                    textPaint2.setUnderlineText(anim.underline);
                    textPaint2.setFakeBoldText(anim.bold);
                    textPaint2.setStrikeThruText(anim.thrutext);
                    textPaint2.setTextSkewX(0.0f);
                    this.mPaintMap.put(anim, textPaint2);
                    break;
                case 5:
                case 6:
                    Paint paint2 = new Paint();
                    paint2.setAntiAlias(true);
                    paint2.setFilterBitmap(true);
                    this.mPaintMap.put(anim, paint2);
                    break;
            }
        }
    }

    private void initPoint() {
        this.centerPointX = this.mWidth / 2.0f;
        this.centerPointY = this.mHeight / 2.0f;
        for (TextAnim.Anim anim : this.mTextAnimList) {
            Matrix matrix = new Matrix();
            matrix.reset();
            this.mPaintMap.get(anim).setAlpha(0);
            this.mMatrixMap.put(anim, matrix);
            int i10 = AnonymousClass1.$SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.valueOf(anim.type).ordinal()];
            if (i10 == 4) {
                Path path = new Path();
                path.reset();
                path.moveTo(anim.pathList.get(0).x + anim.posX + this.centerPointX, anim.pathList.get(0).y + anim.posY + this.centerPointY);
                for (int i11 = 0; i11 < anim.pathList.size(); i11++) {
                    path.lineTo(anim.pathList.get(i11).x + anim.posX + this.centerPointX, anim.pathList.get(i11).y + anim.posY + this.centerPointY);
                }
                path.close();
                this.mPathMap.put(anim, path);
            } else if (i10 == 5) {
                this.mBitmapMap.put(anim, Bitmaps.getBitmapFromFile(anim.text));
            }
        }
    }

    public void recycleBitmap(Bitmap bitmap) {
        bitmap.recycle();
    }

    public void release() {
        Iterator<XmsAnimProperties> it = this.mAnimPropertiesMap.values().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.mAnimPropertiesMap.clear();
        this.mTextAnimList.clear();
        this.mPaintMap.clear();
        this.mBitmapMap.clear();
        this.mMatrixMap.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x01b9 A[PHI: r19 r20
      0x01b9: PHI (r19v2 android.graphics.Bitmap) = (r19v1 android.graphics.Bitmap), (r19v3 android.graphics.Bitmap) binds: [B:30:0x01b7, B:55:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r20v2 long) = (r20v1 long), (r20v3 long) binds: [B:30:0x01b7, B:55:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap renderFrame(int i10, long j10) {
        Bitmap bitmap;
        long j11;
        Canvas canvas;
        String str;
        Bitmap bitmapTextSubtitleAsBitmap;
        List<TextAnim.Cue> list;
        long j12 = j10;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.mWidth, this.mHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        canvas2.drawARGB(0, 0, 0, 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<TextAnim.Anim> it = this.mTextAnimList.iterator();
        while (it.hasNext()) {
            TextAnim.Anim next = it.next();
            XmsAnimProperties xmsAnimProperties = this.mAnimPropertiesMap.get(next);
            int i11 = (int) j12;
            int iAnimGetInt = xmsAnimProperties.AnimGetInt("alpha", i10, i11);
            if (iAnimGetInt > 255) {
                iAnimGetInt = 255;
            }
            int i12 = AnonymousClass1.$SwitchMap$com$xiaomi$milab$videosdk$utils$TextAnim$Type[TextAnim.Type.valueOf(next.type).ordinal()];
            Iterator<TextAnim.Anim> it2 = it;
            if (i12 == 1) {
                bitmap = bitmapCreateBitmap;
                j11 = jCurrentTimeMillis;
                if (StringUtils.isEmpty(next.text)) {
                    canvas = canvas2;
                }
                j12 = j10;
                canvas2 = canvas;
                it = it2;
                bitmapCreateBitmap = bitmap;
                jCurrentTimeMillis = j11;
            } else if (i12 != 2) {
                bitmap = bitmapCreateBitmap;
                if (i12 != 3) {
                    if (i12 == 4) {
                        Paint paint = this.mPaintMap.get(next);
                        paint.reset();
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setAntiAlias(true);
                        String str2 = next.color;
                        if (str2 != null) {
                            paint.setColor(Color.parseColor(str2));
                        }
                        paint.setStrokeWidth(next.textSize);
                        paint.setAlpha(iAnimGetInt);
                        paint.setStrikeThruText(next.thrutext);
                        paint.setTextSkewX(0.0f);
                        canvas2.drawPath(this.mPathMap.get(next), paint);
                    } else if (i12 == 5) {
                        Paint paint2 = this.mPaintMap.get(next);
                        float width = this.mBitmapMap.get(next).getWidth();
                        float height = this.mBitmapMap.get(next).getHeight();
                        float f10 = this.centerPointX - (width / 2.0f);
                        float f11 = this.centerPointY - (height / 2.0f);
                        paint2.setAlpha(iAnimGetInt);
                        this.mMatrixMap.get(next).reset();
                        this.mMatrixMap.get(next).postTranslate(next.posX + f10, next.posY + f11);
                        this.mMatrixMap.get(next).postScale(Float.parseFloat(next.scale), Float.parseFloat(next.scale), next.posX + f10, next.posY + f11);
                        this.mMatrixMap.get(next).postRotate(Float.parseFloat(next.rotate), next.posX + f10, next.posY + f11);
                        canvas2.drawBitmap(this.mBitmapMap.get(next), this.mMatrixMap.get(next), paint2);
                    }
                    canvas = canvas2;
                    j11 = jCurrentTimeMillis;
                } else {
                    Paint paint3 = this.mPaintMap.get(next);
                    paint3.reset();
                    paint3.setStyle(Paint.Style.FILL);
                    paint3.setAntiAlias(true);
                    String str3 = next.color;
                    if (str3 != null) {
                        paint3.setColor(Color.parseColor(str3));
                    }
                    paint3.setTextSize(next.textSize);
                    paint3.setStrokeWidth(next.textSize);
                    paint3.setUnderlineText(next.underline);
                    paint3.setFakeBoldText(next.bold);
                    paint3.setAlpha(iAnimGetInt);
                    paint3.setStrikeThruText(next.thrutext);
                    paint3.setTextSkewX(0.0f);
                    float f12 = next.posX;
                    float f13 = this.centerPointX;
                    float f14 = f12 + f13;
                    j11 = jCurrentTimeMillis;
                    float f15 = next.posY + this.centerPointY;
                    float fAnimGetDouble = ((float) xmsAnimProperties.AnimGetDouble("transX", i10, i11)) + f12 + f13;
                    float fAnimGetDouble2 = next.posY + this.centerPointY + ((float) xmsAnimProperties.AnimGetDouble("transY", i10, i11));
                    canvas = canvas2;
                    canvas.drawLine(f14, f15, fAnimGetDouble, fAnimGetDouble2, paint3);
                }
                j12 = j10;
                canvas2 = canvas;
                it = it2;
                bitmapCreateBitmap = bitmap;
                jCurrentTimeMillis = j11;
            } else {
                bitmap = bitmapCreateBitmap;
                j11 = jCurrentTimeMillis;
            }
            TextPaint textPaint = (TextPaint) this.mPaintMap.get(next);
            textPaint.setAlpha(iAnimGetInt);
            textPaint.setTextSize((float) (xmsAnimProperties.AnimGetDouble("scale", i10, i11) * ((double) next.textSize)));
            this.textWidth = textPaint.measureText(next.text) + 1.0f;
            if (next.type == TextAnim.Type.TEXT.getValue()) {
                bitmapTextSubtitleAsBitmap = !StringUtils.isEmpty(next.evaporate) ? Bitmaps.textEvaporateAsBitmap(next.text, textPaint, this.textWidth, (float) xmsAnimProperties.AnimGetDouble("evaporate", i10, i11), next.isChangeSize) : Bitmaps.textAsBitmap(next.text, textPaint, this.textWidth);
                str = "transX";
            } else {
                if (next.type != TextAnim.Type.CUE.getValue() || (list = next.cues) == null || list.size() <= 0) {
                    str = "transX";
                } else {
                    str = "transX";
                    TextAnim.Cue cueByPts = getCueByPts(list, getPts(i10));
                    if (cueByPts != null) {
                        this.textWidth = textPaint.measureText(cueByPts.text);
                        XmsAnimProperties xmsAnimProperties2 = this.mCuePropertiesMap.get(cueByPts);
                        TextAnim.Cue oldCue = getOldCue(list, cueByPts);
                        CueDiffInfo cueDiffInfo = oldCue != null ? getCueDiffInfo(cueByPts, oldCue, textPaint) : null;
                        if (xmsAnimProperties2 != null) {
                            bitmapTextSubtitleAsBitmap = Bitmaps.textSubtitleAsBitmap(cueByPts.text, textPaint, this.textWidth, (float) xmsAnimProperties2.AnimGetDouble("evaporate", i10, i11), cueByPts.isChangeSize, cueDiffInfo);
                        }
                    }
                    j12 = j10;
                    canvas2 = canvas;
                    it = it2;
                    bitmapCreateBitmap = bitmap;
                    jCurrentTimeMillis = j11;
                }
                bitmapTextSubtitleAsBitmap = null;
            }
            if (bitmapTextSubtitleAsBitmap != null) {
                this.mBitmapMap.put(next, bitmapTextSubtitleAsBitmap);
                float width2 = bitmapTextSubtitleAsBitmap.getWidth();
                float height2 = bitmapTextSubtitleAsBitmap.getHeight();
                float f16 = width2 / 2.0f;
                float f17 = this.centerPointX - f16;
                float f18 = height2 / 2.0f;
                float f19 = this.centerPointY - f18;
                this.mMatrixMap.get(next).reset();
                Log.i("tranX", "tranX1:" + xmsAnimProperties.AnimGetDouble(str, i10, i11) + "position" + i10 + SessionDescription.ATTR_LENGTH + j12);
                this.mMatrixMap.get(next).postTranslate(next.posX + f17 + ((float) xmsAnimProperties.AnimGetDouble(str, i10, i11)), next.posY + f19 + ((float) xmsAnimProperties.AnimGetDouble("transY", i10, i11)));
                this.mMatrixMap.get(next).postRotate((float) xmsAnimProperties.AnimGetDouble("rotate", i10, i11), (float) (xmsAnimProperties.AnimGetDouble(str, i10, i11) + ((double) (next.posX + f17 + f16))), (float) (xmsAnimProperties.AnimGetDouble("transY", i10, i11) + ((double) (next.posY + f19 + f18))));
                Bitmap bitmap2 = this.mBitmapMap.get(next);
                Matrix matrix = this.mMatrixMap.get(next);
                Paint paint4 = this.mPaintMap.get(next);
                canvas = canvas2;
                canvas.drawBitmap(bitmap2, matrix, paint4);
            }
            j12 = j10;
            canvas2 = canvas;
            it = it2;
            bitmapCreateBitmap = bitmap;
            jCurrentTimeMillis = j11;
        }
        Bitmap bitmap3 = bitmapCreateBitmap;
        Log.d("foxy", Q.d(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("duration:")));
        return bitmap3;
    }
}
