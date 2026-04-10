package ua;

import A.B2;
import A.P;
import A.b4;
import A3.C0;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRContentView;
import j6.C2802g;
import java.util.Optional;
import miuix.smartaction.SmartAction;
import pa.f;

/* JADX INFO: renamed from: ua.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3413a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0409a f28773a = new C0409a();
    public final OCRContentView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OCRContentView f28774c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionMode f28778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f28779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f28780k;

    /* JADX INFO: renamed from: ua.a$a, reason: collision with other inner class name */
    public class C0409a extends ActionMode.Callback2 {
        public C0409a() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            int itemId = menuItem.getItemId();
            Log.d("OCRContextMenu", P.e(itemId, "onActionItemClicked: item.id=", ", item.title=", (String) Optional.ofNullable(menuItem.getTitle()).map(new C0(27)).orElse("")), new Object[0]);
            C3413a c3413a = C3413a.this;
            if (itemId == 16908319) {
                c3413a.f28774c.c();
                return true;
            }
            if (itemId == 16908321) {
                OCRContentView oCRContentView = c3413a.f28774c;
                Context context = oCRContentView.getContext();
                ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, oCRContentView.b.b()));
                b4.c(context, f.title_item_context_menu_doc4_copy_done, false);
                oCRContentView.a();
                c.a("ocr_copy_click");
                return true;
            }
            if (itemId == 16908341) {
                OCRContentView oCRContentView2 = c3413a.f28774c;
                Context context2 = oCRContentView2.getContext();
                if (context2 instanceof Activity) {
                    C2802g.a((Activity) context2);
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", oCRContentView2.b.b());
                    context2.startActivity(Intent.createChooser(intent, ""));
                }
                oCRContentView2.a();
                c.a("ocr_share_click");
                return true;
            }
            c3413a.f28774c.a();
            int groupId = menuItem.getGroupId();
            if (itemId == c3413a.d) {
                Log.d("OCRContextMenu", "onActionItemClicked: track search", new Object[0]);
                c.a("ocr_search_click");
                return true;
            }
            if (itemId == c3413a.e) {
                Log.d("OCRContextMenu", "onActionItemClicked: track translate", new Object[0]);
                c.a("ocr_translate_click");
                return true;
            }
            if (groupId == c3413a.f28775f) {
                Log.d("OCRContextMenu", "onActionItemClicked: track web link", new Object[0]);
                c.a("ocr_website");
                return true;
            }
            if (groupId == c3413a.f28776g) {
                Log.d("OCRContextMenu", "onActionItemClicked: track email", new Object[0]);
                c.a("ocr_email");
                return true;
            }
            if (groupId != c3413a.f28777h) {
                return true;
            }
            Log.d("OCRContextMenu", "onActionItemClicked: track phone", new Object[0]);
            c.a("ocr_phonenumber");
            return true;
        }

        @Override // android.view.ActionMode.Callback
        @SuppressLint({"AlwaysShowAction"})
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            Log.d("OCRContextMenu", "onCreateActionMode: ", new Object[0]);
            if (C3413a.this.f28780k) {
                Log.d("OCRContextMenu", "onCreateActionMode: mSelectedAll true", new Object[0]);
            } else {
                menu.add(0, R.id.selectAll, 2, R.string.selectAll).setShowAsAction(2);
            }
            menu.add(0, R.id.copy, 3, R.string.copy).setShowAsAction(2);
            menu.add(0, R.id.shareText, menu.size(), f.share);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            Log.d("OCRContextMenu", "onDestroyActionMode: ", new Object[0]);
            C3413a c3413a = C3413a.this;
            c3413a.f28778i = null;
            c3413a.f28780k = false;
        }

        @Override // android.view.ActionMode.Callback2
        public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            Rect rect2 = C3413a.this.f28779j;
            int i10 = rect2.left;
            int i11 = i10 < 0 ? -i10 : 0;
            int i12 = rect2.top;
            int i13 = i12 < 0 ? -i12 : 0;
            rect.set(i10 + i11, i12 + i13, rect2.right + i11, rect2.bottom + i13);
            Log.d("OCRContextMenu", B2.f(rect, "onGetContentRect: outRect="), new Object[0]);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    @SuppressLint({"DiscouragedApi"})
    public C3413a(OCRContentView oCRContentView, OCRContentView oCRContentView2) {
        int identifier;
        int identifier2;
        int identifier3;
        int identifier4;
        int identifier5;
        this.b = oCRContentView;
        this.f28774c = oCRContentView2;
        try {
            Context contextCreatePackageContext = oCRContentView.getContext().createPackageContext("com.miuix.editor", 3);
            identifier = contextCreatePackageContext.getResources().getIdentifier("query", TtmlNode.ATTR_ID, "com.miuix.editor");
            identifier3 = contextCreatePackageContext.getResources().getIdentifier(SmartAction.Feature.TRANSLATE, TtmlNode.ATTR_ID, "com.miuix.editor");
            identifier4 = contextCreatePackageContext.getResources().getIdentifier("miuix_open", TtmlNode.ATTR_ID, "com.miuix.editor");
            identifier5 = contextCreatePackageContext.getResources().getIdentifier("miuix_email", TtmlNode.ATTR_ID, "com.miuix.editor");
            identifier2 = contextCreatePackageContext.getResources().getIdentifier("miuix_dial", TtmlNode.ATTR_ID, "com.miuix.editor");
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("OCRContextMenu", "OCRContextMenu: com.miuix.editor not found", new Object[0]);
            identifier = -1;
            identifier2 = -1;
            identifier3 = -1;
            identifier4 = -1;
            identifier5 = -1;
        }
        this.d = identifier;
        this.e = identifier3;
        this.f28775f = identifier4;
        this.f28776g = identifier5;
        this.f28777h = identifier2;
    }
}
