package miuix.preference.flexible;

import A.C0644w3;
import K2.j;
import android.util.SparseArray;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public class PreferenceMarkLevel {
    private static final int LEVEL_LARGE_FULL_MULTI = 22000;
    private static final int LEVEL_LARGE_FULL_SINGLE = 21000;
    public static final int LEVEL_LARGE_FULL_TITLE_MULTI = 22001;
    public static final int LEVEL_LARGE_FULL_TITLE_MULTI_TEXT = 22002;
    public static final int LEVEL_LARGE_FULL_TITLE_SINGLE = 21001;
    public static final int LEVEL_LARGE_FULL_TITLE_SINGLE_TEXT = 21002;
    private static final int LEVEL_LARGE_FULL_VISIBLE = 20000;
    public static final int LEVEL_LARGE_ONLY_SUMMARY = 20002;
    public static final int LEVEL_LARGE_ONLY_TITLE = 20001;
    public static final int LEVEL_LARGE_SUMMARY_WIDGET_TEXT = 21005;
    public static final int LEVEL_LARGE_TITLE_MULTI_WIDGET_TEXT = 21004;
    public static final int LEVEL_LARGE_TITLE_SINGLE_WIDGET_TEXT = 21003;
    public static final int LEVEL_NORMAL_FULL_VISIBLE = 10000;
    public static final int LEVEL_NORMAL_ONLY_SUMMARY = 10002;
    public static final int LEVEL_NORMAL_ONLY_TITLE = 10001;
    private static final Map<Integer, SparseArray<HyperCellLayout.a>> MAP_LEVEL_PARAMS;
    protected static final int NOT_SET = Integer.MAX_VALUE;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_FULL_TITLE_MULTI;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_FULL_TITLE_MULTI_TEXT;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_FULL_TITLE_SINGLE;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_FULL_TITLE_SINGLE_TEXT;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_ONLY_SUMMARY;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_ONLY_TITLE;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_SUMMARY_WIDGET_TEXT;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_TITLE_MULTI_WIDGET_TEXT;
    public static final SparseArray<HyperCellLayout.a> PARAMS_LARGE_TITLE_SINGLE_WIDGET_TEXT;
    public static final SparseArray<HyperCellLayout.a> PARAMS_NORMAL_FULL_VISIBLE;
    public static final SparseArray<HyperCellLayout.a> PARAMS_NORMAL_ONLY_SUMMARY;
    public static final SparseArray<HyperCellLayout.a> PARAMS_NORMAL_ONLY_TITLE;

    static {
        SparseArray<HyperCellLayout.a> sparseArray = new SparseArray<>();
        PARAMS_NORMAL_FULL_VISIBLE = sparseArray;
        int i10 = Mh.a.view_auxiliary;
        sparseArray.put(i10, generateLayoutParams(1, 0.0f, 0.0f, 0, 0));
        int i11 = Mh.a.area_head;
        sparseArray.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 17, 1, 0, 0, 16, 0));
        int i12 = Mh.a.area_title;
        sparseArray.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 14, 0, 0));
        int i13 = Mh.a.area_content;
        sparseArray.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 14));
        int i14 = Mh.a.area_end;
        sparseArray.put(i14, generateLayoutParams(1, 0.0f, 0.0f, 17, 4, 8, 0, 0, 0));
        int i15 = Mh.a.area_end2;
        SparseArray<HyperCellLayout.a> sparseArrayG = C0644w3.g(sparseArray, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_NORMAL_ONLY_TITLE = sparseArrayG;
        sparseArrayG.put(i10, generateLayoutParams(1, 0.0f, 0.0f, 0, 0));
        sparseArrayG.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 17, 1, 0, 0, 16, 0));
        sparseArrayG.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 14, 0, 14));
        sparseArrayG.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 0));
        sparseArrayG.put(i14, generateLayoutParams(1, 0.0f, 0.0f, 17, 4, 8, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG2 = C0644w3.g(sparseArrayG, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_NORMAL_ONLY_SUMMARY = sparseArrayG2;
        sparseArrayG2.put(i10, generateLayoutParams(1, 0.0f, 0.0f, 0, 0));
        sparseArrayG2.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 17, 1, 0, 0, 16, 0));
        sparseArrayG2.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 0, 0, 0));
        sparseArrayG2.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 14, 0, 14));
        sparseArrayG2.put(i14, generateLayoutParams(1, 0.0f, 0.0f, 17, 4, 8, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG3 = C0644w3.g(sparseArrayG2, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_LARGE_FULL_TITLE_SINGLE = sparseArrayG3;
        sparseArrayG3.put(i10, generateLayoutParams(2, 0.0f, 1.0f, 0, 0));
        sparseArrayG3.put(i11, generateLayoutParams(3, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG3.put(i12, generateLayoutParams(3, 0.0f, 0.0f, 16, 2, 0, 14, 0, 10));
        sparseArrayG3.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 14));
        sparseArrayG3.put(i14, generateLayoutParams(1, 0.0f, 0.0f, 16, 4, 10, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG4 = C0644w3.g(sparseArrayG3, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_LARGE_FULL_TITLE_MULTI = sparseArrayG4;
        sparseArrayG4.put(i10, generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG4.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG4.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 14, 0, 10));
        sparseArrayG4.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 14));
        sparseArrayG4.put(i14, generateLayoutParams(1, 0.0f, 0.0f, 16, 4, 10, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG5 = C0644w3.g(sparseArrayG4, i15, generateLayoutParams(1, 0.0f, 0.0f, 16, 5, 8, 0, 0, 0));
        PARAMS_LARGE_ONLY_TITLE = sparseArrayG5;
        sparseArrayG5.put(i10, generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG5.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG5.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 14, 0, 14));
        sparseArrayG5.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 0));
        sparseArrayG5.put(i14, generateLayoutParams(1, 0.0f, 0.0f, 16, 4, 10, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG6 = C0644w3.g(sparseArrayG5, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_LARGE_ONLY_SUMMARY = sparseArrayG6;
        sparseArrayG6.put(i10, generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG6.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG6.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 0, 0, 0));
        sparseArrayG6.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 14, 0, 14));
        sparseArrayG6.put(i14, generateLayoutParams(1, 0.0f, 0.0f, 16, 4, 10, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG7 = C0644w3.g(sparseArrayG6, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_LARGE_FULL_TITLE_SINGLE_TEXT = sparseArrayG7;
        sparseArrayG7.put(i10, generateLayoutParams(2, 0.0f, 1.0f, 0, 0));
        sparseArrayG7.put(i11, generateLayoutParams(3, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG7.put(i12, generateLayoutParams(3, 0.0f, 0.0f, 16, 2, 0, 14, 0, 4));
        sparseArrayG7.put(i14, generateLayoutParams(2, 0.0f, 1.0f, 0, 3, 0, 0, 0, 0));
        sparseArrayG7.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 4, 0, 14));
        SparseArray<HyperCellLayout.a> sparseArrayG8 = C0644w3.g(sparseArrayG7, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 10, 0, 0, 0));
        PARAMS_LARGE_FULL_TITLE_MULTI_TEXT = sparseArrayG8;
        sparseArrayG8.put(i10, generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG8.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG8.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 14, 0, 4));
        sparseArrayG8.put(i14, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 0));
        sparseArrayG8.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 4, 0, 14));
        SparseArray<HyperCellLayout.a> sparseArrayG9 = C0644w3.g(sparseArrayG8, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 10, 0, 0, 0));
        PARAMS_LARGE_TITLE_SINGLE_WIDGET_TEXT = sparseArrayG9;
        sparseArrayG9.put(i10, generateLayoutParams(2, 0.0f, 1.0f, 0, 0));
        sparseArrayG9.put(i11, generateLayoutParams(3, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG9.put(i12, generateLayoutParams(3, 0.0f, 0.0f, 16, 2, 0, 14, 0, 4));
        sparseArrayG9.put(i14, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 14));
        sparseArrayG9.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG10 = C0644w3.g(sparseArrayG9, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_LARGE_TITLE_MULTI_WIDGET_TEXT = sparseArrayG10;
        sparseArrayG10.put(i10, generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG10.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG10.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 14, 0, 4));
        sparseArrayG10.put(i14, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 0, 0, 14));
        sparseArrayG10.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 0));
        SparseArray<HyperCellLayout.a> sparseArrayG11 = C0644w3.g(sparseArrayG10, i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        PARAMS_LARGE_SUMMARY_WIDGET_TEXT = sparseArrayG11;
        sparseArrayG11.put(i10, generateLayoutParams(1, 0.0f, 1.0f, 0, 0));
        sparseArrayG11.put(i11, generateLayoutParams(1, 0.0f, 0.0f, 16, 1, 0, 0, 16, 0));
        sparseArrayG11.put(i12, generateLayoutParams(2, 0.0f, 1.0f, 16, 2, 0, 0, 0, 0));
        sparseArrayG11.put(i14, generateLayoutParams(2, 0.0f, 0.0f, 0, 3, 0, 14, 0, 4));
        sparseArrayG11.put(i13, generateLayoutParams(2, 0.0f, 0.0f, 0, 4, 0, 0, 0, 14));
        sparseArrayG11.put(i15, generateLayoutParams(1, 0.0f, 0.0f, 17, 5, 8, 0, 0, 0));
        HashMap map = new HashMap();
        MAP_LEVEL_PARAMS = map;
        map.put(10000, sparseArray);
        map.put(10001, sparseArrayG);
        map.put(10002, sparseArrayG2);
        map.put(Integer.valueOf(LEVEL_LARGE_FULL_TITLE_SINGLE), sparseArrayG3);
        map.put(Integer.valueOf(LEVEL_LARGE_FULL_TITLE_MULTI), sparseArrayG4);
        map.put(20001, sparseArrayG5);
        map.put(20002, sparseArrayG6);
        map.put(Integer.valueOf(LEVEL_LARGE_FULL_TITLE_SINGLE_TEXT), sparseArrayG7);
        map.put(Integer.valueOf(LEVEL_LARGE_FULL_TITLE_MULTI_TEXT), sparseArrayG8);
        map.put(Integer.valueOf(LEVEL_LARGE_TITLE_SINGLE_WIDGET_TEXT), sparseArrayG9);
        map.put(Integer.valueOf(LEVEL_LARGE_TITLE_MULTI_WIDGET_TEXT), sparseArrayG10);
        map.put(Integer.valueOf(LEVEL_LARGE_SUMMARY_WIDGET_TEXT), sparseArrayG11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HyperCellLayout.a generateLayoutParams(int i10, float f10, float f11, int i11, int i12, int i13, int i14, int i15, int i16) {
        HyperCellLayout.a aVar = new HyperCellLayout.a(0, 0);
        aVar.f25665a = i10;
        aVar.b = f10;
        aVar.f25666c = f11;
        aVar.d = i11;
        aVar.e = i12;
        aVar.setMarginStart(i13);
        aVar.setMarginEnd(i15);
        ((ViewGroup.MarginLayoutParams) aVar).topMargin = i14;
        ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = i16;
        return aVar;
    }

    public static SparseArray<HyperCellLayout.a> getLevelParams(int i10) {
        Map<Integer, SparseArray<HyperCellLayout.a>> map = MAP_LEVEL_PARAMS;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(j.g(i10, "The current level = ", " does not exist, please check whether it has been registered"));
    }

    public static void registerLevelParams(int i10, SparseArray<HyperCellLayout.a> sparseArray) {
        Map<Integer, SparseArray<HyperCellLayout.a>> map = MAP_LEVEL_PARAMS;
        if (map.containsKey(Integer.valueOf(i10))) {
            throw new IllegalArgumentException(j.g(i10, "Template level '", "' has been registered! Please do not register repeatedly."));
        }
        map.put(Integer.valueOf(i10), sparseArray);
    }

    public static HyperCellLayout.a generateLayoutParams(int i10, float f10, float f11, int i11, int i12) {
        return generateLayoutParams(i10, f10, f11, i11, i12, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
}
