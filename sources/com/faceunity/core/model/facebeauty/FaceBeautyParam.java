package com.faceunity.core.model.facebeauty;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R0\u00101\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000402j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0004`4X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R0\u00107\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000402j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0004`4X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R0\u00109\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000402j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0004`4X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00106R0\u0010;\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000402j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0004`4X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u00106R0\u0010=\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000402j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0004`4X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u00106R0\u0010?\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000402j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0004`4X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00106¨\u0006A"}, d2 = {"Lcom/faceunity/core/model/facebeauty/FaceBeautyParam;", "", "()V", "BLUR_INTENSITY", "", "BLUR_TYPE", "BLUR_USE_MASK", "CANTHUS_INTENSITY", "CHANGE_FRAMES", "CHEEK_CIRCLE_INTENSITY", "CHEEK_LONG_INTENSITY", "CHEEK_NARROW_INTENSITY", "CHEEK_NARROW_INTENSITY_V2", "CHEEK_SHORT_INTENSITY", "CHEEK_SMALL_INTENSITY", "CHEEK_SMALL_INTENSITY_V2", "CHEEK_THINNING_INTENSITY", "CHEEK_V_INTENSITY", "CHIN_INTENSITY", "COLOR_INTENSITY", "EYE_BRIGHT_INTENSITY", "EYE_CIRCLE_INTENSITY", "EYE_ENLARGING_INTENSITY", "EYE_ENLARGING_INTENSITY_V2", "EYE_ROTATE_INTENSITY", "EYE_SPACE_INTENSITY", "FACE_SHAPE", "FACE_SHAPE_INTENSITY", "FILTER_INTENSITY", "FILTER_NAME", "FOREHEAD_INTENSITY", "FOREHEAD_INTENSITY_V2", "HEAVY_BLUR", "INTENSITY_CHEEKBONES_INTENSITY", "INTENSITY_LOW_JAW_INTENSITY", "LONG_NOSE_INTENSITY", "MOUTH_INTENSITY", "MOUTH_INTENSITY_V2", "NON_SKIN_BLUR_SCALE", "NOSE_INTENSITY", "NOSE_INTENSITY_V2", "PHILTRUM_INTENSITY", "RED_INTENSITY", "REMOVE_NASOLABIAL_FOLDS_INTENSITY", "REMOVE_POUCH_INTENSITY", "SHARPEN_INTENSITY", "SKIN_DETECT", "SMILE_INTENSITY", "TOOTH_WHITEN_INTENSITY", "cheekNarrowMap", "Ljava/util/HashMap;", "Lcom/faceunity/core/model/facebeauty/FaceBeautyVersionEnum;", "Lkotlin/collections/HashMap;", "getCheekNarrowMap$lib_core_release", "()Ljava/util/HashMap;", "cheekSmallMap", "getCheekSmallMap$lib_core_release", "eyeEnlargingMap", "getEyeEnlargingMap$lib_core_release", "foreheadMap", "getForeheadMap$lib_core_release", "mouthMap", "getMouthMap$lib_core_release", "noseMap", "getNoseMap$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FaceBeautyParam {
    public static final String BLUR_INTENSITY = "blur_level";
    public static final String BLUR_TYPE = "blur_type";
    public static final String BLUR_USE_MASK = "blur_use_mask";
    public static final String CANTHUS_INTENSITY = "intensity_canthus";
    public static final String CHANGE_FRAMES = "change_frames";
    public static final String CHEEK_CIRCLE_INTENSITY = "cheek_circle";
    public static final String CHEEK_LONG_INTENSITY = "cheek_long";
    public static final String CHEEK_NARROW_INTENSITY = "cheek_narrow";
    public static final String CHEEK_NARROW_INTENSITY_V2 = "cheek_narrow_v2";
    public static final String CHEEK_SHORT_INTENSITY = "cheek_short";
    public static final String CHEEK_SMALL_INTENSITY = "cheek_small";
    public static final String CHEEK_SMALL_INTENSITY_V2 = "cheek_small_v2";
    public static final String CHEEK_THINNING_INTENSITY = "cheek_thinning";
    public static final String CHEEK_V_INTENSITY = "cheek_v";
    public static final String CHIN_INTENSITY = "intensity_chin";
    public static final String COLOR_INTENSITY = "color_level";
    public static final String EYE_BRIGHT_INTENSITY = "eye_bright";
    public static final String EYE_CIRCLE_INTENSITY = "intensity_eye_circle";
    public static final String EYE_ENLARGING_INTENSITY = "eye_enlarging";
    public static final String EYE_ENLARGING_INTENSITY_V2 = "eye_enlarging_v2";
    public static final String EYE_ROTATE_INTENSITY = "intensity_eye_rotate";
    public static final String EYE_SPACE_INTENSITY = "intensity_eye_space";
    public static final String FACE_SHAPE = "face_shape";
    public static final String FACE_SHAPE_INTENSITY = "face_shape_level";
    public static final String FILTER_INTENSITY = "filter_level";
    public static final String FILTER_NAME = "filter_name";
    public static final String FOREHEAD_INTENSITY = "intensity_forehead";
    public static final String FOREHEAD_INTENSITY_V2 = "intensity_forehead_v2";
    public static final String HEAVY_BLUR = "heavy_blur";
    public static final FaceBeautyParam INSTANCE;
    public static final String INTENSITY_CHEEKBONES_INTENSITY = "intensity_cheekbones";
    public static final String INTENSITY_LOW_JAW_INTENSITY = "intensity_lower_jaw";
    public static final String LONG_NOSE_INTENSITY = "intensity_long_nose";
    public static final String MOUTH_INTENSITY = "intensity_mouth";
    public static final String MOUTH_INTENSITY_V2 = "intensity_mouth_v2";
    public static final String NON_SKIN_BLUR_SCALE = "nonskin_blur_scale";
    public static final String NOSE_INTENSITY = "intensity_nose";
    public static final String NOSE_INTENSITY_V2 = "intensity_nose_v2";
    public static final String PHILTRUM_INTENSITY = "intensity_philtrum";
    public static final String RED_INTENSITY = "red_level";
    public static final String REMOVE_NASOLABIAL_FOLDS_INTENSITY = "remove_nasolabial_folds_strength";
    public static final String REMOVE_POUCH_INTENSITY = "remove_pouch_strength";
    public static final String SHARPEN_INTENSITY = "sharpen";
    public static final String SKIN_DETECT = "skin_detect";
    public static final String SMILE_INTENSITY = "intensity_smile";
    public static final String TOOTH_WHITEN_INTENSITY = "tooth_whiten";
    private static final HashMap<FaceBeautyVersionEnum, String> cheekNarrowMap;
    private static final HashMap<FaceBeautyVersionEnum, String> cheekSmallMap;
    private static final HashMap<FaceBeautyVersionEnum, String> eyeEnlargingMap;
    private static final HashMap<FaceBeautyVersionEnum, String> foreheadMap;
    private static final HashMap<FaceBeautyVersionEnum, String> mouthMap;
    private static final HashMap<FaceBeautyVersionEnum, String> noseMap;

    static {
        final FaceBeautyParam faceBeautyParam = new FaceBeautyParam();
        INSTANCE = faceBeautyParam;
        cheekNarrowMap = new HashMap<FaceBeautyVersionEnum, String>() { // from class: com.faceunity.core.model.facebeauty.FaceBeautyParam$cheekNarrowMap$1
            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            {
                put(FaceBeautyVersionEnum.VERSION_1, FaceBeautyParam.CHEEK_NARROW_INTENSITY);
                put(FaceBeautyVersionEnum.VERSION_2, FaceBeautyParam.CHEEK_NARROW_INTENSITY_V2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean containsKey(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return super.containsKey((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof String) {
                    return containsValue((String) obj);
                }
                return false;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<FaceBeautyVersionEnum, String>> entrySet() {
                return getEntries();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return get((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                return obj instanceof FaceBeautyVersionEnum ? getOrDefault((FaceBeautyVersionEnum) obj, (String) obj2) : obj2;
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<FaceBeautyVersionEnum> keySet() {
                return getKeys();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return remove((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return containsKey((FaceBeautyVersionEnum) obj);
                }
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String get(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.get((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String getOrDefault(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return (String) super.getOrDefault((Object) faceBeautyVersionEnum, str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String remove(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.remove((Object) faceBeautyVersionEnum);
            }

            public /* bridge */ boolean remove(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return super.remove((Object) faceBeautyVersionEnum, (Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof FaceBeautyVersionEnum) && (obj2 instanceof String)) {
                    return remove((FaceBeautyVersionEnum) obj, (String) obj2);
                }
                return false;
            }
        };
        cheekSmallMap = new HashMap<FaceBeautyVersionEnum, String>() { // from class: com.faceunity.core.model.facebeauty.FaceBeautyParam$cheekSmallMap$1
            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            {
                put(FaceBeautyVersionEnum.VERSION_1, FaceBeautyParam.CHEEK_SMALL_INTENSITY);
                put(FaceBeautyVersionEnum.VERSION_2, FaceBeautyParam.CHEEK_SMALL_INTENSITY_V2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean containsKey(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return super.containsKey((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof String) {
                    return containsValue((String) obj);
                }
                return false;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<FaceBeautyVersionEnum, String>> entrySet() {
                return getEntries();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return get((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                return obj instanceof FaceBeautyVersionEnum ? getOrDefault((FaceBeautyVersionEnum) obj, (String) obj2) : obj2;
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<FaceBeautyVersionEnum> keySet() {
                return getKeys();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return remove((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return containsKey((FaceBeautyVersionEnum) obj);
                }
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String get(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.get((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String getOrDefault(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return (String) super.getOrDefault((Object) faceBeautyVersionEnum, str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String remove(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.remove((Object) faceBeautyVersionEnum);
            }

            public /* bridge */ boolean remove(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return super.remove((Object) faceBeautyVersionEnum, (Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof FaceBeautyVersionEnum) && (obj2 instanceof String)) {
                    return remove((FaceBeautyVersionEnum) obj, (String) obj2);
                }
                return false;
            }
        };
        eyeEnlargingMap = new HashMap<FaceBeautyVersionEnum, String>() { // from class: com.faceunity.core.model.facebeauty.FaceBeautyParam$eyeEnlargingMap$1
            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            {
                put(FaceBeautyVersionEnum.VERSION_1, FaceBeautyParam.EYE_ENLARGING_INTENSITY);
                put(FaceBeautyVersionEnum.VERSION_2, FaceBeautyParam.EYE_ENLARGING_INTENSITY_V2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean containsKey(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return super.containsKey((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof String) {
                    return containsValue((String) obj);
                }
                return false;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<FaceBeautyVersionEnum, String>> entrySet() {
                return getEntries();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return get((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                return obj instanceof FaceBeautyVersionEnum ? getOrDefault((FaceBeautyVersionEnum) obj, (String) obj2) : obj2;
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<FaceBeautyVersionEnum> keySet() {
                return getKeys();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return remove((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return containsKey((FaceBeautyVersionEnum) obj);
                }
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String get(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.get((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String getOrDefault(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return (String) super.getOrDefault((Object) faceBeautyVersionEnum, str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String remove(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.remove((Object) faceBeautyVersionEnum);
            }

            public /* bridge */ boolean remove(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return super.remove((Object) faceBeautyVersionEnum, (Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof FaceBeautyVersionEnum) && (obj2 instanceof String)) {
                    return remove((FaceBeautyVersionEnum) obj, (String) obj2);
                }
                return false;
            }
        };
        foreheadMap = new HashMap<FaceBeautyVersionEnum, String>() { // from class: com.faceunity.core.model.facebeauty.FaceBeautyParam$foreheadMap$1
            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            {
                put(FaceBeautyVersionEnum.VERSION_1, FaceBeautyParam.FOREHEAD_INTENSITY);
                put(FaceBeautyVersionEnum.VERSION_2, FaceBeautyParam.FOREHEAD_INTENSITY_V2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean containsKey(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return super.containsKey((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof String) {
                    return containsValue((String) obj);
                }
                return false;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<FaceBeautyVersionEnum, String>> entrySet() {
                return getEntries();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return get((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                return obj instanceof FaceBeautyVersionEnum ? getOrDefault((FaceBeautyVersionEnum) obj, (String) obj2) : obj2;
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<FaceBeautyVersionEnum> keySet() {
                return getKeys();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return remove((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return containsKey((FaceBeautyVersionEnum) obj);
                }
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String get(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.get((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String getOrDefault(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return (String) super.getOrDefault((Object) faceBeautyVersionEnum, str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String remove(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.remove((Object) faceBeautyVersionEnum);
            }

            public /* bridge */ boolean remove(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return super.remove((Object) faceBeautyVersionEnum, (Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof FaceBeautyVersionEnum) && (obj2 instanceof String)) {
                    return remove((FaceBeautyVersionEnum) obj, (String) obj2);
                }
                return false;
            }
        };
        noseMap = new HashMap<FaceBeautyVersionEnum, String>() { // from class: com.faceunity.core.model.facebeauty.FaceBeautyParam$noseMap$1
            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            {
                put(FaceBeautyVersionEnum.VERSION_1, FaceBeautyParam.NOSE_INTENSITY);
                put(FaceBeautyVersionEnum.VERSION_2, FaceBeautyParam.NOSE_INTENSITY_V2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean containsKey(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return super.containsKey((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof String) {
                    return containsValue((String) obj);
                }
                return false;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<FaceBeautyVersionEnum, String>> entrySet() {
                return getEntries();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return get((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                return obj instanceof FaceBeautyVersionEnum ? getOrDefault((FaceBeautyVersionEnum) obj, (String) obj2) : obj2;
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<FaceBeautyVersionEnum> keySet() {
                return getKeys();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return remove((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return containsKey((FaceBeautyVersionEnum) obj);
                }
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String get(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.get((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String getOrDefault(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return (String) super.getOrDefault((Object) faceBeautyVersionEnum, str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String remove(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.remove((Object) faceBeautyVersionEnum);
            }

            public /* bridge */ boolean remove(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return super.remove((Object) faceBeautyVersionEnum, (Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof FaceBeautyVersionEnum) && (obj2 instanceof String)) {
                    return remove((FaceBeautyVersionEnum) obj, (String) obj2);
                }
                return false;
            }
        };
        mouthMap = new HashMap<FaceBeautyVersionEnum, String>() { // from class: com.faceunity.core.model.facebeauty.FaceBeautyParam$mouthMap$1
            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            {
                put(FaceBeautyVersionEnum.VERSION_1, FaceBeautyParam.MOUTH_INTENSITY);
                put(FaceBeautyVersionEnum.VERSION_2, FaceBeautyParam.MOUTH_INTENSITY_V2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean containsKey(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return super.containsKey((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof String) {
                    return containsValue((String) obj);
                }
                return false;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<FaceBeautyVersionEnum, String>> entrySet() {
                return getEntries();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return get((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            public /* bridge */ Set getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set getKeys() {
                return super.keySet();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                return obj instanceof FaceBeautyVersionEnum ? getOrDefault((FaceBeautyVersionEnum) obj, (String) obj2) : obj2;
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<FaceBeautyVersionEnum> keySet() {
                return getKeys();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return remove((FaceBeautyVersionEnum) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<String> values() {
                return getValues();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof FaceBeautyVersionEnum) {
                    return containsKey((FaceBeautyVersionEnum) obj);
                }
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ boolean containsValue(String str) {
                return super.containsValue((Object) str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String get(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.get((Object) faceBeautyVersionEnum);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String getOrDefault(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return (String) super.getOrDefault((Object) faceBeautyVersionEnum, str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public /* bridge */ String remove(FaceBeautyVersionEnum faceBeautyVersionEnum) {
                return (String) super.remove((Object) faceBeautyVersionEnum);
            }

            public /* bridge */ boolean remove(FaceBeautyVersionEnum faceBeautyVersionEnum, String str) {
                return super.remove((Object) faceBeautyVersionEnum, (Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof FaceBeautyVersionEnum) && (obj2 instanceof String)) {
                    return remove((FaceBeautyVersionEnum) obj, (String) obj2);
                }
                return false;
            }
        };
    }

    private FaceBeautyParam() {
    }

    public final HashMap<FaceBeautyVersionEnum, String> getCheekNarrowMap$lib_core_release() {
        return cheekNarrowMap;
    }

    public final HashMap<FaceBeautyVersionEnum, String> getCheekSmallMap$lib_core_release() {
        return cheekSmallMap;
    }

    public final HashMap<FaceBeautyVersionEnum, String> getEyeEnlargingMap$lib_core_release() {
        return eyeEnlargingMap;
    }

    public final HashMap<FaceBeautyVersionEnum, String> getForeheadMap$lib_core_release() {
        return foreheadMap;
    }

    public final HashMap<FaceBeautyVersionEnum, String> getMouthMap$lib_core_release() {
        return mouthMap;
    }

    public final HashMap<FaceBeautyVersionEnum, String> getNoseMap$lib_core_release() {
        return noseMap;
    }
}
