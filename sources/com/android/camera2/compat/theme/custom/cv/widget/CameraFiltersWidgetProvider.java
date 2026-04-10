package com.android.camera2.compat.theme.custom.cv.widget;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.cv.widget.WidgetResponse;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CameraFiltersWidgetProvider extends CameraWidgetBaseProvider {
    @Override // com.android.camera2.compat.theme.custom.cv.widget.CameraWidgetBaseProvider
    public void initViewList(Context context) {
        this.randomID = 2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String string = context.getResources().getString(R.string.gxh);
        arrayList4.add(Integer.valueOf(R.id.camera_widget_filter_icon_1));
        arrayList4.add(Integer.valueOf(R.id.camera_widget_filter_icon_2));
        arrayList4.add(Integer.valueOf(R.id.camera_widget_filter_icon_3));
        arrayList4.add(Integer.valueOf(R.id.camera_widget_filter_icon_4));
        arrayList.add("filter_LVIV");
        arrayList.add("filter_LBWNAT");
        arrayList.add("filter_LNAT");
        arrayList.add("filter_LBWHC");
        arrayList2.add(context.getResources().getString(R.string.fbq));
        arrayList2.add(context.getResources().getString(R.string.fbs));
        arrayList2.add(context.getResources().getString(R.string.fbo));
        arrayList2.add(context.getResources().getString(R.string.fbt));
        arrayList3.add(Integer.valueOf(R.drawable.ic_widget_filter_lviv));
        arrayList3.add(Integer.valueOf(R.drawable.ic_widget_filter_lbwnat));
        arrayList3.add(Integer.valueOf(R.drawable.ic_widget_filter_lnat));
        arrayList3.add(Integer.valueOf(R.drawable.ic_widget_filter_lbwhc));
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList5.add(new WidgetResponse.WidgetItem((String) arrayList2.get(i10), (Integer) arrayList3.get(i10), (String) arrayList.get(i10), (Integer) arrayList4.get(i10)));
        }
        this.response = new WidgetResponse(string, arrayList5, R.layout.eei);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.widget.CameraWidgetBaseProvider
    public void setWidgetIntent(Context context, RemoteViews remoteViews) {
        for (int i10 = 0; i10 < this.response.getContentList().size(); i10++) {
            WidgetResponse.WidgetItem widgetItem = this.response.getContentList().get(i10);
            Intent intent = new Intent(context, (Class<?>) Camera.class);
            intent.putExtra("android.intent.extra.CAMERA_MODE", "CAPTURE");
            intent.putExtra("android.intent.extra.CAMERA_FILTER_MODE", widgetItem.mWidgetInfo);
            intent.putExtra("android.intent.extra.USE_REAR_CAMERA", true);
            intent.putExtra("com.android.systemui.camera_launch_source", "desk_widget_launch");
            intent.setAction("android.media.action.VOICE_COMMAND");
            intent.setFlags(32768);
            remoteViews.setOnClickPendingIntent(widgetItem.mItemId.intValue(), PendingIntent.getActivity(context, (this.randomID * 10) + i10, intent, 67108864));
        }
    }
}
