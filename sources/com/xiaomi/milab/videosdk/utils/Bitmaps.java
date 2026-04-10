package com.xiaomi.milab.videosdk.utils;

import A3.H2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.StyleSpan;
import android.util.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class Bitmaps {
    private static final String TAG = "Graphics";

    public enum SampleArea {
        START,
        CENTER,
        END
    }

    private Bitmaps() {
    }

    public static Bitmap copyBitmap(Bitmap bitmap) {
        Bitmap bitmapCopy = null;
        try {
            if (bitmap == null) {
                return null;
            }
            try {
                bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            } catch (OutOfMemoryError e) {
                Log.e(TAG, "copyBitmap error:" + e.toString());
            }
            return bitmapCopy;
        } finally {
            bitmap.recycle();
        }
    }

    public static Bitmap copyBitmapInCaseOfRecycle(Bitmap bitmap) {
        try {
            return bitmap.copy(Bitmap.Config.ARGB_8888, true);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Bitmap createSample(Bitmap bitmap, int i10, int i11, SampleArea sampleArea) {
        if (bitmap == null) {
            throw new NullPointerException("source bitmap can't be null");
        }
        if (i10 * i11 == 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(i10 + "x" + i11 + " is not valid size of bitmap");
        }
        if (sampleArea == null) {
            sampleArea = SampleArea.START;
        }
        System.currentTimeMillis();
        Matrix matrix = new Matrix();
        float width = bitmap.getWidth() / i10;
        float height = bitmap.getHeight() / i11;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        if (Float.compare(width, height) >= 0) {
            width = height;
        }
        int iRound = Math.round(bitmap.getWidth() / width);
        int iRound2 = Math.round(bitmap.getHeight() / width);
        float f10 = 1.0f / width;
        matrix.postScale(f10, f10);
        if (sampleArea == SampleArea.CENTER) {
            matrix.postTranslate((i10 - iRound) / 2, (i11 - iRound2) / 2);
        } else if (sampleArea == SampleArea.END) {
            matrix.postTranslate(i10 - iRound, i11 - iRound2);
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, new Paint(3));
        return bitmapCreateBitmap;
    }

    public static Bitmap decodeStream(InputStream inputStream, BitmapFactory.Options options) {
        try {
            return BitmapFactory.decodeStream(inputStream, null, options);
        } finally {
            IOUtils.close(inputStream);
        }
    }

    public static Bitmap decodeUri(Context context, Uri uri, BitmapFactory.Options options) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        try {
            inputStreamOpenInputStream = IOUtils.openInputStream(context, uri);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            IOUtils.close(inputStreamOpenInputStream);
            return bitmapDecodeStream;
        } catch (Throwable th3) {
            th = th3;
            inputStream = inputStreamOpenInputStream;
            IOUtils.close(inputStream);
            throw th;
        }
    }

    public static Bitmap getBitmapFromFile(String str) {
        if (!H2.l(str)) {
            return null;
        }
        try {
            return BitmapFactory.decodeFile(str);
        } catch (Exception e) {
            Log.e(TAG, "getBitmapFromFile: ", e);
            return null;
        }
    }

    public static Bitmap joinExif(Bitmap bitmap, int i10, BitmapFactory.Options options) {
        Bitmap bitmapCreateBitmap;
        if (i10 == 0) {
            return bitmap;
        }
        if (bitmap != null) {
            Matrix matrix = new Matrix();
            matrix.preRotate(i10);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            bitmap.recycle();
        } else {
            bitmapCreateBitmap = null;
        }
        if (options != null && i10 % 180 != 0) {
            int i11 = options.outWidth;
            options.outWidth = options.outHeight;
            options.outHeight = i11;
        }
        return bitmapCreateBitmap;
    }

    public static void saveBitmap(String str, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (IOException e) {
            e.printStackTrace();
            fileOutputStream = null;
        }
        if (str.endsWith(FUMediaConstants.IMAGE_FORMAT_PNG)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 30, fileOutputStream);
        } else if (str.endsWith(FUMediaConstants.IMAGE_FORMAT_JPEG) || str.endsWith(FUMediaConstants.IMAGE_FORMAT_JPG)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 30, fileOutputStream);
        }
        try {
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static Bitmap setConfig(Bitmap bitmap) {
        if (bitmap == null || bitmap.getConfig() != null) {
            return bitmap;
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        bitmap.recycle();
        return bitmapCopy;
    }

    public static Bitmap textAsBitmap(String str, TextPaint textPaint, float f10) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(0), 0, str.length(), 33);
        StaticLayout staticLayout = new StaticLayout(spannableString, textPaint, (int) f10, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
        staticLayout.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static Bitmap textEvaporateAsBitmap(String str, TextPaint textPaint, float f10, float f11, boolean z4) {
        return textSubtitleAsBitmap(str, textPaint, f10, f11, z4, null);
    }

    public static Bitmap textSubtitleAsBitmap(String str, TextPaint textPaint, float f10, float f11, boolean z4, CueDiffInfo cueDiffInfo) {
        Bitmap bitmap;
        int i10;
        int i11;
        Canvas canvas;
        TextPaint textPaint2;
        List<Float> list;
        int i12;
        float f12;
        int i13;
        List<Float> list2;
        int i14;
        float f13;
        TextPaint textPaint3;
        float f14 = f11 > 1.0f ? 1.0f : f11;
        CueDiffInfo cueDiffInfo2 = cueDiffInfo == null ? new CueDiffInfo(str, "", textPaint) : cueDiffInfo;
        String str2 = cueDiffInfo2.oldText;
        List<CharacterDiffResult> list3 = cueDiffInfo2.differentList;
        int iMax = Math.max(str.length(), str2.length());
        float f15 = 4;
        float length = f15 / (str.length() + 3);
        List<Float> list4 = cueDiffInfo2.oldGapList;
        List<Float> list5 = cueDiffInfo2.gapList;
        TextPaint textPaint4 = new TextPaint();
        textPaint4.setStyle(textPaint.getStyle());
        textPaint4.setAntiAlias(textPaint.isAntiAlias());
        textPaint4.setFilterBitmap(textPaint.isFilterBitmap());
        textPaint4.setLetterSpacing(textPaint.getLetterSpacing());
        textPaint4.setColor(textPaint.getColor());
        textPaint4.setTextSize(textPaint.getTextSize());
        textPaint4.setUnderlineText(textPaint.isUnderlineText());
        textPaint4.setFakeBoldText(textPaint.isFakeBoldText());
        textPaint4.setStrikeThruText(textPaint.isStrikeThruText());
        textPaint4.setTextSkewX(0.0f);
        SpannableString spannableString = new SpannableString(str);
        List<Float> list6 = list4;
        spannableString.setSpan(new StyleSpan(0), 0, str.length(), 33);
        StaticLayout staticLayout = new StaticLayout(spannableString, textPaint4, (int) f10, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        float lineBaseline = staticLayout.getLineBaseline(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        int i15 = cueDiffInfo2.mTextHeight;
        int i16 = 0;
        int iFloatValue = 0;
        float fFloatValue = 0.0f;
        while (i16 < iMax) {
            List<Float> list7 = list5;
            if (i16 < str2.length()) {
                textPaint4.setTextSize(textPaint.getTextSize());
                float length2 = f14 / (((length / f15) * (str.length() - 1)) + length);
                int iNeedMove = CharacterUtils.needMove(i16, list3);
                i10 = iMax;
                if (iNeedMove != -1) {
                    textPaint4.setAlpha(255);
                    float f16 = length2 * 2.0f;
                    if (f16 > 1.0f) {
                        f16 = 1.0f;
                    }
                    int i17 = i16;
                    canvas = canvas2;
                    f12 = 0.0f;
                    bitmap = bitmapCreateBitmap;
                    i12 = 255;
                    list = list7;
                    textPaint3 = textPaint4;
                    i13 = 0;
                    float offset = CharacterUtils.getOffset(i16, iNeedMove, f16, 0.0f, 0.0f, list, list6);
                    StringBuilder sb2 = new StringBuilder();
                    i11 = i17;
                    sb2.append(str2.charAt(i11));
                    sb2.append("");
                    canvas.drawText(sb2.toString(), 0, 1, offset, lineBaseline, (Paint) textPaint3);
                } else {
                    bitmap = bitmapCreateBitmap;
                    i11 = i16;
                    canvas = canvas2;
                    textPaint3 = textPaint4;
                    list = list7;
                    i12 = 255;
                    f12 = 0.0f;
                    i13 = 0;
                    if (f14 < 1.0f) {
                        textPaint2 = textPaint3;
                        textPaint2.setAlpha((int) ((1.0f - length2) * 255.0f));
                        float fMeasureText = textPaint2.measureText(str2.charAt(i11) + "");
                        list2 = list6;
                        canvas.drawText(str2.charAt(i11) + "", 0, 1, ((list2.get(i11).floatValue() - fMeasureText) / 2.0f) + fFloatValue, lineBaseline - (length2 * i15), (Paint) textPaint2);
                    }
                    fFloatValue = list2.get(i11).floatValue() + fFloatValue;
                }
                list2 = list6;
                textPaint2 = textPaint3;
                fFloatValue = list2.get(i11).floatValue() + fFloatValue;
            } else {
                bitmap = bitmapCreateBitmap;
                i10 = iMax;
                i11 = i16;
                canvas = canvas2;
                textPaint2 = textPaint4;
                list = list7;
                i12 = 255;
                f12 = 0.0f;
                i13 = 0;
                list2 = list6;
            }
            if (i11 < str.length()) {
                if (CharacterUtils.stayHere(i11, list3)) {
                    i14 = iFloatValue;
                } else {
                    float f17 = f14 - ((i11 * length) / f15);
                    int i18 = (int) ((255.0f / length) * f17);
                    if (i18 > i12) {
                        i18 = i12;
                    }
                    if (i18 < 0) {
                        i18 = i13;
                    }
                    textPaint2.setAlpha(i18);
                    if (z4) {
                        float textSize = ((textPaint.getTextSize() * 1.0f) / length) * f17;
                        if (textSize > textPaint.getTextSize()) {
                            textSize = textPaint.getTextSize();
                        }
                        if (textSize < f12) {
                            textSize = f12;
                        }
                        textPaint2.setTextSize(textSize);
                    }
                    float length3 = f14 / (((length / f15) * (str.length() - 1)) + length);
                    if (StringUtils.isEmpty(str2)) {
                        f13 = lineBaseline;
                    } else {
                        float f18 = i15;
                        f13 = (f18 + lineBaseline) - (length3 * f18);
                    }
                    float fMeasureText2 = textPaint2.measureText(str.charAt(i11) + "");
                    i14 = iFloatValue;
                    canvas.drawText(str.charAt(i11) + "", 0, 1, ((list.get(i11).floatValue() - fMeasureText2) / 2.0f) + i14, f13, (Paint) textPaint2);
                }
                iFloatValue = (int) (list.get(i11).floatValue() + i14);
            }
            i16 = i11 + 1;
            bitmapCreateBitmap = bitmap;
            list5 = list;
            list6 = list2;
            iMax = i10;
            textPaint4 = textPaint2;
            canvas2 = canvas;
        }
        return bitmapCreateBitmap;
    }
}
