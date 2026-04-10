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
public class CameraRedVideoWidgetProvider extends CameraWidgetBaseProvider {
    @Override // com.android.camera2.compat.theme.custom.cv.widget.CameraWidgetBaseProvider
    public void initViewList(Context context) {
        this.randomID = 6;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String string = context.getResources().getString(R.string.gxt);
        arrayList4.add(Integer.valueOf(R.id.camera_red_video_widget_icon_1));
        arrayList4.add(Integer.valueOf(R.id.camera_red_video_widget_icon_2));
        arrayList4.add(Integer.valueOf(R.id.camera_red_video_widget_icon_3));
        arrayList.add("master_shot");
        arrayList.add("master_red");
        arrayList.add("master_green");
        arrayList2.add(context.getResources().getString(R.string.f7i));
        arrayList2.add(context.getResources().getString(R.string.f_l));
        arrayList2.add(context.getResources().getString(R.string.f_o));
        arrayList3.add(Integer.valueOf(R.drawable.ic_widget_master_shot));
        arrayList3.add(Integer.valueOf(R.drawable.ic_widget_master_red));
        arrayList3.add(Integer.valueOf(R.drawable.ic_widget_master_green));
        for (int i10 = 0; i10 < 3; i10++) {
            arrayList5.add(new WidgetResponse.WidgetItem((String) arrayList2.get(i10), (Integer) arrayList3.get(i10), (String) arrayList.get(i10), (Integer) arrayList4.get(i10)));
        }
        this.response = new WidgetResponse(string, arrayList5, R.layout.eem);
    }

    @Override // com.android.camera2.compat.theme.custom.cv.widget.CameraWidgetBaseProvider
    public void setWidgetIntent(Context context, RemoteViews remoteViews) {
        for (int i10 = 0; i10 < this.response.getContentList().size(); i10++) {
            WidgetResponse.WidgetItem widgetItem = this.response.getContentList().get(i10);
            Intent intent = new Intent(context, (Class<?>) Camera.class);
            intent.putExtra("android.intent.extra.CAMERA_MODE", "VIDEO");
            if (widgetItem.mWidgetInfo.equals("master_shot")) {
                intent.putExtra("android.intent.extra.CAMERA_CC_LOCK", widgetItem.mWidgetInfo);
            } else {
                intent.putExtra("android.intent.extra.CAMERA_MASTER_FILTER_MODE", widgetItem.mWidgetInfo);
            }
            intent.putExtra("android.intent.extra.USE_REAR_CAMERA", true);
            intent.putExtra("com.android.systemui.camera_launch_source", "desk_widget_launch");
            intent.setAction("android.media.action.VOICE_COMMAND");
            intent.setFlags(32768);
            remoteViews.setOnClickPendingIntent(widgetItem.mItemId.intValue(), PendingIntent.getActivity(context, (this.randomID * 10) + i10, intent, 67108864));
        }
    }
}
