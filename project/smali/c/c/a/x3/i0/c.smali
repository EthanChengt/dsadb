.class public final synthetic Lc/c/a/x3/i0/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lc/c/a/x3/i0/p;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/c;->a:Lc/c/a/x3/i0/p;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 7

    iget-object v0, p0, Lc/c/a/x3/i0/c;->a:Lc/c/a/x3/i0/p;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "====loading"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    iget-object v1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v4, "packages===="

    invoke-virtual {v1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    iput-boolean v3, v0, Lc/c/a/x3/i0/p;->s:Z

    iput-boolean v2, v0, Lc/c/a/x3/i0/p;->o:Z

    iget-object v1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v4, "====loading "

    invoke-virtual {v1, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    aget-object v1, v1, v2

    const-string v4, "\\s"

    invoke-virtual {v1, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    aget-object v1, v1, v3

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    iget-object v4, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v4, v4, Lc/c/a/x3/i0/q;->g0:Landroid/widget/ProgressBar;

    const/16 v5, 0x8

    invoke-virtual {v4, v5}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v4, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v4, v4, Lc/c/a/x3/i0/q;->f0:Landroid/widget/ProgressBar;

    invoke-virtual {v4, v3}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v4, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v4, v4, Lc/c/a/x3/i0/q;->f0:Landroid/widget/ProgressBar;

    invoke-virtual {v4, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    iget-object v1, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v1, v1, Lc/c/a/x3/i0/q;->f0:Landroid/widget/ProgressBar;

    invoke-virtual {v1, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    iget-object v1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_0
    iget-boolean v1, v0, Lc/c/a/x3/i0/p;->o:Z

    if-eqz v1, :cond_2

    iget p1, p1, Landroid/os/Message;->what:I

    if-ne p1, v2, :cond_2

    iget-object p1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "\n"

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v1, p1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_1

    aget-object v5, p1, v4

    :try_start_0
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Lc/c/a/x3/i0/p;->e(Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v5

    invoke-virtual {v5}, Lorg/json/JSONException;->printStackTrace()V

    :goto_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/i0/p;->a:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_3

    iput-boolean v3, v0, Lc/c/a/x3/i0/p;->o:Z

    iget-object p1, v0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object p1, p1, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    sub-int/2addr p1, v2

    iput p1, v0, Lc/c/a/x3/i0/p;->q:I

    iget v1, v0, Lc/c/a/x3/i0/p;->p:I

    if-lt v1, p1, :cond_3

    invoke-virtual {v0}, Lc/c/a/x3/i0/p;->d()V

    goto :goto_2

    :cond_2
    iget-object p1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/i0/p;->a:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, v0, Lc/c/a/x3/i0/p;->l:Lc/c/a/r3;

    invoke-virtual {v0, p1}, Lc/c/a/x3/i0/p;->c(Lc/c/a/r3;)V

    :cond_3
    :goto_2
    iget-object p1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v3, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_4
    iget-object p1, v0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Lc/c/a/x3/i0/p;->b(Ljava/lang/StringBuilder;)V

    return v3
.end method
