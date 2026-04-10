package com.android.camera2.compat.theme.custom.cv.widget;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WidgetResponse {
    private final List<WidgetItem> mContentList;
    private final int mLayoutResId;
    private final String mTitle;

    public static class WidgetItem {
        protected Integer mItemId;
        protected Integer mWidgetIcon;
        protected String mWidgetInfo;
        protected String mWidgetName;

        public WidgetItem(String str, Integer num, String str2, Integer num2) {
            this.mWidgetIcon = num;
            this.mWidgetName = str;
            this.mWidgetInfo = str2;
            this.mItemId = num2;
        }
    }

    public WidgetResponse(String str, List<WidgetItem> list, int i10) {
        this.mTitle = str;
        this.mContentList = list;
        this.mLayoutResId = i10;
    }

    public List<WidgetItem> getContentList() {
        return this.mContentList;
    }

    public int getLayoutResId() {
        return this.mLayoutResId;
    }

    public String getTitle() {
        return this.mTitle;
    }
}
