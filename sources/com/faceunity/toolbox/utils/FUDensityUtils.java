package com.faceunity.toolbox.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0007J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0007J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\bH\u0007¨\u0006\u0015"}, d2 = {"Lcom/faceunity/toolbox/utils/FUDensityUtils;", "", "()V", "dp2px", "", "context", "Landroid/content/Context;", "dpVal", "", "getPixelById", "dimensionId", "getScreenHeight", "getScreenMetrics", "Landroid/graphics/Point;", "getScreenRate", "getScreenWidth", "px2dp", "pxVal", "px2sp", "sp2px", "spVal", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
public final class FUDensityUtils {
    public static final FUDensityUtils INSTANCE = new FUDensityUtils();

    private FUDensityUtils() {
    }

    public static final int dp2px(Context context, float dpVal) {
        l.g(context, "context");
        Resources resources = context.getResources();
        l.b(resources, "context.resources");
        return (int) TypedValue.applyDimension(1, dpVal, resources.getDisplayMetrics());
    }

    public static final int getPixelById(Context context, int dimensionId) {
        l.g(context, "context");
        return context.getResources().getDimensionPixelSize(dimensionId);
    }

    public static final int getScreenHeight(Context context) {
        l.g(context, "context");
        Resources resources = context.getResources();
        l.b(resources, "context.resources");
        return resources.getDisplayMetrics().heightPixels;
    }

    public static final Point getScreenMetrics(Context context) {
        l.g(context, "context");
        Resources resources = context.getResources();
        l.b(resources, "context.resources");
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static final float getScreenRate(Context context) {
        l.g(context, "context");
        Point screenMetrics = getScreenMetrics(context);
        return screenMetrics.y / screenMetrics.x;
    }

    public static final int getScreenWidth(Context context) {
        l.g(context, "context");
        Resources resources = context.getResources();
        l.b(resources, "context.resources");
        return resources.getDisplayMetrics().widthPixels;
    }

    public static final float px2dp(Context context, float pxVal) {
        l.g(context, "context");
        Resources resources = context.getResources();
        l.b(resources, "context.resources");
        return pxVal / resources.getDisplayMetrics().density;
    }

    public static final float px2sp(Context context, float pxVal) {
        l.g(context, "context");
        Resources resources = context.getResources();
        l.b(resources, "context.resources");
        return pxVal / resources.getDisplayMetrics().scaledDensity;
    }

    public static final int sp2px(Context context, float spVal) {
        l.g(context, "context");
        Resources resources = context.getResources();
        l.b(resources, "context.resources");
        return (int) TypedValue.applyDimension(2, spVal, resources.getDisplayMetrics());
    }
}
