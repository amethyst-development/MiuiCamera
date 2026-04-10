package miuix.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public interface w extends v, Gh.c, Gh.a {
    void Ce(Menu menu);

    boolean K8();

    void Of(View view);

    Context W7();

    View ae(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    ActionBar getActionBar();

    boolean n9();

    void onActionModeFinished(ActionMode actionMode);

    void onActionModeStarted(ActionMode actionMode);

    boolean onCreatePanelMenu(int i10, Menu menu);
}
