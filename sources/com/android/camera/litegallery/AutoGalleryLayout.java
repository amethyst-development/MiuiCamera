package com.android.camera.litegallery;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import m3.t;
import m3.v;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class AutoGalleryLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15439a;

    static {
        b.c("AutoGalleryLayout");
    }

    public AutoGalleryLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15439a = 0.75f;
    }

    private int getItemMarginHor() {
        return C3290b.M() ? getContext().getResources().getDimensionPixelSize(t.gallery_land_item_start_margin) : getContext().getResources().getDimensionPixelSize(t.gallery_port_item_start_margin);
    }

    private int getItemMarginVer() {
        return C3290b.M() ? getContext().getResources().getDimensionPixelSize(t.gallery_land_item_top_margin) : getContext().getResources().getDimensionPixelSize(t.gallery_port_item_top_margin);
    }

    private int getLaptopItemMarginHor() {
        return getContext().getResources().getDimensionPixelSize(t.gallery_laptop_item_start_margin);
    }

    private int getLaptopItemMarginVer() {
        return getContext().getResources().getDimensionPixelSize(t.gallery_laptop_item_top_margin);
    }

    private int getShareAndDeleteButtonMarginEnd() {
        return getContext().getResources().getDimensionPixelSize(t.gallery_item_delete_button_end_margin);
    }

    private int getShareAndDeleteWidth() {
        return getContext().getResources().getDimensionPixelSize(t.gallery_item_delete_button_end_margin) + getContext().getResources().getDimensionPixelSize(t.gallery_item_share_button_end_margin) + (getContext().getResources().getDimensionPixelSize(t.gallery_item_share_or_delete_button) * 2);
    }

    private int getVideoButtonHeight() {
        return C3290b.M() ? getContext().getResources().getDimensionPixelSize(t.gallery_land_video_playbutton_height) : getContext().getResources().getDimensionPixelSize(t.gallery_port_video_playbutton_height);
    }

    private int getVideoButtonMarginBottom() {
        return C3290b.M() ? getContext().getResources().getDimensionPixelSize(t.gallery_land_video_playbutton_bottom_margin) : getContext().getResources().getDimensionPixelSize(t.gallery_port_video_playbutton_bottom_margin);
    }

    private int getVideoButtonMarginStart() {
        return C3290b.M() ? getContext().getResources().getDimensionPixelSize(t.gallery_land_video_playbutton_start_margin) : getContext().getResources().getDimensionPixelSize(t.gallery_port_video_playbutton_start_margin);
    }

    private int getVideoButtonWidth() {
        return C3290b.M() ? getContext().getResources().getDimensionPixelSize(t.gallery_land_video_playbutton_width) : getContext().getResources().getDimensionPixelSize(t.gallery_port_video_playbutton_width);
    }

    public final boolean a(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt.getId() == v.playerButton) {
                return (getVideoButtonMarginStart() + getVideoButtonWidth()) + getShareAndDeleteWidth() > i10;
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        Rect rect;
        int iWidth;
        int iHeight;
        int iWidth2;
        int iHeight2;
        super.onLayout(z4, i10, i11, i12, i13);
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (C3290b.R()) {
            float f10 = i14;
            float f11 = i15;
            float f12 = f10 / f11;
            float f13 = this.f15439a;
            if (f12 < f13) {
                int i16 = (int) (f10 / 1.06f);
                int i17 = (i14 - i16) / 2;
                int i18 = (int) (i16 / f13);
                int i19 = (i15 - i18) / 2;
                rect = new Rect(i17, i19, i16 + i17, i18 + i19);
            } else {
                int i20 = (int) (f11 / 1.06f);
                int i21 = (i15 - i20) / 2;
                int i22 = (int) (i20 * f13);
                int i23 = (i14 - i22) / 2;
                rect = new Rect(i23, i21, i22 + i23, i20 + i21);
            }
        } else if (!C3290b.W()) {
            int itemMarginHor = getItemMarginHor();
            int itemMarginVer = getItemMarginVer();
            int i24 = i14 - (itemMarginHor * 2);
            rect = new Rect(itemMarginHor, itemMarginVer, i24 + itemMarginHor, ((int) (i24 / this.f15439a)) + itemMarginVer);
        } else if ((i14 - (getLaptopItemMarginHor() * 2)) / (i15 - (getLaptopItemMarginVer() * 2)) < this.f15439a) {
            int laptopItemMarginHor = getLaptopItemMarginHor();
            int i25 = i14 - (laptopItemMarginHor * 2);
            int i26 = (int) (i25 / this.f15439a);
            int i27 = (i15 - i26) / 2;
            rect = new Rect(laptopItemMarginHor, i27, i25 + laptopItemMarginHor, i26 + i27);
        } else {
            int laptopItemMarginVer = getLaptopItemMarginVer();
            int i28 = i15 - (laptopItemMarginVer * 2);
            int i29 = (int) (i28 * this.f15439a);
            int i30 = (i14 - i29) / 2;
            rect = new Rect(i30, laptopItemMarginVer, i29 + i30, i28 + laptopItemMarginVer);
        }
        for (int i31 = 0; i31 < childCount; i31++) {
            View childAt = getChildAt(i31);
            if (childAt.getVisibility() != 8) {
                int id2 = childAt.getId();
                if (id2 == v.imageView || id2 == v.playerView || id2 == v.cover) {
                    iWidth = rect.left;
                    iHeight = rect.top;
                    iWidth2 = rect.width();
                    iHeight2 = rect.height();
                } else if (id2 == v.logo) {
                    iWidth = rect.left;
                    iHeight = rect.top;
                    iWidth2 = childAt.getMeasuredWidth();
                    iHeight2 = childAt.getMeasuredHeight();
                } else if (id2 == v.share_and_delete) {
                    iWidth2 = childAt.getMeasuredWidth();
                    iHeight2 = childAt.getMeasuredHeight();
                    iWidth = (rect.right - iWidth2) - getShareAndDeleteButtonMarginEnd();
                    iHeight = ((rect.height() + rect.top) - iHeight2) - getContext().getResources().getDimensionPixelSize(t.gallery_item_share_or_delete_button_bottom_margin);
                    if (a(rect.width())) {
                        iHeight -= getVideoButtonHeight() + getVideoButtonMarginBottom();
                        iWidth = rect.left + ((rect.width() - iWidth2) / 2);
                    }
                } else if (id2 == v.playerButton) {
                    iWidth2 = getVideoButtonWidth();
                    iHeight2 = getVideoButtonHeight();
                    iWidth = a(rect.width()) ? ((rect.width() - iWidth2) / 2) + rect.left : rect.left + getVideoButtonMarginStart();
                    iHeight = ((rect.height() + rect.top) - iHeight2) - getVideoButtonMarginBottom();
                } else {
                    iWidth = 0;
                    iHeight = 0;
                    iWidth2 = 0;
                    iHeight2 = 0;
                }
                childAt.layout(iWidth, iHeight, iWidth2 + iWidth, iHeight2 + iHeight);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        Size size;
        int size2 = View.MeasureSpec.getSize(i10);
        int size3 = View.MeasureSpec.getSize(i11);
        if (C3290b.P()) {
            size = new Size(size2, size3);
        } else {
            size = new Size(size2, (getItemMarginVer() * 2) + ((int) ((size2 - (getItemMarginHor() * 2)) / this.f15439a)));
        }
        int width = size.getWidth();
        int height = size.getHeight();
        measureChildren(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        setMeasuredDimension(width, height);
    }
}
