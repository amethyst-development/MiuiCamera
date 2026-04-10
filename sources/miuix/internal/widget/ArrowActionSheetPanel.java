package miuix.internal.widget;

import Zh.h;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import bi.EnumC1404b;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ArrowActionSheetPanel extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AppCompatImageView f25703a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f25704c;
    public EnumC1404b d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25705f;

    public ArrowActionSheetPanel(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = context;
        context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_sheet_content_panel_radius);
        this.e = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_sheet_arrow_icon_link_offset);
        context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_sheet_arrow_icon_long_side);
        context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_sheet_arrow_icon_short_side);
        this.f25705f = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_sheet_arrow_content_panel_max_height);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f25703a = (AppCompatImageView) findViewById(C3113a.h.action_sheet_arrow_view);
        this.f25704c = (ViewGroup) findViewById(C3113a.h.action_sheet_content);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        EnumC1404b enumC1404b = this.d;
        Point point = new Point();
        boolean z7 = getLayoutDirection() == 1;
        int iOrdinal = enumC1404b.ordinal();
        int i14 = this.e;
        switch (iOrdinal) {
            case 0:
                point.x = (this.f25704c.getMeasuredWidth() / 2) - (this.f25703a.getWidth() / 2);
                point.y = 0;
                break;
            case 1:
                if (!z7) {
                    point.x = i14;
                    point.y = 0;
                } else {
                    point.x = (this.f25704c.getMeasuredWidth() - i14) - this.f25703a.getWidth();
                    point.y = 0;
                }
                break;
            case 2:
                if (!z7) {
                    point.x = (this.f25704c.getMeasuredWidth() - i14) - this.f25703a.getWidth();
                    point.y = 0;
                } else {
                    point.x = i14;
                    point.y = 0;
                }
                break;
            case 3:
                if (!z7) {
                    point.x = 0;
                    point.y = i14;
                } else {
                    point.x = this.f25704c.getMeasuredWidth();
                    point.y = i14;
                }
                break;
            case 4:
                if (!z7) {
                    point.x = 0;
                    point.y = (this.f25704c.getMeasuredHeight() - i14) - this.f25703a.getHeight();
                } else {
                    point.x = this.f25704c.getMeasuredWidth();
                    point.y = (this.f25704c.getMeasuredHeight() - i14) - this.f25703a.getMeasuredHeight();
                }
                break;
            case 5:
                point.x = (this.f25704c.getMeasuredWidth() / 2) - (this.f25703a.getWidth() / 2);
                point.y = this.f25704c.getMeasuredHeight();
                break;
            case 6:
                if (!z7) {
                    point.x = i14;
                    point.y = this.f25704c.getMeasuredHeight();
                } else {
                    point.x = (this.f25704c.getMeasuredWidth() - i14) - this.f25703a.getWidth();
                    point.y = this.f25704c.getMeasuredHeight();
                }
                break;
            case 7:
                if (!z7) {
                    point.x = (this.f25704c.getMeasuredWidth() - i14) - this.f25703a.getWidth();
                    point.y = this.f25704c.getMeasuredHeight();
                } else {
                    point.x = i14;
                    point.y = this.f25704c.getMeasuredHeight();
                }
                break;
            case 8:
                if (!z7) {
                    point.x = this.f25704c.getMeasuredWidth();
                    point.y = i14;
                } else {
                    point.x = 0;
                    point.y = i14;
                }
                break;
            case 9:
                if (!z7) {
                    point.x = this.f25704c.getMeasuredWidth();
                    point.y = (this.f25704c.getMeasuredHeight() - i14) - this.f25703a.getMeasuredHeight();
                } else {
                    point.x = 0;
                    point.y = (this.f25704c.getMeasuredHeight() - i14) - this.f25703a.getHeight();
                }
                break;
            case 10:
                if (!z7) {
                    point.x = 0;
                    point.y = (this.f25704c.getMeasuredHeight() / 2) - (this.f25703a.getHeight() / 2);
                } else {
                    point.x = this.f25704c.getMeasuredWidth();
                    point.y = (this.f25704c.getMeasuredHeight() / 2) - (this.f25703a.getHeight() / 2);
                }
                break;
            case 11:
                if (!z7) {
                    point.x = this.f25704c.getMeasuredWidth();
                    point.y = (this.f25704c.getMeasuredHeight() / 2) - (this.f25703a.getHeight() / 2);
                } else {
                    point.x = 0;
                    point.y = (this.f25704c.getMeasuredHeight() / 2) - (this.f25703a.getHeight() / 2);
                }
                break;
        }
        AppCompatImageView appCompatImageView = this.f25703a;
        int i15 = point.x;
        appCompatImageView.layout(i15, point.y, appCompatImageView.getMeasuredWidth() + i15, this.f25703a.getMeasuredHeight() + point.y);
        EnumC1404b enumC1404b2 = this.d;
        Point point2 = new Point();
        boolean z10 = getLayoutDirection() == 1;
        switch (enumC1404b2.ordinal()) {
            case 0:
                point2.x = point.x - ((this.f25704c.getMeasuredWidth() - this.f25703a.getMeasuredWidth()) / 2);
                point2.y = this.f25703a.getMeasuredHeight() + point.y;
                break;
            case 1:
                if (!z10) {
                    point2.x = point.x - i14;
                    point2.y = this.f25703a.getMeasuredHeight() + point.y;
                } else {
                    point2.x = point.x - ((this.f25704c.getMeasuredWidth() - this.f25703a.getMeasuredWidth()) - i14);
                    point2.y = this.f25703a.getMeasuredHeight() + point.y;
                }
                break;
            case 2:
                if (!z10) {
                    point2.x = point.x - ((this.f25704c.getMeasuredWidth() - this.f25703a.getMeasuredWidth()) - i14);
                    point2.y = this.f25703a.getMeasuredHeight() + point.y;
                } else {
                    point2.x = point.x - i14;
                    point2.y = this.f25703a.getMeasuredHeight() + point.y;
                }
                break;
            case 3:
                if (!z10) {
                    point2.x = this.f25703a.getMeasuredWidth() + point.x;
                    point2.y = point.y - i14;
                } else {
                    point2.x = point.x - this.f25704c.getMeasuredWidth();
                    point2.y = point.y - i14;
                }
                break;
            case 4:
                if (!z10) {
                    point2.x = this.f25703a.getMeasuredWidth() + point.x;
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) - i14);
                } else {
                    point2.x = point.x - this.f25704c.getMeasuredWidth();
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) - i14);
                }
                break;
            case 5:
                point2.x = point.x - ((this.f25704c.getMeasuredWidth() - this.f25703a.getMeasuredWidth()) / 2);
                point2.y = point.y - this.f25704c.getMeasuredHeight();
                break;
            case 6:
                if (!z10) {
                    point2.x = point.x - i14;
                    point2.y = point.y - this.f25704c.getMeasuredHeight();
                } else {
                    point2.x = point.x - ((this.f25704c.getMeasuredWidth() - this.f25703a.getMeasuredWidth()) - i14);
                    point2.y = point.y - this.f25704c.getMeasuredHeight();
                }
                break;
            case 7:
                if (!z10) {
                    point2.x = point.x - ((this.f25704c.getMeasuredWidth() - this.f25703a.getMeasuredWidth()) - i14);
                    point2.y = point.y - this.f25704c.getMeasuredHeight();
                } else {
                    point2.x = point.x - i14;
                    point2.y = point.y - this.f25704c.getMeasuredHeight();
                }
                break;
            case 8:
                if (!z10) {
                    point2.x = point.x - this.f25704c.getMeasuredWidth();
                    point2.y = point.y - i14;
                } else {
                    point2.x = this.f25703a.getMeasuredWidth() + point.x;
                    point2.y = point.y - i14;
                }
                break;
            case 9:
                if (!z10) {
                    point2.x = point.x - this.f25704c.getMeasuredWidth();
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) - i14);
                } else {
                    point2.x = this.f25703a.getMeasuredWidth() + point.x;
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) - i14);
                }
                break;
            case 10:
                if (!z10) {
                    point2.x = this.f25703a.getMeasuredWidth() + point.x;
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) / 2);
                } else {
                    point2.x = point.x - this.f25704c.getMeasuredWidth();
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) / 2);
                }
                break;
            case 11:
                if (!z10) {
                    point2.x = point.x - this.f25704c.getMeasuredWidth();
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) / 2);
                } else {
                    point2.x = this.f25703a.getMeasuredWidth() + point.x;
                    point2.y = point.y - ((this.f25704c.getMeasuredHeight() - this.f25703a.getMeasuredHeight()) / 2);
                }
                break;
        }
        ViewGroup viewGroup = this.f25704c;
        int i16 = point2.x;
        viewGroup.layout(i16, point2.y, viewGroup.getMeasuredWidth() + i16, this.f25704c.getMeasuredHeight() + point2.y);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        EnumC1404b enumC1404b;
        Drawable drawable;
        if (this.f25703a.getDrawable() == null) {
            EnumC1404b enumC1404b2 = this.d;
            Context context = this.b;
            boolean zD = h.d(context);
            boolean z4 = getLayoutDirection() == 1;
            switch (enumC1404b2.ordinal()) {
                case 0:
                case 1:
                case 2:
                    drawable = AppCompatResources.getDrawable(context, zD ? C3113a.g.miuix_appcompat_arrow_action_sheet_top_dark : C3113a.g.miuix_appcompat_arrow_action_sheet_top_light);
                    break;
                case 3:
                case 4:
                case 10:
                    drawable = !z4 ? AppCompatResources.getDrawable(context, zD ? C3113a.g.miuix_appcompat_arrow_action_sheet_left_dark : C3113a.g.miuix_appcompat_arrow_action_sheet_left_light) : AppCompatResources.getDrawable(context, zD ? C3113a.g.miuix_appcompat_arrow_action_sheet_right_dark : C3113a.g.miuix_appcompat_arrow_action_sheet_right_light);
                    break;
                case 5:
                case 6:
                case 7:
                    drawable = AppCompatResources.getDrawable(context, zD ? C3113a.g.miuix_appcompat_arrow_action_sheet_bottom_dark : C3113a.g.miuix_appcompat_arrow_action_sheet_bottom_light);
                    break;
                case 8:
                case 9:
                case 11:
                    drawable = !z4 ? AppCompatResources.getDrawable(context, zD ? C3113a.g.miuix_appcompat_arrow_action_sheet_right_dark : C3113a.g.miuix_appcompat_arrow_action_sheet_right_light) : AppCompatResources.getDrawable(context, zD ? C3113a.g.miuix_appcompat_arrow_action_sheet_left_dark : C3113a.g.miuix_appcompat_arrow_action_sheet_left_light);
                    break;
                default:
                    drawable = null;
                    break;
            }
            this.f25703a.setImageDrawable(drawable);
        }
        super.onMeasure(i10, i11);
        int measuredWidth = this.f25703a.getMeasuredWidth();
        int measuredHeight = this.f25703a.getMeasuredHeight();
        int measuredWidth2 = this.f25704c.getMeasuredWidth();
        int measuredHeight2 = this.f25704c.getMeasuredHeight();
        EnumC1404b enumC1404b3 = this.d;
        EnumC1404b enumC1404b4 = EnumC1404b.b;
        EnumC1404b enumC1404b5 = EnumC1404b.f11579j;
        EnumC1404b enumC1404b6 = EnumC1404b.f11578i;
        EnumC1404b enumC1404b7 = EnumC1404b.e;
        EnumC1404b enumC1404b8 = EnumC1404b.d;
        EnumC1404b enumC1404b9 = EnumC1404b.f11581l;
        EnumC1404b enumC1404b10 = EnumC1404b.f11580k;
        EnumC1404b enumC1404b11 = EnumC1404b.f11575f;
        EnumC1404b enumC1404b12 = EnumC1404b.f11573a;
        EnumC1404b enumC1404b13 = EnumC1404b.f11577h;
        EnumC1404b enumC1404b14 = EnumC1404b.f11576g;
        EnumC1404b enumC1404b15 = EnumC1404b.f11574c;
        int i13 = this.f25705f;
        if (enumC1404b3 == enumC1404b4 || enumC1404b3 == enumC1404b15 || enumC1404b3 == enumC1404b14 || enumC1404b3 == enumC1404b13 || enumC1404b3 == enumC1404b12 || enumC1404b3 == enumC1404b11) {
            i12 = measuredWidth2;
            enumC1404b = enumC1404b5;
            int i14 = i13 - measuredHeight;
            if (measuredHeight2 > i14) {
                measureChild(this.f25704c, View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
                measuredHeight2 = this.f25704c.getMeasuredHeight();
            }
        } else if ((enumC1404b3 == enumC1404b10 || enumC1404b3 == enumC1404b9 || enumC1404b3 == enumC1404b8 || enumC1404b3 == enumC1404b7 || enumC1404b3 == enumC1404b6 || enumC1404b3 == enumC1404b5) && measuredHeight2 > i13) {
            i12 = measuredWidth2;
            enumC1404b = enumC1404b5;
            measureChild(this.f25704c, View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
            measuredHeight2 = this.f25704c.getMeasuredHeight();
        } else {
            i12 = measuredWidth2;
            enumC1404b = enumC1404b5;
        }
        EnumC1404b enumC1404b16 = this.d;
        if (enumC1404b16 == enumC1404b4 || enumC1404b16 == enumC1404b15 || enumC1404b16 == enumC1404b14 || enumC1404b16 == enumC1404b13 || enumC1404b16 == enumC1404b12 || enumC1404b16 == enumC1404b11) {
            setMeasuredDimension(i12, measuredHeight + measuredHeight2);
            return;
        }
        if (enumC1404b16 == enumC1404b10 || enumC1404b16 == enumC1404b9 || enumC1404b16 == enumC1404b8 || enumC1404b16 == enumC1404b7 || enumC1404b16 == enumC1404b6 || enumC1404b16 == enumC1404b) {
            setMeasuredDimension(measuredWidth + i12, measuredHeight2);
        }
    }

    public void setArrowMode(EnumC1404b enumC1404b) {
        this.d = enumC1404b;
    }
}
