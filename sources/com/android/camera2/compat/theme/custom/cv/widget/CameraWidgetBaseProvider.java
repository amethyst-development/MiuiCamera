package com.android.camera2.compat.theme.custom.cv.widget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.cv.widget.WidgetResponse;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CameraWidgetBaseProvider extends AppWidgetProvider {
    private static final String TAG = "CameraWidgetBaseProvider";
    protected int randomID = 1;
    protected WidgetResponse response;

    private void refreshAppWidgets(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        initViewList(context);
        for (int i10 : iArr) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), this.response.getLayoutResId());
            Log.i(TAG, "refreshAppWidgets", new Object[0]);
            refreshItems(remoteViews);
            setWidgetIntent(context, remoteViews);
            appWidgetManager.updateAppWidget(i10, remoteViews);
        }
    }

    private void refreshItems(RemoteViews remoteViews) {
        for (int i10 = 0; i10 < this.response.getContentList().size(); i10++) {
            WidgetResponse.WidgetItem widgetItem = this.response.getContentList().get(i10);
            remoteViews.setImageViewResource(widgetItem.mItemId.intValue(), widgetItem.mWidgetIcon.intValue());
            remoteViews.setContentDescription(widgetItem.mItemId.intValue(), widgetItem.mWidgetName);
        }
    }

    public abstract void initViewList(Context context);

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        super.onDeleted(context, iArr);
        Log.i(TAG, "onDeleted", new Object[0]);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        super.onDisabled(context);
        Log.i(TAG, "onDisabled()", new Object[0]);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        Log.i(TAG, "onUpdate", new Object[0]);
        super.onUpdate(context, appWidgetManager, iArr);
        refreshAppWidgets(context, appWidgetManager, iArr);
    }

    public abstract void setWidgetIntent(Context context, RemoteViews remoteViews);
}
