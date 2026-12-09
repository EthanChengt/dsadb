package b.b.h.i;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import b.b.h.i.e;
import b.b.h.i.m;

/* loaded from: classes.dex */
public class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* renamed from: b, reason: collision with root package name */
    public g f430b;

    /* renamed from: c, reason: collision with root package name */
    public b.b.c.i f431c;
    public e d;

    public h(g gVar) {
        this.f430b = gVar;
    }

    @Override // b.b.h.i.m.a
    public void a(g gVar, boolean z) {
        b.b.c.i iVar;
        if ((z || gVar == this.f430b) && (iVar = this.f431c) != null) {
            iVar.dismiss();
        }
    }

    @Override // b.b.h.i.m.a
    public boolean b(g gVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f430b.r(((e.a) this.d.b()).getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        e eVar = this.d;
        g gVar = this.f430b;
        m.a aVar = eVar.f;
        if (aVar != null) {
            aVar.a(gVar, true);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f431c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f431c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f430b.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f430b.performShortcut(i, keyEvent, 0);
    }
}
