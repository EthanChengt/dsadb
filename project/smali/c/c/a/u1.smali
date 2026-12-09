.class public final synthetic Lc/c/a/u1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/RemoteActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/RemoteActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/u1;->a:Lcom/didjdk/adbhelper/RemoteActivity;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    iget-object v0, p0, Lc/c/a/u1;->a:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 1
    iget-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->C:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v1, 0x0

    if-eqz p1, :cond_2

    .line 2
    iget p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->s:I

    if-gez p1, :cond_1

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getWidth()I

    move-result p1

    iget-object v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->getHeight()I

    move-result v2

    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    const/4 v4, 0x0

    const-string v5, "aspectRatio"

    invoke-virtual {v3, v5, v4}, Landroid/content/Intent;->getFloatExtra(Ljava/lang/String;F)F

    move-result v3

    int-to-float v4, v2

    int-to-float p1, p1

    div-float/2addr v4, p1

    cmpl-float v4, v3, v4

    if-ltz v4, :cond_0

    iput v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->s:I

    goto :goto_0

    :cond_0
    mul-float p1, p1, v3

    float-to-int p1, p1

    iput p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->s:I

    :cond_1
    :goto_0
    const-string p1, "shell CLASSPATH="

    .line 3
    invoke-static {p1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->r:Ljava/lang/String;

    const-string v3, "/scrcpy_server.apk app_process ./ com.genymobile.scrcpy.Server"

    invoke-static {p1, v2, v3}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->K:Lc/c/a/r3;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v0, Lcom/didjdk/adbhelper/RemoteActivity;->q:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " 1.18 INFO "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->s:I

    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->u:Ljava/lang/String;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " 0 -1 true - true true 0 false "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->z:Z

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p1, " - - false"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_2
    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "[server]"

    invoke-virtual {p1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v2, 0x1

    if-eqz p1, :cond_3

    iget-boolean p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->N:Z

    if-nez p1, :cond_3

    iget-boolean p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->O:Z

    if-eqz p1, :cond_3

    iput-boolean v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->N:Z

    .line 4
    new-instance p1, Ljava/lang/Thread;

    new-instance v3, Lc/c/a/p3;

    invoke-direct {v3, v0}, Lc/c/a/p3;-><init>(Lcom/didjdk/adbhelper/RemoteActivity;)V

    invoke-direct {p1, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 5
    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {p1, v1, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_3
    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v3, "videoSize:"

    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v2

    const-string v3, "x"

    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v1

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    iget-object v3, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "consumeRotationChange"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5

    iget v3, v0, Lcom/didjdk/adbhelper/RemoteActivity;->G:I

    if-ne p1, v3, :cond_5

    invoke-virtual {v0}, Lb/b/c/j;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    if-ne p1, v2, :cond_4

    invoke-virtual {v0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    :cond_4
    invoke-virtual {v0}, Lb/b/c/j;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    const/4 v3, 0x2

    if-ne p1, v3, :cond_5

    invoke-virtual {v0, v2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    :cond_5
    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v1, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_6
    return v1
.end method
