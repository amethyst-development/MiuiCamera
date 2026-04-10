package Qi;

import A.O;
import android.content.res.Configuration;
import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    static {
        O.f(983040, 983041, 983042, 983043, 983044);
        O.f(983045, 983046, 983047, 983048, 983049);
        O.f(983050, 983051, 983052, 983053, 983054);
        O.f(983055, 983056, 983057, 983058, 983059);
        O.f(983060, 983061, 983062, 983063, 983064);
        O.f(983065, 983066, 983067, 983068, 983069);
        O.f(983070, 983099, 983071, 983072, 983073);
        O.f(983074, 983075, 983076, 983077, 983078);
        O.f(983079, 983080, 983081, 983082, 983083);
        O.f(983084, 983085, 983086, 983144, 983145);
        O.f(983146, 983147, 983148, 983149, 983150);
        O.f(983151, 983152, 983153, 983154, 983155);
        O.f(983156, 983157, 983158, 983159, 983160);
        O.f(983161, 983162, 983163, 983164, 983165);
        O.f(983166, 983167, 983168, 983169, 983170);
        O.f(983171, 983172, 983173, 983174, 983175);
        O.f(983176, 983177, 983178, 983179, 983180);
        O.f(983181, 983182, 983183, 983184, 983185);
        O.f(983186, 983189, 983190, 983087, 983088);
        O.f(983089, 983090, 983091, 983092, 983093);
        O.f(983094, 983095, 983096, 983097, 983098);
        O.f(983100, 983101, 983102, 983103, 983104);
        O.f(983105, 983106, 983107, 983108, 983109);
        O.f(983110, 983111, 983112, 983187, 983188);
        O.f(983113, 983114, 983115, 983116, 983117);
        O.f(983118, 983119, 983120, 983121, 983122);
        O.f(983123, 983124, 983125, 983126, 983127);
        O.f(983128, 983129, 983130, 983131, 983132);
        O.f(983133, 983134, 983135, 983136, 983137);
        O.f(983138, 983139, 983140, 983141, 983142);
        O.f(983143, 983191, 983192, 983193, 983194);
        O.f(983196, 983197, 983198, 983199, 983200);
        String.valueOf(Character.toChars(983201));
        String.valueOf(Character.toChars(983202));
        String.valueOf(Character.toChars(983203));
    }

    public static int a(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31 && configuration.fontWeightAdjustment > 0) {
            return configuration.fontWeightAdjustment;
        }
        String string = configuration.toString();
        int iIndexOf = string.indexOf("key_var_font_scale=");
        if (iIndexOf == -1) {
            return 50;
        }
        try {
            int i10 = iIndexOf + 19;
            int iIndexOf2 = string.indexOf("}", i10);
            if (iIndexOf2 == -1) {
                return 50;
            }
            return Integer.parseInt(string.substring(i10, iIndexOf2));
        } catch (Exception unused) {
            return 50;
        }
    }
}
