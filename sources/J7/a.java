package J7;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Dao
public interface a {
    @Query("SELECT * FROM cloudConfigCache WHERE moduleKey = :moduleKey")
    ArrayList a(String str);

    @Query("SELECT * FROM cloudConfigCache")
    ArrayList b();

    @Insert(onConflict = 1)
    List<Long> c(I7.a... aVarArr);

    @Query("DELETE FROM cloudConfigCache WHERE moduleKey = :moduleKey")
    void d(String str);

    @Query("DELETE FROM cloudConfigCache WHERE ruleId = :ruleId")
    void delete(String str);
}
