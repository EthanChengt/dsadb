.class public final synthetic Lc/c/a/x3/l0/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lc/c/a/x3/l0/l;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/l0/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/l0/d;->a:Lc/c/a/x3/l0/l;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 14

    iget-object v0, p0, Lc/c/a/x3/l0/d;->a:Lc/c/a/x3/l0/l;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/l0/l;->X:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const-string v1, ""

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz p1, :cond_7

    iget-object p1, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    iget-object p1, v0, Lc/c/a/x3/l0/l;->a0:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    iget-object p1, v0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v4, "\nTotal\\s"

    invoke-virtual {p1, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v4, p1

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_6

    aget-object v6, p1, v5

    const-string v7, "\n"

    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    const-string v8, "PSS by process"

    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_1

    array-length v8, v7

    const/4 v9, 0x0

    :goto_1
    if-ge v9, v8, :cond_1

    aget-object v10, v7, v9

    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    const-string v12, ".+:.+\\(.+\\)"

    invoke-virtual {v11, v12}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_0

    iget-object v11, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    new-instance v12, Lc/c/a/x3/l0/k;

    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v12, v10}, Lc/c/a/x3/l0/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_1
    const-string v8, "Free RAM"

    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_5

    aget-object v6, v7, v3

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    const-string v9, "RAM:.+"

    invoke-virtual {v6, v9}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v6

    const-string v9, "\\D"

    const-string v10, "\\s+"

    if-eqz v6, :cond_2

    aget-object v6, v7, v3

    invoke-virtual {v6, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    aget-object v6, v6, v2

    invoke-virtual {v6, v9, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6

    iput v6, v0, Lc/c/a/x3/l0/l;->j0:I

    invoke-static {v6}, Lc/c/a/x3/l0/k;->a(I)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v0, Lc/c/a/x3/l0/l;->g0:Ljava/lang/String;

    :cond_2
    array-length v6, v7

    const/4 v11, 0x0

    :goto_2
    if-ge v11, v6, :cond_4

    aget-object v12, v7, v11

    invoke-virtual {v12}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v13

    if-eqz v13, :cond_3

    invoke-virtual {v12}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x2

    aget-object v12, v12, v13

    invoke-virtual {v12, v9, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v12

    iput v12, v0, Lc/c/a/x3/l0/l;->k0:I

    invoke-static {v12}, Lc/c/a/x3/l0/k;->a(I)Ljava/lang/String;

    move-result-object v12

    iput-object v12, v0, Lc/c/a/x3/l0/l;->h0:Ljava/lang/String;

    :cond_3
    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :cond_4
    iget v6, v0, Lc/c/a/x3/l0/l;->j0:I

    iget v7, v0, Lc/c/a/x3/l0/l;->k0:I

    sub-int/2addr v6, v7

    iput v6, v0, Lc/c/a/x3/l0/l;->l0:I

    invoke-static {v6}, Lc/c/a/x3/l0/k;->a(I)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v0, Lc/c/a/x3/l0/l;->i0:Ljava/lang/String;

    :cond_5
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    :cond_6
    iget-object p1, v0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    invoke-virtual {p1, v3, v4}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    new-instance p1, Ljava/lang/Thread;

    new-instance v4, Lc/c/a/x3/l0/h;

    invoke-direct {v4, v0}, Lc/c/a/x3/l0/h;-><init>(Lc/c/a/x3/l0/l;)V

    invoke-direct {p1, v4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    :cond_7
    iget-object p1, v0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v4, v0, Lc/c/a/x3/l0/l;->Y:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, v0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v4, "0"

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, v0, Lc/c/a/x3/l0/l;->Y:Ljava/lang/String;

    invoke-static {v4, v5, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, v0, Lc/c/a/x3/l0/l;->a0:Ljava/util/ArrayList;

    iget-object v1, v0, Lc/c/a/x3/l0/l;->m0:Lc/c/a/x3/l0/k;

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    iget-object p1, v0, Lc/c/a/x3/l0/l;->c0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v4, "\\d*"

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, v0, Lc/c/a/x3/l0/l;->Y:Ljava/lang/String;

    invoke-static {v4, v5, p1, v1}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Lc/c/a/a4/h;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v4

    invoke-direct {v1, v4}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const v4, 0x7f110065

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Lc/c/a/a4/h;->a(Ljava/lang/CharSequence;)V

    const p1, 0x7f1100bf

    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    .line 2
    iget-object p1, v1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 3
    :goto_3
    iget-object p1, v0, Lc/c/a/x3/l0/l;->e0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {p1, v2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    iget-object p1, v0, Lc/c/a/x3/l0/l;->d0:Lc/c/a/x3/l0/j;

    .line 4
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    :cond_9
    return v3
.end method
