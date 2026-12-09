.class public Lcom/didjdk/adbhelper/RemoteActivity;
.super Lc/c/a/y2;
.source ""


# static fields
.field public static final synthetic V:I


# instance fields
.field public A:Z

.field public B:I

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public E:Z

.field public F:I

.field public G:I

.field public H:Ljava/io/InputStream;

.field public I:Ljava/io/OutputStream;

.field public J:Lc/c/a/y3/j/a;

.field public K:Lc/c/a/r3;

.field public L:Lc/c/a/r3;

.field public M:Ljava/lang/StringBuilder;

.field public N:Z

.field public O:Z

.field public P:Lc/c/a/y3/h;

.field public Q:Landroid/view/SurfaceView;

.field public R:Lcom/didjdk/adbhelper/view/ControlView;

.field public S:Landroid/widget/TextView;

.field public T:Landroid/widget/ProgressBar;

.field public U:Landroid/widget/ImageView;

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/String;

.field public s:I

.field public t:I

.field public u:Ljava/lang/String;

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/c/a/y2;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->A:Z

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->C:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->D:Ljava/lang/String;

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->E:Z

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->N:Z

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->O:Z

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    iget-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->A:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->P:Lc/c/a/y3/h;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lc/c/a/y3/h;->b:Z

    iget-object v0, v0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->K:Lc/c/a/r3;

    invoke-virtual {v0}, Lc/c/a/r3;->d()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->N:Z

    return-void
.end method

.method public onBackPressed()V
    .locals 0

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/RemoteActivity;->x()V

    return-void
.end method

.method public native onCreate(Landroid/os/Bundle;)V
.end method

