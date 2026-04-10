package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MagicIndicator extends LinearLayout implements MagicView.OnScrollIndexListener, MagicView.OnModeChangeListener {
    private static final String TAG = "MagicIndicator";
    private int mDegree;
    private MagicView mMagicView;
    private final Map<String, TextView> textViewsMap;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MagicIndicator(Context context) {
        super(context);
        this.textViewsMap = Collections.synchronizedMap(new LinkedHashMap());
        init();
    }

    private void init() {
        setLayoutTransition(new LayoutTransition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$generateTextView$0(String str, View view) {
        this.mMagicView.setCurrentIp(str);
        refreshTextView();
    }

    public void addEndpoint(String str) {
        MagicAdapter adapter = this.mMagicView.getAdapter();
        if (adapter != null) {
            int i10 = 0;
            for (Map.Entry<String, String> entry : adapter.getLabelMap().entrySet()) {
                if (entry.getValue().equals(str)) {
                    break;
                } else if (!TextUtils.isEmpty(entry.getValue())) {
                    i10++;
                }
            }
            for (Map.Entry<String, String> entry2 : adapter.getLabelMap().entrySet()) {
                if (entry2.getValue().equals(str) && !this.textViewsMap.containsKey(str)) {
                    TextView textViewGenerateTextView = generateTextView(str, entry2.getKey());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    this.textViewsMap.put(str, textViewGenerateTextView);
                    if (getChildCount() > i10) {
                        addView(textViewGenerateTextView, i10, layoutParams);
                        return;
                    } else {
                        addView(textViewGenerateTextView, layoutParams);
                        return;
                    }
                }
            }
        }
    }

    public void bindView(MagicView magicView) {
        this.mMagicView = magicView;
        magicView.addScrollIndexListener(this);
        this.mMagicView.addModeChangeListener(this);
    }

    public TextView generateTextView(final String str, String str2) {
        TextView textView = new TextView(getContext());
        textView.setText(str2);
        int dimension = (int) getResources().getDimension(R.dimen.cvz);
        textView.setPadding(dimension, dimension, dimension, dimension);
        textView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cw0));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setRotation(this.mDegree);
        if (str.equals(this.mMagicView.getCurrentIp())) {
            textView.setTextColor(o.x());
        } else {
            textView.setTextColor(ContextCompat.getColor(getContext(), R.color.monitor_magic_indicator_un_checked));
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f17297a.lambda$generateTextView$0(str, view);
            }
        });
        return textView;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.OnScrollIndexListener
    public void onScrollIndex() {
        refreshTextView();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.OnModeChangeListener
    public void onToggleMode() {
        toggleShowMode();
    }

    public void refreshTextView() {
        for (Map.Entry<String, TextView> entry : this.textViewsMap.entrySet()) {
            TextView value = entry.getValue();
            if (value != null) {
                if (entry.getKey().equals(this.mMagicView.getCurrentIp())) {
                    Log.d(TAG, "refreshTextView: CurrentIp() = " + this.mMagicView.getCurrentIp() + ",label = " + ((Object) value.getText()), new Object[0]);
                    value.setTextColor(o.x());
                } else {
                    value.setTextColor(ContextCompat.getColor(getContext(), R.color.monitor_magic_indicator_un_checked));
                }
            }
        }
    }

    public void removeEndPoint(String str) {
        if (this.mMagicView.getAdapter() != null) {
            Iterator<Map.Entry<String, TextView>> it = this.textViewsMap.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getKey().equals(str)) {
                    TextView textViewRemove = this.textViewsMap.remove(str);
                    Log.d(TAG, "addEndpoint: removeView", new Object[0]);
                    removeView(textViewRemove);
                    refreshTextView();
                    return;
                }
            }
        }
    }

    public void setDegree(int i10) {
        this.mDegree = i10;
        Iterator<Map.Entry<String, TextView>> it = this.textViewsMap.entrySet().iterator();
        while (it.hasNext()) {
            TextView value = it.next().getValue();
            if (value != null) {
                value.setRotation(i10);
            }
        }
    }

    public void toggleShowMode() {
        setVisibility(8);
    }

    public MagicIndicator(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textViewsMap = Collections.synchronizedMap(new LinkedHashMap());
        init();
    }

    public MagicIndicator(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.textViewsMap = Collections.synchronizedMap(new LinkedHashMap());
        init();
    }
}
