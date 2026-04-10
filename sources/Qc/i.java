package Qc;

import A.RunnableC0648x2;
import A.W2;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.fragment.top.X;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import io.reactivex.functions.Consumer;
import j6.C2802g;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8063a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Parcelable f8064c;

    public /* synthetic */ i(Object obj, Parcelable parcelable, int i10) {
        this.f8063a = i10;
        this.b = obj;
        this.f8064c = parcelable;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        long cutDuration;
        switch (this.f8063a) {
            case 0:
                double[] dArr = (double[]) obj;
                FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut = (FragmentLiveMasterMusicCut) this.b;
                MusicItem musicItem = (MusicItem) this.f8064c;
                fragmentLiveMasterMusicCut.e = musicItem;
                if (fragmentLiveMasterMusicCut.isAdded()) {
                    fragmentLiveMasterMusicCut.f19213q = 0;
                    long jZc = FragmentLiveMasterMusicCut.Zc();
                    long duration = musicItem.getDuration();
                    fragmentLiveMasterMusicCut.d.f19249k = dArr;
                    if (musicItem.isCut()) {
                        cutDuration = musicItem.getCutDuration();
                        if (cutDuration <= duration || duration >= jZc) {
                            fragmentLiveMasterMusicCut.f19210n.setText(fragmentLiveMasterMusicCut.getString(R.string.fqj, Long.valueOf(jZc / 1000)));
                            fragmentLiveMasterMusicCut.f19209m.setVisibility(8);
                        } else {
                            fragmentLiveMasterMusicCut.f19210n.setText(fragmentLiveMasterMusicCut.getString(R.string.fqp, Long.valueOf(cutDuration / 1000)));
                            fragmentLiveMasterMusicCut.f19209m.setVisibility(0);
                        }
                    } else {
                        if (duration >= jZc) {
                            fragmentLiveMasterMusicCut.f19210n.setText(fragmentLiveMasterMusicCut.getString(R.string.fqj, Long.valueOf(jZc / 1000)));
                            fragmentLiveMasterMusicCut.f19209m.setVisibility(8);
                        } else {
                            fragmentLiveMasterMusicCut.f19210n.setText(fragmentLiveMasterMusicCut.getString(R.string.fqp, Long.valueOf(duration / 1000)));
                            fragmentLiveMasterMusicCut.f19209m.setVisibility(0);
                        }
                        cutDuration = duration;
                    }
                    if (musicItem.isLoop() && cutDuration <= jZc) {
                        fragmentLiveMasterMusicCut.f19209m.post(new RunnableC0648x2(fragmentLiveMasterMusicCut, 9));
                        fragmentLiveMasterMusicCut.f19212p = true;
                        fragmentLiveMasterMusicCut.d.e(duration, jZc);
                        fragmentLiveMasterMusicCut.d.f(true);
                    }
                    fragmentLiveMasterMusicCut.f19208l.setText(Ti.b.d(cutDuration));
                    String name = musicItem.getName();
                    int iA = Oc.a.a(musicItem.getCodeName());
                    if (iA != 0) {
                        name = fragmentLiveMasterMusicCut.getResources().getString(iA);
                    }
                    fragmentLiveMasterMusicCut.f19211o.setText(name);
                    fragmentLiveMasterMusicCut.f19211o.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    fragmentLiveMasterMusicCut.f19211o.setSingleLine();
                    fragmentLiveMasterMusicCut.f19211o.setFocusable(true);
                    fragmentLiveMasterMusicCut.f19211o.setSelected(true);
                    fragmentLiveMasterMusicCut.d.e(duration, jZc);
                    fragmentLiveMasterMusicCut.f19200a = musicItem.getCutStartTime();
                    fragmentLiveMasterMusicCut.d.notifyDataSetChanged();
                }
                fragmentLiveMasterMusicCut.show();
                fragmentLiveMasterMusicCut.f19204h = 0;
                fragmentLiveMasterMusicCut.ud();
                ((FragmentLiveBaseMusic) fragmentLiveMasterMusicCut.f19205i).Td(fragmentLiveMasterMusicCut.e, fragmentLiveMasterMusicCut.f19200a);
                fragmentLiveMasterMusicCut.f19201c.postDelayed(new W2(fragmentLiveMasterMusicCut, 8), 100L);
                break;
            default:
                X x2 = (X) this.b;
                x2.getClass();
                if (((Boolean) obj).booleanValue() || !C2802g.d()) {
                    Log.d("WatermarkTopMenu", "WatermarkTopMenu->startActivity->getDismissLockScreenTask->go to WmSettingFragment", new Object[0]);
                    x2.f14883a.startActivity((Intent) this.f8064c);
                }
                break;
        }
    }
}
