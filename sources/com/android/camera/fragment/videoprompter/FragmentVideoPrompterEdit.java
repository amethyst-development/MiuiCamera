package com.android.camera.fragment.videoprompter;

import A.P;
import A.S;
import A.V3;
import A.X;
import A.b4;
import E2.m;
import E2.r;
import E2.s;
import E2.u;
import E2.v;
import E2.w;
import E2.x;
import Xb.C1111a;
import Xb.I;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Insets;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.MimeTypeMap;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.PlaybackException;
import com.xiaomi.camera.basic.Global;
import io.reactivex.disposables.CompositeDisposable;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import miuix.appcompat.app.AlertDialog;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentVideoPrompterEdit extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AlertDialog f15037a;
    public AlertDialog b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15038c;
    public boolean d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f15039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f15040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f15041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f15042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v f15043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f15044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w f15045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f15046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f15047n;

    public class a implements View.OnApplyWindowInsetsListener {
        public a() {
        }

        /* JADX DEBUG: Class process forced to load method for inline: F0.j.c(android.view.WindowInsets, int):android.graphics.Insets */
        /* JADX DEBUG: Class process forced to load method for inline: androidx.core.view.u.a():int */
        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public final WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
            FragmentVideoPrompterEdit fragmentVideoPrompterEdit = FragmentVideoPrompterEdit.this;
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) fragmentVideoPrompterEdit.f15044k.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = insets.bottom;
            fragmentVideoPrompterEdit.f15044k.setLayoutParams(layoutParams);
            return windowInsets;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15049a;
        public final boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f15050c;
        public final boolean d;

        public b(String str, boolean z4, boolean z7, boolean z10) {
            this.f15049a = str;
            this.b = z4;
            this.f15050c = z7;
            this.d = z10;
        }
    }

    public FragmentVideoPrompterEdit() {
        w wVar = new w();
        wVar.f2127a = new LinkedList();
        wVar.b = new LinkedList();
        this.f15045l = wVar;
        this.f15046m = new CompositeDisposable();
    }

    public static void Ac(FragmentVideoPrompterEdit fragmentVideoPrompterEdit) {
        LogU.i(fragmentVideoPrompterEdit.TAG, "showExitDialog onClick positive");
        AlertDialog alertDialog = fragmentVideoPrompterEdit.f15037a;
        P.i("pref_video_prompter_edit_exit_dialog_shown_key", (alertDialog == null || alertDialog.g()) ? false : true);
        Td(fragmentVideoPrompterEdit.f15037a);
        fragmentVideoPrompterEdit.getActivity().finish();
    }

    public static /* synthetic */ void Gd(FragmentVideoPrompterEdit fragmentVideoPrompterEdit) {
        LogU.i(fragmentVideoPrompterEdit.TAG, "showExitDialog onClick negative");
        Td(fragmentVideoPrompterEdit.f15037a);
    }

    public static void Td(AlertDialog alertDialog) {
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        alertDialog.dismiss();
    }

    public static /* synthetic */ void Zc(FragmentVideoPrompterEdit fragmentVideoPrompterEdit) {
        LogU.i(fragmentVideoPrompterEdit.TAG, "showTipDialog onClick negative");
        Td(fragmentVideoPrompterEdit.b);
    }

    public static void rf(View view, boolean z4) {
        if (z4 && !view.isClickable()) {
            view.setAlpha(0.8f);
            view.setClickable(true);
        } else {
            if (z4 || !view.isClickable()) {
                return;
            }
            view.setAlpha(0.3f);
            view.setClickable(false);
        }
    }

    public static void ud(FragmentVideoPrompterEdit fragmentVideoPrompterEdit) {
        LogU.i(fragmentVideoPrompterEdit.TAG, "showTipDialog onClick positive");
        AlertDialog alertDialog = fragmentVideoPrompterEdit.b;
        P.i("pref_video_prompter_edit_tip_dialog_shown_key", (alertDialog == null || alertDialog.g()) ? false : true);
        Td(fragmentVideoPrompterEdit.b);
        fragmentVideoPrompterEdit.ke();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b wc(FragmentVideoPrompterEdit fragmentVideoPrompterEdit, Uri uri, Context context) {
        byte b4;
        String strV;
        boolean z4;
        fragmentVideoPrompterEdit.getClass();
        String strSubstring = uri.toString().substring(uri.toString().lastIndexOf(".") + 1);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    if (parcelFileDescriptorOpenFileDescriptor.getStatSize() > 10485760) {
                        b bVar = new b(null, true, false, false);
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return bVar;
                    }
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 99640) {
                        if (iHashCode != 115312) {
                            b4 = (iHashCode == 3088960 && strSubstring.equals("docx")) ? (byte) 0 : (byte) -1;
                        } else if (strSubstring.equals("txt")) {
                            b4 = 2;
                        }
                    } else if (strSubstring.equals("doc")) {
                        b4 = 1;
                    }
                    if (b4 != 0) {
                        if (b4 == 1) {
                            try {
                                strV = x.v(new HWPFDocument(new POIFSFileSystem(fileInputStream)).getText().toString(), ' ');
                            } catch (Exception e) {
                                Log.e("VideoPrompterTextUtil", S.h(e, new StringBuilder("readWordDoc: ")), new Object[0]);
                                strV = null;
                            }
                        } else if (b4 != 2) {
                            strV = null;
                            z4 = true;
                        } else {
                            strV = x.r(fileInputStream);
                        }
                        z4 = false;
                    } else {
                        try {
                            strV = x.v(new XWPFWordExtractor(new XWPFDocument(fileInputStream)).getText(), ' ');
                        } catch (Exception e2) {
                            Log.e("VideoPrompterTextUtil", S.h(e2, new StringBuilder("readWordDocx: ")), new Object[0]);
                            strV = null;
                        }
                        z4 = false;
                    }
                    b bVar2 = new b(strV, false, z4, false);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return bVar2;
                } finally {
                }
            } finally {
            }
        } catch (Exception e4) {
            Log.e(fragmentVideoPrompterEdit.TAG, S.h(e4, new StringBuilder("importFileContent: ")), new Object[0]);
            return new b(null, false, false, true);
        }
    }

    public final void We() {
        ImageView imageView = this.e;
        w wVar = this.f15045l;
        rf(imageView, !((LinkedList) wVar.f2127a).isEmpty());
        rf(this.f15039f, !((LinkedList) wVar.b).isEmpty());
        ImageView imageView2 = this.f15040g;
        EditText editText = this.f15042i;
        boolean z4 = false;
        if (editText != null) {
            Editable text = editText.getText();
            z4 = (text == null || text.toString().trim().length() <= 0 || ((LinkedList) wVar.f2127a).isEmpty()) ? false : true;
        }
        rf(imageView2, z4);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @JacocoForceIgnore
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 237;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e9f;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVideoPrompterEdit";
    }

    public final void ie() {
        if (!this.f15040g.isClickable()) {
            getActivity().finish();
            return;
        }
        if (getActivity() == null) {
            return;
        }
        if (!this.f15038c) {
            getActivity().finish();
            return;
        }
        AlertDialog.a aVar = new AlertDialog.a(getActivity());
        aVar.H(R.string.gvn);
        aVar.d(true);
        aVar.n(R.string.gvm);
        aVar.e(getString(R.string.fge), false);
        aVar.B(R.string.gvv, new m(0, this));
        aVar.s(R.string.gvt, new DialogInterface.OnClickListener() { // from class: E2.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                FragmentVideoPrompterEdit.Gd(this.f2117a);
            }
        });
        this.f15037a = aVar.L();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.edit_exit);
        this.e = (ImageView) view.findViewById(R.id.edit_undo);
        this.f15039f = (ImageView) view.findViewById(R.id.edit_redo);
        this.f15040g = (ImageView) view.findViewById(R.id.edit_done);
        imageView.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f15039f.setOnClickListener(this);
        this.f15040g.setOnClickListener(this);
        if (I.b(getContext())) {
            imageView.setScaleX(-1.0f);
            this.e.setScaleX(-1.0f);
            this.f15039f.setScaleX(-1.0f);
        }
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.import_text_container);
        this.f15044k = frameLayout;
        frameLayout.setOnClickListener(this);
        this.f15044k.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: E2.t
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                FragmentVideoPrompterEdit fragmentVideoPrompterEdit = this.f2124a;
                fragmentVideoPrompterEdit.getClass();
                if (windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom > 0) {
                    view2.setBackground(fragmentVideoPrompterEdit.getContext().getDrawable(R.drawable.bg_video_prompter_import_container_1));
                } else {
                    view2.setBackground(fragmentVideoPrompterEdit.getContext().getDrawable(R.drawable.bg_video_prompter_import_container));
                }
                return windowInsets;
            }
        });
        view.findViewById(R.id.video_prompter_edit_root).setOnApplyWindowInsetsListener(new a());
        this.f15041h = (TextView) view.findViewById(R.id.total);
        EditText editText = (EditText) view.findViewById(R.id.edit_view);
        this.f15042i = editText;
        editText.setFilters(new InputFilter[]{new u(this)});
        String strN = x.n(getActivity(), false);
        if (strN != null) {
            this.f15042i.setText(strN);
        } else {
            this.f15042i.setHint(getString(R.string.gvk).replaceFirst("\n", ""));
        }
        v vVar = new v(this);
        this.f15043j = vVar;
        this.f15042i.addTextChangedListener(vVar);
        sf();
        We();
    }

    public final void ke() {
        String[] strArr = {MimeTypeMap.getSingleton().getMimeTypeFromExtension("doc"), MimeTypeMap.getSingleton().getMimeTypeFromExtension("docx"), MimeTypeMap.getSingleton().getMimeTypeFromExtension("txt")};
        if (getActivity() != null) {
            C1111a.c(getActivity(), strArr, 35894);
        }
    }

    public final void mf(boolean z4) {
        float f10;
        if (z4 && !this.f15044k.isClickable()) {
            this.f15044k.setClickable(true);
            f10 = 0.8f;
        } else {
            if (z4 || !this.f15044k.isClickable()) {
                return;
            }
            this.f15044k.setClickable(false);
            f10 = 0.3f;
        }
        for (int i10 = 0; i10 < this.f15044k.getChildCount(); i10++) {
            this.f15044k.getChildAt(i10).setAlpha(f10);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        w wVar = this.f15045l;
        switch (id2) {
            case R.id.edit_done /* 2131427984 */:
                LogU.i(this.TAG, "onClick: video_prompter_edit_done");
                FragmentActivity activity = getActivity();
                String string = this.f15042i.getText().toString();
                File fileStreamPath = activity.getFileStreamPath("video-prompter-temp.txt");
                if (!fileStreamPath.exists() || fileStreamPath.delete()) {
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = activity.openFileOutput("video-prompter-temp.txt", 0);
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStreamOpenFileOutput));
                            try {
                                bufferedWriter.write(string);
                                bufferedWriter.close();
                                if (fileOutputStreamOpenFileOutput != null) {
                                    fileOutputStreamOpenFileOutput.close();
                                }
                            } finally {
                                try {
                                    break;
                                } catch (Throwable th2) {
                                }
                            }
                        } finally {
                            if (fileOutputStreamOpenFileOutput != null) {
                                try {
                                    break;
                                } catch (Throwable th3) {
                                }
                            }
                        }
                    } catch (IOException e) {
                        b4.c(Global.getApplication(), R.string.gvp, false);
                        Log.e("VideoPrompterTextUtil", X.h(e, new StringBuilder("writeTextContent: ")), new Object[0]);
                    }
                } else {
                    Log.w("VideoPrompterTextUtil", "writeTextContent: ", "write text content failed");
                }
                G4.a.g("prompter_text_edit_save");
                getActivity().finish();
                return;
            case R.id.edit_exit /* 2131427985 */:
                LogU.i(this.TAG, "onClick: video_prompter_edit_exit");
                ie();
                return;
            case R.id.edit_redo /* 2131427991 */:
                this.f15047n = true;
                LogU.i(this.TAG, "onClick: video_prompter_edit_redo");
                EditText editText = this.f15042i;
                E2.a aVar = (E2.a) ((LinkedList) wVar.b).pop();
                ((LinkedList) wVar.f2127a).push(aVar);
                aVar.getClass();
                Editable text = editText.getText();
                boolean z4 = aVar.d;
                int length = aVar.b;
                if (z4) {
                    CharSequence charSequence = aVar.f2105a;
                    text.insert(length, charSequence);
                    length += charSequence.length();
                } else {
                    text.delete(length, aVar.f2106c);
                }
                editText.setSelection(length);
                return;
            case R.id.edit_undo /* 2131427996 */:
                this.f15047n = true;
                LogU.i(this.TAG, "onClick: video_prompter_edit_undo");
                EditText editText2 = this.f15042i;
                E2.a aVar2 = (E2.a) ((LinkedList) wVar.f2127a).pop();
                ((LinkedList) wVar.b).push(aVar2);
                aVar2.getClass();
                Editable text2 = editText2.getText();
                boolean z7 = aVar2.d;
                int length2 = aVar2.b;
                if (z7) {
                    text2.delete(length2, aVar2.f2106c);
                } else {
                    CharSequence charSequence2 = aVar2.f2105a;
                    text2.insert(length2, charSequence2);
                    length2 += charSequence2.length();
                }
                editText2.setSelection(length2);
                return;
            case R.id.import_text_container /* 2131428358 */:
                LogU.i(this.TAG, "onClick: video_prompter_edit_import");
                G4.a.g("import_text");
                if (getActivity() == null) {
                    return;
                }
                if (!this.d) {
                    ke();
                    return;
                }
                AlertDialog.a aVar3 = new AlertDialog.a(getActivity());
                aVar3.H(R.string.gvw);
                aVar3.d(true);
                aVar3.o(getString(R.string.gvu, 10));
                aVar3.e(getString(R.string.fge), false);
                aVar3.B(R.string.gvv, new r(this, 0));
                aVar3.s(R.string.gvt, new s(this, 0));
                this.b = aVar3.L();
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f15042i.removeTextChangedListener(this.f15043j);
        CompositeDisposable compositeDisposable = this.f15046m;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.t1()) {
            V3.b(getActivity().getApplication(), false);
        }
        Td(this.b);
        Td(this.f15037a);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.t1()) {
            V3.b(getActivity().getApplication(), true);
        }
        this.f15038c = Z.a.f().g("pref_video_prompter_edit_exit_dialog_shown_key", true);
        this.d = Z.a.f().g("pref_video_prompter_edit_tip_dialog_shown_key", true);
    }

    public final void sf() {
        CharSequence hint = this.f15042i.getHint();
        Integer numValueOf = Integer.valueOf(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
        if (hint != null) {
            this.f15041h.setText(getString(R.string.gvx, Integer.valueOf(this.f15042i.getHint().length()), numValueOf));
            this.f15041h.setTextColor(getResources().getColor(R.color.video_prompter_text_count_color, null));
            mf(true);
        } else if (this.f15042i.getText() != null) {
            int length = this.f15042i.getText().length();
            this.f15041h.setText(getString(R.string.gvx, Integer.valueOf(length), numValueOf));
            if (length >= 6000) {
                this.f15041h.setTextColor(getResources().getColor(R.color.video_prompter_text_count_alert_color, null));
                mf(false);
            } else {
                this.f15041h.setTextColor(getResources().getColor(R.color.video_prompter_text_count_color, null));
                mf(true);
            }
        }
    }
}
