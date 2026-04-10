package com.faceunity.toolbox.utils;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.XmlErrorCodes;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J=\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00040\u00072\u0006\u0010\b\u001a\u0002H\u00052\u0006\u0010\t\u001a\u0002H\u0004H\u0007¢\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u001d\u0010\u000f\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012J\u0018\u0010\u000f\u001a\u00020\f2\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014H\u0007J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u001f\u0010\u0018\u001a\u00020\f2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012J\u001a\u0010\u0018\u001a\u00020\f2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0014H\u0007J\u0012\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007¨\u0006\u0019"}, d2 = {"Lcom/faceunity/toolbox/utils/FUVerifyUtils;", "", "()V", "getMapValue", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "K", "map", "", "key", "default", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "isBlank", "", "str", "", "isEmpty", "array", "", "([Ljava/lang/Object;)Z", XmlErrorCodes.LIST, "", "jsonArray", "Lorg/json/JSONArray;", "isNotBlank", "isNotEmpty", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
public final class FUVerifyUtils {
    public static final FUVerifyUtils INSTANCE = new FUVerifyUtils();

    private FUVerifyUtils() {
    }

    public static final <K, V> V getMapValue(Map<K, ? extends V> map, K key, V v2) {
        l.g(map, "map");
        V v10 = map.get(key);
        return v10 != null ? v10 : v2;
    }

    public static final boolean isBlank(CharSequence str) {
        if (str == null) {
            return true;
        }
        String string = str.toString();
        int length = string.length() - 1;
        int i10 = 0;
        boolean z4 = false;
        while (i10 <= length) {
            boolean z7 = string.charAt(!z4 ? i10 : length) <= ' ';
            if (z4) {
                if (!z7) {
                    break;
                }
                length--;
            } else if (z7) {
                i10++;
            } else {
                z4 = true;
            }
        }
        return string.subSequence(i10, length + 1).toString().length() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isEmpty(List<? extends Object> list) {
        l.g(list, "list");
        return list.isEmpty();
    }

    public static final boolean isNotBlank(CharSequence str) {
        if (str == null) {
            return false;
        }
        String string = str.toString();
        int length = string.length() - 1;
        int i10 = 0;
        boolean z4 = false;
        while (i10 <= length) {
            boolean z7 = string.charAt(!z4 ? i10 : length) <= ' ';
            if (z4) {
                if (!z7) {
                    break;
                }
                length--;
            } else if (z7) {
                i10++;
            } else {
                z4 = true;
            }
        }
        return string.subSequence(i10, length + 1).toString().length() > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isNotEmpty(List<? extends Object> list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final boolean isEmpty(Object[] array) {
        l.g(array, "array");
        return array.length == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final boolean isNotEmpty(Object[] array) {
        if (array != null) {
            return !(array.length == 0);
        }
        return false;
    }

    public static final boolean isEmpty(JSONArray jsonArray) {
        return jsonArray == null || jsonArray.length() == 0;
    }

    public static final boolean isNotEmpty(JSONArray jsonArray) {
        return jsonArray != null && jsonArray.length() > 0;
    }
}