.method public onResume()V
    .locals 6

    invoke-super {p0}, Lb/m/b/e;->onResume()V

    iget-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->O:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->O:Z

    iget-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->T:Landroid/widget/ProgressBar;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    iget-boolean v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->A:Z

    if-eqz v1, :cond_0

    .line 1
    iget-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    iput-boolean v0, v1, Lcom/didjdk/adbhelper/view/ControlView;->i:Z

    iput-object p0, v1, Lcom/didjdk/adbhelper/view/ControlView;->j:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->T:Landroid/widget/ProgressBar;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->r:Ljava/lang/String;

    const-string v2, "/screencap.png"

    invoke-static {v0, v1, v2}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/tmp/screenshot.png"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lcom/didjdk/adbhelper/RemoteActivity;->q:Ljava/lang/String;

    const-string v4, "shell screencap -p "

    const-string v5, ";"

    invoke-static {v2, v3, v4, v0, v5}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/didjdk/adbhelper/RemoteActivity;->q:Ljava/lang/String;

    const-string v4, "pull "

    const-string v5, " "

    invoke-static {v2, v3, v4, v0, v5}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ";echo "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->D:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v2, p0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    new-instance v2, Lc/c/a/r3;

    invoke-direct {v2, p0}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/didjdk/adbhelper/RemoteActivity;->L:Lc/c/a/r3;

    new-instance v2, Lc/c/a/r3;

    invoke-direct {v2, p0}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/didjdk/adbhelper/RemoteActivity;->K:Lc/c/a/r3;

    new-instance v3, Landroid/os/Handler;

    new-instance v4, Lc/c/a/p1;

    invoke-direct {v4, p0, v1, v0}, Lc/c/a/p1;-><init>(Lcom/didjdk/adbhelper/RemoteActivity;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v3, v4}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v3, v2, Lc/c/a/r3;->j:Landroid/os/Handler;

    iget-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->K:Lc/c/a/r3;

    invoke-virtual {v1, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Lc/c/a/y3/h;

    iget-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->Q:Landroid/view/SurfaceView;

    invoke-direct {v0, p0, v1}, Lc/c/a/y3/h;-><init>(Lcom/didjdk/adbhelper/RemoteActivity;Landroid/view/SurfaceView;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->P:Lc/c/a/y3/h;

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    new-instance v0, Lc/c/a/r3;

    invoke-direct {v0, p0}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->K:Lc/c/a/r3;

    new-instance v1, Landroid/os/Handler;

    new-instance v2, Lc/c/a/u1;

    invoke-direct {v2, p0}, Lc/c/a/u1;-><init>(Lcom/didjdk/adbhelper/RemoteActivity;)V

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v1, v0, Lc/c/a/r3;->j:Landroid/os/Handler;

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->K:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/didjdk/adbhelper/RemoteActivity;->q:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " forward tcp:5005 localabstract:scrcpy;echo "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/didjdk/adbhelper/RemoteActivity;->C:Ljava/lang/String;

    invoke-static {v1, v2, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    invoke-super {p0, p1}, Lb/b/c/j;->onSaveInstanceState(Landroid/os/Bundle;)V

    iget-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->w:Z

    const-string v1, "fullScreen"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    return-void
.end method

.method public onStop()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->O:Z

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/RemoteActivity;->A()V

    invoke-super {p0}, Lb/b/c/j;->onStop()V

    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 1
    iget-boolean p1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->w:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x1706

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_0
    return-void
.end method

.method public final x()V
    .locals 3

    new-instance v0, Lc/c/a/a4/h;

    invoke-direct {v0, p0}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const v1, 0x7f11002c

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    const v1, 0x7f110035

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    const v1, 0x7f1100bf

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v1, v0, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    new-instance v2, Lc/c/a/s1;

    invoke-direct {v2, p0, v0}, Lc/c/a/s1;-><init>(Lcom/didjdk/adbhelper/RemoteActivity;Lc/c/a/a4/h;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1
    iget-object v0, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method public final y(I)V
    .locals 3

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->J:Lc/c/a/y3/j/a;

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->A:Z

    if-nez v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1, v1, v1}, Lc/c/a/y3/j/a;->b(IIII)V

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->J:Lc/c/a/y3/j/a;

    const/4 v2, 0x1

    invoke-virtual {v0, v2, p1, v1, v1}, Lc/c/a/y3/j/a;->b(IIII)V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->A:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->L:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/didjdk/adbhelper/RemoteActivity;->q:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "shell input keyevent "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final z(IILandroid/view/View;)V
    .locals 9

    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getWidth()I

    move-result v0

    iget-object v1, p0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getHeight()I

    move-result v1

    iget-boolean v2, p0, Lcom/didjdk/adbhelper/RemoteActivity;->v:Z

    if-eqz v2, :cond_1

    invoke-virtual {p3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    int-to-float v3, p2

    int-to-float v4, p1

    div-float v5, v3, v4

    int-to-float v6, v1

    int-to-float v7, v0

    div-float v8, v6, v7

    cmpl-float v8, v5, v8

    if-ltz v8, :cond_0

    iput v1, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    div-float/2addr v4, v3

    mul-float v4, v4, v6

    float-to-int v0, v4

    iput v0, v2, Landroid/view/ViewGroup$LayoutParams;->width:I

    goto :goto_0

    :cond_0
    iput v0, v2, Landroid/view/ViewGroup$LayoutParams;->width:I

    mul-float v7, v7, v5

    float-to-int v0, v7

    iput v0, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    :goto_0
    iget-object v0, p0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    iget v1, v2, Landroid/view/ViewGroup$LayoutParams;->width:I

    iget v3, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-virtual {v0, p1, p2, v1, v3}, Lcom/didjdk/adbhelper/view/ControlView;->c(IIII)V

    new-instance p1, Lc/c/a/m1;

    invoke-direct {p1, p3, v2}, Lc/c/a/m1;-><init>(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_1
    iget-object p3, p0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    invoke-virtual {p3, p1, p2, v0, v1}, Lcom/didjdk/adbhelper/view/ControlView;->c(IIII)V

    :goto_1
    return-void
.end method
