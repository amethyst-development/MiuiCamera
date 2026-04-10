package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import Eg.V;
import F1.k;
import X1.g;
import Xb.I;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1297f0;
import c3.ViewOnClickListenerC1423g;
import c4.i;
import c4.j;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.module.L;
import com.xiaomi.onetrack.a.a;
import g6.C2634a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CinePopupConnectView extends RelativeLayout {
    private static final boolean SHOW_IP_ADDRESS = false;
    private static final String TAG = "RightPopupConnectView";
    private MyAdapter adapter;
    private Button btnConnectStart;
    private ClickEventListener clickEvent;
    private boolean isCanRemoteControl;
    private boolean isStarted;
    private AppCompatButton ivConCamera;
    private AppCompatButton ivConMonitor;
    private View loadingView;
    private int mCheckedType;
    private String mConnectSubTitleText;
    private boolean mIsScreenPromptEnable;
    private List<ItemData> mList;

    @SuppressLint({"UseSwitchCompatOrMaterialCode"})
    private Switch mSwitchRemote;

    @SuppressLint({"UseSwitchCompatOrMaterialCode"})
    private Switch mSwitchScreenPrompt;
    private TextView tvConnectSubTitle;
    private TextView tvConnectTitle;
    private TextView tvIpAddress;
    private View viewList;
    private View viewRoot;
    private LinearLayout viewScreenPrompt;
    private TextView viewScreenTextView;
    private View viewSelect;
    private LinearLayout viewSwitch;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CheckedType {
        public static final int TYPE_CHECKED_CAMERA = 1;
        public static final int TYPE_CHECKED_MONITOR = 0;
    }

    public interface ClickEventListener {
        void onStartBtnClick(int i10, boolean z4, boolean z7, boolean z10);
    }

    public static class ItemData {
        public String ip;
        public String name;

        public ItemData(String str) {
            this.name = str;
        }

        public String getIp() {
            return this.ip;
        }

        public void setIp(String str) {
            this.ip = str;
        }
    }

    public static class MyAdapter extends RecyclerView.Adapter<MyViewHolder> {
        private int mCheckType;
        private Context mContext;
        private List<ItemData> mData;

        public MyAdapter(Context context, List<ItemData> list, int i10) {
            this.mData = list;
            this.mContext = context;
            this.mCheckType = i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<ItemData> list = this.mData;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new MyViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.e7m, viewGroup, false));
        }

        public void setCheckType(int i10) {
            this.mCheckType = i10;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull MyViewHolder myViewHolder, int i10) {
            ItemData itemData = this.mData.get(i10);
            if (this.mCheckType == 1) {
                myViewHolder.itemIv.setImageResource(i.f11670a.f0());
                myViewHolder.itemTv.setText(itemData.name);
            } else {
                myViewHolder.itemIv.setImageResource(i.f11670a.a());
                myViewHolder.itemTv.setText(itemData.name);
            }
        }
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        public ImageView itemIv;
        private TextView itemTv;

        public MyViewHolder(@NonNull View view) {
            super(view);
            this.itemIv = (ImageView) view.findViewById(R.id.item_iv);
            this.itemTv = (TextView) view.findViewById(R.id.item_tv);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CinePopupConnectView(Context context) {
        this(context, null);
    }

    private void initListener() {
        this.viewRoot.setOnClickListener(new com.android.camera.features.mode.street.a(1));
        this.btnConnectStart.setOnClickListener(new k(this, 3));
        this.ivConCamera.setOnClickListener(new g(this, 1));
        this.ivConMonitor.setOnClickListener(new ViewOnClickListenerC1423g(this, 2));
        this.mSwitchRemote.setOnCheckedChangeListener(new c(this, 0));
        Switch r02 = this.mSwitchScreenPrompt;
        if (r02 != null) {
            r02.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.d
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                    this.f17296a.lambda$initListener$5(compoundButton, z4);
                }
            });
        }
    }

    private void initView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e7n, (ViewGroup) null);
        this.viewRoot = viewInflate.findViewById(R.id.rl_connect_layout);
        this.tvConnectTitle = (TextView) viewInflate.findViewById(R.id.tv_connect_title);
        this.tvIpAddress = (TextView) viewInflate.findViewById(R.id.tv_device_ip);
        this.tvConnectSubTitle = (TextView) viewInflate.findViewById(R.id.tv_connect_sub_title);
        String string = ((Boolean) Z.a.a().t(C1297f0.class).map(new com.android.camera.data.data.i(L.f15593a, 0)).orElse(Boolean.FALSE)).booleanValue() ? getResources().getString(R.string.fe4, "5", "120") : getResources().getString(R.string.fe3, "5");
        this.mConnectSubTitleText = string;
        this.tvConnectSubTitle.setText(string);
        this.viewSelect = viewInflate.findViewById(R.id.view_select);
        this.viewList = viewInflate.findViewById(R.id.view_list);
        Button button = (Button) viewInflate.findViewById(R.id.btn_connect_start);
        this.btnConnectStart = button;
        Y.e.b(R.drawable.shape_btn_connect_start_un_press, button);
        this.btnConnectStart.setTextColor(getResources().getColor(R.color.black, null));
        C2634a.g(this.btnConnectStart);
        M.i.g(R.color.btn_primary_pressed_dark, this.btnConnectStart);
        ColorStateList colorStateListA = Y.e.a(getContext().getColor(R.color.white));
        AppCompatButton appCompatButton = (AppCompatButton) viewInflate.findViewById(R.id.iv_con_camera);
        this.ivConCamera = appCompatButton;
        j jVar = i.f11670a;
        appCompatButton.setCompoundDrawablesWithIntrinsicBounds(0, jVar.a(), 0, 0);
        this.ivConCamera.setTextColor(colorStateListA);
        TextViewCompat.setCompoundDrawableTintList(this.ivConCamera, colorStateListA);
        this.ivConCamera.setSelected(true);
        if (!C3593b.C0436b.f29857a.e.u1()) {
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.view_screen_prompt);
            this.viewScreenPrompt = linearLayout;
            linearLayout.setVisibility(0);
            this.viewScreenTextView = (TextView) viewInflate.findViewById(R.id.view_monitor_screen_prompt);
            Switch r42 = (Switch) viewInflate.findViewById(R.id.view_monitor_screen_prompt_switch);
            this.mSwitchScreenPrompt = r42;
            r42.setContentDescription(getResources().getString(R.string.f9r, 3));
            this.mSwitchScreenPrompt.setFocusable(true);
            this.mSwitchScreenPrompt.setChecked(true);
            updateSwitchTrackDrawable(this.mSwitchScreenPrompt.getTrackDrawable());
            this.viewScreenTextView.setText(getResources().getString(R.string.f9r, 3));
            this.mIsScreenPromptEnable = this.mSwitchScreenPrompt.isChecked();
        }
        AppCompatButton appCompatButton2 = (AppCompatButton) viewInflate.findViewById(R.id.iv_con_monitor);
        this.ivConMonitor = appCompatButton2;
        appCompatButton2.setCompoundDrawablesWithIntrinsicBounds(0, jVar.f0(), 0, 0);
        this.ivConMonitor.setTextColor(colorStateListA);
        TextViewCompat.setCompoundDrawableTintList(this.ivConMonitor, colorStateListA);
        this.viewSwitch = (LinearLayout) viewInflate.findViewById(R.id.view_switch_layout);
        Switch r32 = (Switch) viewInflate.findViewById(R.id.view_monitor_remote_switch);
        this.mSwitchRemote = r32;
        r32.setContentDescription(getResources().getString(R.string.fe0));
        this.mSwitchRemote.setFocusable(true);
        this.mSwitchRemote.setChecked(true);
        updateSwitchTrackDrawable(this.mSwitchRemote.getTrackDrawable());
        this.viewSwitch.setVisibility(4);
        this.loadingView = viewInflate.findViewById(R.id.loading);
        miuix.recyclerview.widget.RecyclerView recyclerView = (miuix.recyclerview.widget.RecyclerView) viewInflate.findViewById(R.id.list_recycler);
        recyclerView.setHasFixedSize(true);
        recyclerView.setNestedScrollingEnabled(false);
        addView(viewInflate);
        this.mList = new ArrayList();
        this.adapter = new MyAdapter(getContext(), this.mList, this.mCheckedType);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.addItemDecoration(new CineSpaceItemDecoration(getResources().getDimensionPixelSize(R.dimen.cwd), I.b(getContext())));
        recyclerView.setAdapter(this.adapter);
        this.isCanRemoteControl = this.mSwitchRemote.isChecked();
        this.viewSelect.setVisibility(0);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initListener$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$1(View view) {
        ClickEventListener clickEventListener = this.clickEvent;
        if (clickEventListener != null) {
            clickEventListener.onStartBtnClick(this.mCheckedType, this.isCanRemoteControl, this.mIsScreenPromptEnable, this.isStarted);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$2(View view) {
        this.mCheckedType = 1;
        this.ivConCamera.setSelected(true);
        this.ivConMonitor.setSelected(false);
        this.viewSwitch.setVisibility(4);
        LinearLayout linearLayout = this.viewScreenPrompt;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        this.adapter.setCheckType(this.mCheckedType);
        trackSelectMiShotRole("camera");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3(View view) {
        this.mCheckedType = 0;
        this.ivConMonitor.setSelected(true);
        this.ivConCamera.setSelected(false);
        this.viewSwitch.setVisibility(0);
        LinearLayout linearLayout = this.viewScreenPrompt;
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
        }
        this.adapter.setCheckType(this.mCheckedType);
        trackSelectMiShotRole(a.C0282a.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initListener$4(CompoundButton compoundButton, boolean z4) {
        this.isCanRemoteControl = z4;
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.c("attr_remote", V.c(this.isCanRemoteControl)));
        iVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initListener$5(CompoundButton compoundButton, boolean z4) {
        Z.a.i().m("pref_cinemaster_hibernation_state", z4);
        this.mIsScreenPromptEnable = z4;
    }

    private void toggleLoadingVisible(boolean z4) {
        if (z4) {
            this.loadingView.setVisibility(0);
            this.viewSelect.setVisibility(8);
            this.viewList.setVisibility(8);
            return;
        }
        this.loadingView.setVisibility(8);
        if (this.isStarted) {
            this.viewSelect.setVisibility(8);
            this.viewList.setVisibility(0);
        } else {
            this.viewSelect.setVisibility(0);
            this.viewList.setVisibility(8);
        }
    }

    private static void trackSelectMiShotRole(String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.c("attr_device_role", str));
        iVar.d();
    }

    private void updateSwitchTrackDrawable(Drawable drawable) {
        if (drawable instanceof StateListDrawable) {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            int stateCount = stateListDrawable.getStateCount();
            for (int i10 = 0; i10 < stateCount; i10++) {
                int[] stateSet = stateListDrawable.getStateSet(i10);
                Drawable stateDrawable = stateListDrawable.getStateDrawable(i10);
                if (stateDrawable != null) {
                    int length = stateSet.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            break;
                        }
                        if (stateSet[i11] == 16842912) {
                            stateDrawable.setColorFilter(Y.a.e(o.x(), true));
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
    }

    public int getCheckedType() {
        return this.mCheckedType;
    }

    public String getMonitorNameByIp(String str) {
        for (ItemData itemData : this.mList) {
            if (itemData.ip.equals(str)) {
                return itemData.name;
            }
        }
        return "";
    }

    public boolean getScreenPromptEnable() {
        return this.mIsScreenPromptEnable;
    }

    public void refreshDeviceList(List<ItemData> list) {
        this.tvConnectSubTitle.setText(list.isEmpty() ? this.mCheckedType == 1 ? getResources().getString(R.string.f_1) : getResources().getString(R.string.f_0) : this.mCheckedType == 1 ? getResources().getString(R.string.fe1) : getResources().getString(R.string.fe2));
        this.mList.clear();
        this.mList.addAll(list);
        this.adapter.notifyDataSetChanged();
    }

    public void setDegree(int i10) {
        View view = this.viewRoot;
        if (view != null) {
            view.setRotation(i10);
        }
    }

    public void setIpAddress(String str) {
        this.tvIpAddress.setVisibility(8);
    }

    public void setRootParam(int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = this.viewRoot.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i11;
    }

    public void setStartBntClickEventListener(ClickEventListener clickEventListener) {
        this.clickEvent = clickEventListener;
    }

    public void toggleStarted(boolean z4) {
        this.isStarted = z4;
        this.loadingView.setVisibility(8);
        if (!this.isStarted) {
            this.viewSelect.setVisibility(0);
            this.viewList.setVisibility(8);
            this.btnConnectStart.setText(getResources().getString(R.string.fdw));
            M.i.g(R.color.btn_primary_pressed_dark, this.btnConnectStart);
            Y.e.b(R.drawable.shape_btn_connect_start_un_press, this.btnConnectStart);
            this.btnConnectStart.setTextColor(getResources().getColor(R.color.black, null));
            this.tvConnectTitle.setText(getResources().getString(R.string.fe5));
            this.tvConnectSubTitle.setText(this.mConnectSubTitleText.isEmpty() ? getResources().getString(R.string.fe3) : this.mConnectSubTitleText);
            return;
        }
        this.viewSelect.setVisibility(8);
        this.viewList.setVisibility(0);
        this.btnConnectStart.setText(getResources().getString(R.string.fdx));
        M.i.g(R.color.btn_normal_pressed_dark, this.btnConnectStart);
        this.btnConnectStart.setBackgroundResource(R.drawable.shape_btn_connect_start_press);
        this.btnConnectStart.setTextColor(getResources().getColor(R.color.miuix_appcompat_button_text_color_guide_dark, null));
        if (this.mCheckedType == 1) {
            this.tvConnectTitle.setText(getResources().getString(R.string.fdy));
            this.tvConnectSubTitle.setText(getResources().getString(R.string.f_1));
        } else {
            this.tvConnectTitle.setText(getResources().getString(R.string.fdz));
            this.tvConnectSubTitle.setText(getResources().getString(R.string.f_0));
        }
    }

    public void updateColor() {
        Button button = this.btnConnectStart;
        if (button != null) {
            if (this.isStarted) {
                button.setBackgroundResource(R.drawable.shape_btn_connect_start_press);
            } else {
                Y.e.b(R.drawable.shape_btn_connect_start_un_press, button);
            }
        }
        Switch r02 = this.mSwitchRemote;
        if (r02 != null) {
            updateSwitchTrackDrawable(r02.getTrackDrawable());
        }
        Switch r03 = this.mSwitchScreenPrompt;
        if (r03 != null) {
            updateSwitchTrackDrawable(r03.getTrackDrawable());
        }
        ColorStateList colorStateListA = Y.e.a(getContext().getColor(R.color.white));
        AppCompatButton appCompatButton = this.ivConCamera;
        if (appCompatButton != null) {
            appCompatButton.setTextColor(colorStateListA);
            TextViewCompat.setCompoundDrawableTintList(this.ivConCamera, colorStateListA);
        }
        AppCompatButton appCompatButton2 = this.ivConMonitor;
        if (appCompatButton2 != null) {
            appCompatButton2.setTextColor(colorStateListA);
            TextViewCompat.setCompoundDrawableTintList(this.ivConMonitor, colorStateListA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CinePopupConnectView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CinePopupConnectView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mCheckedType = 1;
        initView();
        initListener();
    }
}
