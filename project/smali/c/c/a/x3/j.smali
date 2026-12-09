.class public final synthetic Lc/c/a/x3/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lc/c/a/x3/f0;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/f0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/j;->a:Lc/c/a/x3/f0;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/j;->a:Lc/c/a/x3/f0;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, v0, Lc/c/a/x3/f0;->h0:Z

    const-string v2, ""

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_0

    iput-boolean v4, v0, Lc/c/a/x3/f0;->h0:Z

    iput-boolean v3, v0, Lc/c/a/x3/f0;->f0:Z

    iget-object p1, v0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    invoke-virtual {p1, v2}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lc/c/a/x3/f;

    invoke-direct {v1, v0}, Lc/c/a/x3/f;-><init>(Lc/c/a/x3/f0;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto/16 :goto_3

    :cond_0
    iget-boolean v1, v0, Lc/c/a/x3/f0;->f0:Z

    if-eqz v1, :cond_2

    iget-boolean p1, v0, Lc/c/a/x3/f0;->g0:Z

    if-eqz p1, :cond_1

    iget-object p1, v0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    iget-object v1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/widget/EditText;->append(Ljava/lang/CharSequence;)V

    iget-object p1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v4, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_1
    iget-boolean p1, v0, Lc/c/a/x3/f0;->g0:Z

    if-nez p1, :cond_8

    iget-object p1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    array-length v5, p1

    sub-int/2addr v5, v3

    aget-object p1, p1, v5

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->append(Ljava/lang/CharSequence;)V

    iput-boolean v3, v0, Lc/c/a/x3/f0;->g0:Z

    goto/16 :goto_2

    :cond_2
    iget p1, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x2

    if-ne p1, v1, :cond_3

    iget-object p1, v0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    iget-object v2, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lc/c/a/x3/f0;->J0(Ljava/lang/String;I)Landroid/text/SpannableString;

    move-result-object v1

    goto/16 :goto_1

    :cond_3
    iget-object p1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_7

    iget-object p1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    aget-object v5, p1, v4

    invoke-virtual {v1, v5}, Landroid/widget/EditText;->append(Ljava/lang/CharSequence;)V

    aget-object v1, p1, v3

    aget-object p1, p1, v3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    sub-int/2addr p1, v3

    invoke-virtual {v1, v4, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    const-string v1, "0|"

    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "@"

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    aget-object v3, v3, v4

    const-string v5, "root"

    invoke-virtual {v3, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_4

    const-string v3, " # "

    goto :goto_0

    :cond_4
    const-string v3, " $ "

    :goto_0
    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    aget-object v1, v1, v4

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v5

    invoke-virtual {v5}, Landroid/app/Activity;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v5

    iget v5, v5, Landroid/content/pm/ApplicationInfo;->uid:I

    add-int/lit16 v5, v5, -0x2710

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_6

    iget-object p1, v0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lc/c/a/r3;->d()V

    :cond_5
    iget-object p1, v0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    invoke-virtual {p1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v0}, Lc/c/a/x3/f0;->L0()V

    goto :goto_2

    :cond_6
    iget-object v1, v0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v4}, Lc/c/a/x3/f0;->J0(Ljava/lang/String;I)Landroid/text/SpannableString;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->append(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_7
    iget-object p1, v0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    iget-object v1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_1
    invoke-virtual {p1, v1}, Landroid/widget/EditText;->append(Ljava/lang/CharSequence;)V

    :goto_2
    iget-object p1, v0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v4, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_8
    :goto_3
    iget-object p1, v0, Lc/c/a/x3/f0;->X:Landroidx/core/widget/NestedScrollView;

    new-instance v1, Lc/c/a/x3/e0;

    invoke-direct {v1, v0}, Lc/c/a/x3/e0;-><init>(Lc/c/a/x3/f0;)V

    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->post(Ljava/lang/Runnable;)Z

    return v4
.end method
