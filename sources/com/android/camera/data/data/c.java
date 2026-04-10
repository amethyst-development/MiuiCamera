package com.android.camera.data.data;

import A.N2;
import P5.C0996g;
import W9.a;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.math.MathUtils;
import com.android.camera.log.Log;
import com.android.camera.log.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private static final String DATA_MESSAGE = "mode %1$d, invalid value %2$s for %3$s, items = %4$s";
    public static final int SELECT_RESULT_MAX = 2;
    public static final int SELECT_RESULT_MIN = 3;
    public static final int SELECT_RESULT_NOT_SUPPORTED = 1;
    public static final int SELECT_RESULT_OK = 0;
    public static final String VALUE_OFF = "OFF";
    public static final String VALUE_ON = "ON";
    public static final String VALUE_SELECT_ADD = "ADD";
    public static final String VALUE_SELECT_DEFAULT = "DEFAULT";
    public static final String VALUE_SELECT_DIVIDE = "DIVIDE";
    public static final String VALUE_SELECT_DOWN = "DOWN";
    public static final String VALUE_SELECT_MAX = "MAX";
    public static final String VALUE_SELECT_MIN = "MIN";
    public static final String VALUE_SELECT_MULTIPLY = "MULTIPLY";
    public static final String VALUE_SELECT_SUB = "SUB";
    public static final String VALUE_SELECT_UP = "UP";
    protected volatile List<d> mItems;
    protected T9.a mParentDataItem;
    public final String TAG = getTag();
    protected final String FUNC_NAME_REINIT = "::reInit";
    public boolean mIsDisplayStringFromResourceId = true;
    public boolean mIsKeepValueWhenDisabled = false;
    protected int mCurrentMode = 160;
    protected C0996g mCapabilities = null;

    public <D extends T9.a> c(D d) {
        this.mParentDataItem = d;
    }

    public static final String getKey4ExternalScreen(String str) {
        return androidx.concurrent.futures.a.g(str, "_ext_screen");
    }

    public static final String removeExternalScreen(String str) {
        int iIndexOf = str.indexOf("_ext_screen");
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    public boolean autoFillDefaultValueIfNotFound() {
        return true;
    }

    public boolean checkValueValid(int i10, String str) {
        return true;
    }

    public void copyList(List<d> list, List<d> list2) {
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        list2.clear();
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            list2.add(it.next());
        }
    }

    public boolean disableUpdate() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<String> filterSupprotedItems(List<d> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            return null;
        }
        for (d dVar : list) {
            dVar.f12807s = true;
            Iterator<String> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    String next = it.next();
                    if (dVar.f12804p.equals(next)) {
                        arrayList.add(next);
                        dVar.f12807s = false;
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    public int findIndexOfValue(String str) {
        List<d> items = getItems();
        if (items == null) {
            return -1;
        }
        for (int i10 = 0; i10 < items.size(); i10++) {
            if (str.equals(items.get(i10).f12804p)) {
                return i10;
            }
        }
        return -1;
    }

    public String formatFloatToString(float f10) {
        return f10 < 0.0f ? String.format(Locale.ENGLISH, "-%.1f", Float.valueOf(Math.abs(f10))) : String.format(Locale.ENGLISH, "%.1f", Float.valueOf(Math.abs(f10)));
    }

    public d getComponentDataItem(int i10, String str) {
        List<d> items = getItems();
        if (items.isEmpty()) {
            Log.e(this.TAG, "Cloud List is empty!", new Object[0]);
            return null;
        }
        for (d dVar : items) {
            if (dVar.f12804p.equals(str)) {
                return dVar;
            }
        }
        String str2 = String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), str, getKey(i10), Arrays.toString(items.toArray()));
        Log.e(this.TAG, str2, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str2);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getComponentNextValue(int i10, boolean z4) {
        return getComponentNextValue(this.mItems, i10, z4);
    }

    public String getComponentValue(int i10) {
        String defaultValue = getDefaultValue(i10);
        String strL = this.mParentDataItem.l(getKey(i10), defaultValue);
        if (strL == null || strL.equals(defaultValue) || checkValueValid(i10, strL)) {
            return strL;
        }
        Log.e(this.TAG, "reset invalid value ".concat(strL), new Object[0]);
        resetComponentValue(i10);
        return this.mParentDataItem.l(getKey(i10), defaultValue);
    }

    public Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        str.getClass();
        return !str.equals(VALUE_SELECT_DEFAULT) ? new Pair<>(1, str) : new Pair<>(0, getDefaultValue(i10));
    }

    @StringRes
    public int getContentDescriptionString() {
        return 0;
    }

    public int getCurrentMode() {
        return this.mCurrentMode;
    }

    @NonNull
    public abstract String getDefaultValue(int i10);

    @StringRes
    public int getDefaultValueDisplayString(int i10) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @StringRes
    public int getDisableReasonString() {
        return 0;
    }

    public String getDisplayComponentValue(int i10) {
        return getComponentValue(i10);
    }

    @StringRes
    public abstract int getDisplayTitleString();

    public abstract List<d> getItems();

    public abstract String getKey(int i10);

    public String getPersistValue(int i10) {
        return getComponentValue(i10);
    }

    public String getPreferComponentValue(int i10) {
        return getComponentValue(i10);
    }

    public String getRangeUpperInView() {
        return null;
    }

    @DrawableRes
    public int getSelectedTopMenuDrawable(int i10) {
        String componentValue = getComponentValue(i10);
        List<d> items = getItems();
        if (items == null || items.size() <= 0) {
            return -1;
        }
        for (d dVar : items) {
            if (dVar.f12804p.equals(componentValue)) {
                return dVar.f12795g;
            }
        }
        String str = String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), componentValue, getKey(i10), Arrays.toString(items.toArray()));
        Log.e(this.TAG, str, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str);
        }
        return -1;
    }

    public abstract String getTag();

    @StringRes
    public int getValueContentDescription(int i10) {
        String componentValue = getComponentValue(i10);
        List<d> items = getItems();
        if (items.isEmpty()) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
            return -1;
        }
        for (d dVar : items) {
            if (dVar.f12804p.equals(componentValue)) {
                return dVar.f12801m;
            }
        }
        String str = String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), componentValue, getKey(i10), Arrays.toString(items.toArray()));
        Log.e(this.TAG, str, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str);
        }
        return -1;
    }

    public String getValueContentDescriptionStr(int i10) {
        String componentValue = getComponentValue(i10);
        List<d> items = getItems();
        if (items == null || items.isEmpty()) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
            return "null";
        }
        for (d dVar : items) {
            if (dVar.f12804p.equals(componentValue)) {
                return dVar.f12810v;
            }
        }
        String str = String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), componentValue, getKey(i10), Arrays.toString(items.toArray()));
        Log.e(this.TAG, str, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str);
        }
        return "null";
    }

    @StringRes
    public int getValueDisplaySecondString(int i10) {
        String componentValue = getComponentValue(i10);
        List<d> items = getItems();
        if (items == null || items.isEmpty()) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
            return -1;
        }
        for (d dVar : items) {
            if (dVar.f12804p.equals(componentValue)) {
                return dVar.f12800l;
            }
        }
        String str = String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), componentValue, getKey(i10), Arrays.toString(items.toArray()));
        Log.e(this.TAG, str, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str);
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @StringRes
    public int getValueDisplayString(int i10) {
        return getValueDisplayString(i10, getComponentValue(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getValueDisplayStringNotFromResource(int i10) {
        return getValueDisplayStringNotFromResource(i10, getComponentValue(i10));
    }

    @DrawableRes
    public int getValueSelectedDrawable(int i10) {
        String componentValue = getComponentValue(i10);
        List<d> items = getItems();
        if (items == null || items.size() <= 0) {
            return -1;
        }
        for (d dVar : items) {
            if (dVar.f12804p.equals(componentValue)) {
                return dVar.f12794f;
            }
        }
        String str = String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), componentValue, getKey(i10), Arrays.toString(items.toArray()));
        Log.e(this.TAG, str, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str);
        }
        return -1;
    }

    @DrawableRes
    public int getValueSelectedShadowDrawable(int i10) {
        return -1;
    }

    public boolean isContain(String str, List<d> list, boolean z4) {
        if (list != null && !list.isEmpty()) {
            for (d dVar : list) {
                if (TextUtils.equals(str, dVar.f12804p) && (!z4 || !dVar.f12807s)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return this.mItems == null || this.mItems.isEmpty();
    }

    public boolean isModified(int i10) {
        return !getComponentValue(i10).equals(getDefaultValue(i10));
    }

    public boolean isShowText() {
        return true;
    }

    public boolean isSupportMode(int i10) {
        return true;
    }

    public boolean isSwitchOn(int i10) {
        return false;
    }

    public boolean onAgentOperation(int i10, String str) {
        Log.d(getTag(), N2.g("onAgentOperation ", str), new Object[0]);
        return false;
    }

    public void onClear() {
    }

    public void removeRetainPreference(int i10, a.InterfaceC0129a interfaceC0129a) {
        ((T9.a) interfaceC0129a).r(getKey(i10));
    }

    public void reset(int i10) {
        setComponentValue(i10, getDefaultValue(i10));
    }

    public void resetComponentValue(int i10) {
    }

    public void setComponentValue(int i10, String str) {
        if (this.mParentDataItem.isTransient()) {
            this.mParentDataItem.q(getKey(i10), str);
            return;
        }
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.q(getKey(i10), str);
        aVar.b();
    }

    public int supprotedItemsSize(List<d> list) {
        int i10 = 0;
        if (list != null && list.size() != 0) {
            Iterator<d> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().f12807s) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public void toSwitch(int i10, boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String getComponentNextValue(List<d> list, int i10, boolean z4) {
        return getComponentNextValue(list, getComponentValue(i10), i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String getDisableReasonString(Context context) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @StringRes
    public int getValueDisplayString(int i10, String str) {
        List<d> items = getItems();
        if (items == null || items.isEmpty()) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
            return -1;
        }
        for (d dVar : items) {
            if (dVar.f12804p.equals(str)) {
                return dVar.f12799k;
            }
        }
        String str2 = String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), str, getKey(i10), Arrays.toString(items.toArray()));
        Log.e(this.TAG, str2, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str2);
        }
        return -1;
    }

    public String getValueDisplayStringNotFromResource(int i10, String str) {
        List<d> items = getItems();
        if (items == null) {
            Log.e(this.TAG, "getValueDisplayStringNotFromResource: null items", new Object[0]);
            return null;
        }
        for (d dVar : items) {
            if (dVar != null && dVar.f12804p.equals(str)) {
                return dVar.f12802n;
            }
        }
        Log.e(this.TAG, String.format(Locale.ENGLISH, DATA_MESSAGE, Integer.valueOf(i10), str, getKey(i10), Arrays.toString(items.toArray())), new Object[0]);
        return null;
    }

    public String getComponentNextValue(List<d> list, String str, int i10, boolean z4) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str2 = list.get(i11).f12804p;
            int iClamp = MathUtils.clamp(z4 ? i11 + 1 : i11 - 1, 0, list.size() - 1);
            if (str2.equals(str)) {
                return list.get(iClamp).f12804p;
            }
        }
        return null;
    }

    public List<String> filterSupprotedItems(List<d> list, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str);
        }
        return filterSupprotedItems(list, arrayList);
    }
}
