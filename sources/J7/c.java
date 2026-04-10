package J7;

import androidx.room.SharedSQLiteStatement;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends SharedSQLiteStatement {
    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM cloudConfigCache WHERE ruleId = ?";
    }
}
