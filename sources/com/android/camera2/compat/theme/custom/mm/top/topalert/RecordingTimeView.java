package com.android.camera2.compat.theme.custom.mm.top.topalert;

import A.C0628t2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.android.camera.R;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import j6.C2797b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class RecordingTimeView extends FrameLayout {
    private final TextView mAlertMaxRecordingText;
    private final ImageView mAlertRecordingInfinityDenominator;
    private final Drawable mAlertRecordingInfinityDenominatorDrawable;
    private final TextView mAlertRecordingText;
    private final TextView mAlertRecordingTextDenominator;
    private final TextView mAlertRecordingTextNumerator;
    private final TextView mFastmotionProAlertRecordingText;

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$camera2$compat$theme$custom$mm$top$topalert$RecordingTimeView$RecordingTimeStyle;

        static {
            int[] iArr = new int[RecordingTimeStyle.values().length];
            $SwitchMap$com$android$camera2$compat$theme$custom$mm$top$topalert$RecordingTimeView$RecordingTimeStyle = iArr;
            try {
                iArr[RecordingTimeStyle.FASTMOTION_TIME_STYLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$camera2$compat$theme$custom$mm$top$topalert$RecordingTimeView$RecordingTimeStyle[RecordingTimeStyle.MI_LIVE_MASTER_TIME_STYLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$android$camera2$compat$theme$custom$mm$top$topalert$RecordingTimeView$RecordingTimeStyle[RecordingTimeStyle.TIMER_BURST_TIME_STYLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$android$camera2$compat$theme$custom$mm$top$topalert$RecordingTimeView$RecordingTimeStyle[RecordingTimeStyle.VIDEO_RECORD_TIME_STYLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum RecordingTimeStyle {
        VIDEO_RECORD_TIME_STYLE,
        FASTMOTION_TIME_STYLE,
        MI_LIVE_MASTER_TIME_STYLE,
        TIMER_BURST_TIME_STYLE
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RecordingTimeView(@NonNull Context context) {
        this(context, null);
    }

    private void fastmotionTimeStyle() {
        this.mAlertRecordingText.setVisibility(0);
        this.mFastmotionProAlertRecordingText.setVisibility(0);
        this.mFastmotionProAlertRecordingText.setText("00:00");
    }

    private void miLiveMasterTimeStyle() {
    }

    private void setTimeContentDescription(TextView textView, String str) {
        if (C0628t2.f402f.d) {
            textView.setFocusable(true);
            if (str.split(":").length < 3) {
                textView.setContentDescription("00:".concat(str));
            }
        }
    }

    private void timerBurstTimeStyle() {
        this.mAlertRecordingTextNumerator.setVisibility(0);
        this.mAlertRecordingTextDenominator.setVisibility(0);
        this.mAlertRecordingInfinityDenominator.setVisibility(0);
    }

    private void videoRecordTimeStyle() {
        this.mAlertRecordingText.setVisibility(0);
    }

    public void switchRecordingTimeStyle(RecordingTimeStyle recordingTimeStyle) {
        this.mAlertRecordingText.setVisibility(8);
        this.mFastmotionProAlertRecordingText.setVisibility(8);
        this.mAlertMaxRecordingText.setVisibility(8);
        this.mAlertRecordingTextNumerator.setVisibility(8);
        this.mAlertRecordingTextDenominator.setVisibility(8);
        this.mAlertRecordingInfinityDenominator.setVisibility(8);
        int i10 = AnonymousClass1.$SwitchMap$com$android$camera2$compat$theme$custom$mm$top$topalert$RecordingTimeView$RecordingTimeStyle[recordingTimeStyle.ordinal()];
        if (i10 == 1) {
            fastmotionTimeStyle();
            return;
        }
        if (i10 == 2) {
            miLiveMasterTimeStyle();
        } else if (i10 != 3) {
            videoRecordTimeStyle();
        } else {
            timerBurstTimeStyle();
        }
    }

    public void updateRecordingTime(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setTimeContentDescription(this.mAlertRecordingText, str);
        this.mAlertRecordingText.setText(str);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        setTimeContentDescription(this.mFastmotionProAlertRecordingText, str2);
        this.mFastmotionProAlertRecordingText.setText(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RecordingTimeView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!C2797b.f22994j) {
            c3593b.e.getClass();
        }
        LayoutInflater.from(context).inflate(R.layout.ely, this);
        TextView textView = (TextView) findViewById(R.id.alert_recording_time_view);
        this.mAlertRecordingText = textView;
        TextView textView2 = (TextView) findViewById(R.id.fastmotion_pro_alert_recording_time_view);
        this.mFastmotionProAlertRecordingText = textView2;
        TextView textView3 = (TextView) findViewById(R.id.alert_max_recording_time_view);
        this.mAlertMaxRecordingText = textView3;
        TextView textView4 = (TextView) findViewById(R.id.alert_recording_numerator_view);
        this.mAlertRecordingTextNumerator = textView4;
        TextView textView5 = (TextView) findViewById(R.id.alert_recording_time_denominator_view);
        this.mAlertRecordingTextDenominator = textView5;
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.ic_timerburst_infinity_capture, null);
        this.mAlertRecordingInfinityDenominatorDrawable = drawable;
        ImageView imageView = (ImageView) findViewById(R.id.alert_recording_time_denominator_infinity_view);
        this.mAlertRecordingInfinityDenominator = imageView;
        imageView.setImageDrawable(drawable);
        String customFont = MiThemeCompat.getImpl().getOperationCommon().getCustomFont();
        C2634a.d(textView, customFont);
        C2634a.d(textView2, customFont);
        C2634a.d(textView3, customFont);
        C2634a.d(textView4, customFont);
        C2634a.d(textView5, customFont);
    }
}
