.class public final synthetic Lc/c/a/x3/i0/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lc/c/a/x3/i0/q;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/h;->a:Lc/c/a/x3/i0/q;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 11

    iget-object v0, p0, Lc/c/a/x3/i0/h;->a:Lc/c/a/x3/i0/q;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/i0/q;->m0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const-string v1, "0"

    const/4 v2, 0x0

    const v3, 0x7f110065

    const-string v4, "\\d*"

    const-string v5, ""

    const/4 v6, 0x0

    if-eqz p1, :cond_2

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_0

    .line 2
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 3
    :cond_0
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    iget-object v8, v0, Lc/c/a/x3/i0/q;->m0:Ljava/lang/String;

    invoke-static {v7, v8, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    iget-object v8, v0, Lc/c/a/x3/i0/q;->m0:Ljava/lang/String;

    invoke-static {v7, v8, p1, v5}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7, p1, v2}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v7, 0x7f1100c8

    invoke-virtual {v0, v7}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {p1, v7}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_0
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v7

    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_2
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v7, v0, Lc/c/a/x3/i0/q;->p0:Ljava/lang/String;

    invoke-virtual {p1, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const-string v7, "Success"

    if-eqz p1, :cond_5

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_3

    .line 4
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 5
    :cond_3
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v8, 0x7f11007e

    invoke-virtual {v0, v8}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {p1, v8}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_4
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    iget-object v9, v0, Lc/c/a/x3/i0/q;->p0:Ljava/lang/String;

    invoke-static {v8, v9, p1, v5}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8, p1, v2}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    :goto_1
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v8

    invoke-virtual {p1, v6, v8}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_5
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v8, v0, Lc/c/a/x3/i0/q;->q0:Ljava/lang/String;

    invoke-virtual {p1, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_6

    .line 6
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 7
    :cond_6
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_7

    iget-object p1, v0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    iget-object v7, v0, Lc/c/a/x3/i0/q;->l0:Lc/c/a/x3/i0/u;

    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, v0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    iget-object v7, v0, Lc/c/a/x3/i0/q;->l0:Lc/c/a/x3/i0/u;

    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, v0, Lc/c/a/x3/i0/q;->b0:Lc/c/a/x3/i0/o;

    .line 8
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v7, 0x7f110136

    invoke-virtual {v0, v7}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {p1, v7}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_7
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    iget-object v8, v0, Lc/c/a/x3/i0/q;->q0:Ljava/lang/String;

    invoke-static {v7, v8, p1, v5}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7, p1, v2}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    :goto_2
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v7

    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_8
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v7, v0, Lc/c/a/x3/i0/q;->n0:Ljava/lang/String;

    invoke-virtual {p1, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_b

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_9

    .line 10
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 11
    :cond_9
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    iget-object v8, v0, Lc/c/a/x3/i0/q;->n0:Ljava/lang/String;

    invoke-static {v7, v8, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_a

    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    iget-object v8, v0, Lc/c/a/x3/i0/q;->n0:Ljava/lang/String;

    invoke-static {v7, v8, p1, v5}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7, p1, v2}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    goto :goto_3

    :cond_a
    iget-object p1, v0, Lc/c/a/x3/i0/q;->l0:Lc/c/a/x3/i0/u;

    iput-boolean v6, p1, Lc/c/a/x3/i0/u;->f:Z

    invoke-virtual {v0, v6}, Lc/c/a/x3/i0/q;->J0(Z)V

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v7, 0x7f110023

    invoke-virtual {v0, v7}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {p1, v7}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_3
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v7

    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_b
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v7, v0, Lc/c/a/x3/i0/q;->o0:Ljava/lang/String;

    invoke-virtual {p1, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v7, 0x1

    if-eqz p1, :cond_e

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_c

    .line 12
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 13
    :cond_c
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    iget-object v9, v0, Lc/c/a/x3/i0/q;->o0:Ljava/lang/String;

    invoke-static {v8, v9, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_d

    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    iget-object v9, v0, Lc/c/a/x3/i0/q;->o0:Ljava/lang/String;

    invoke-static {v8, v9, p1, v5}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8, p1, v2}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    goto :goto_4

    :cond_d
    iget-object p1, v0, Lc/c/a/x3/i0/q;->l0:Lc/c/a/x3/i0/u;

    iput-boolean v7, p1, Lc/c/a/x3/i0/u;->f:Z

    invoke-virtual {v0, v6}, Lc/c/a/x3/i0/q;->J0(Z)V

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v8, 0x7f110024

    invoke-virtual {v0, v8}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {p1, v8}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_4
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v8

    invoke-virtual {p1, v6, v8}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_e
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v8, v0, Lc/c/a/x3/i0/q;->u0:Ljava/lang/String;

    invoke-virtual {p1, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_11

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_f

    .line 14
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 15
    :cond_f
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    iget-object v9, v0, Lc/c/a/x3/i0/q;->u0:Ljava/lang/String;

    invoke-static {v8, v9, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_10

    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    iget-object v9, v0, Lc/c/a/x3/i0/q;->u0:Ljava/lang/String;

    invoke-static {v8, v9, p1, v5}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8, p1, v2}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    goto :goto_5

    :cond_10
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const-string v8, "\u5b89\u88c5\u5b8c\u6210"

    invoke-static {p1, v8}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_5
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v8

    invoke-virtual {p1, v6, v8}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_11
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v8, v0, Lc/c/a/x3/i0/q;->r0:Ljava/lang/String;

    invoke-virtual {p1, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_14

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_12

    .line 16
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 17
    :cond_12
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v8, v0, Lc/c/a/x3/i0/q;->r0:Ljava/lang/String;

    invoke-static {v1, v8, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_13

    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v4, v0, Lc/c/a/x3/i0/q;->r0:Ljava/lang/String;

    invoke-static {v1, v4, p1, v5}, Lc/a/a/a/a;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1, v2}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    goto :goto_6

    :cond_13
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v1, 0x7f11005f

    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_6
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v6, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_14
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/i0/q;->s0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_19

    iget-object p1, v0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    if-eqz p1, :cond_15

    .line 18
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 19
    :cond_15
    new-instance p1, Lc/c/a/a4/g;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {p1, v1}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    .line 20
    iget-object v1, p1, Lc/c/a/a4/g;->c:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, p1, Lc/c/a/a4/g;->c:Landroid/widget/TextView;

    const-string v2, "\u6062\u590d\u5e94\u7528"

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    iget-object v1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, Lc/c/a/x3/i0/q;->t0:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    aget-object v2, v1, v6

    const-string v3, "\n"

    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x0

    :goto_7
    array-length v8, v2

    sub-int/2addr v8, v7

    if-ge v4, v8, :cond_17

    aget-object v8, v2, v4

    const-string v9, "package:.+"

    invoke-virtual {v8, v9}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_16

    aget-object v8, v1, v7

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    aget-object v10, v2, v4

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_16

    aget-object v8, v2, v4

    const-string v9, "package:"

    invoke-virtual {v8, v9, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p1, v8}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    :cond_16
    add-int/lit8 v4, v4, 0x1

    goto :goto_7

    :cond_17
    iget-object v1, p1, Lc/c/a/a4/g;->h:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_18

    new-instance v1, Lc/c/a/x3/i0/l;

    invoke-direct {v1, v0, p1}, Lc/c/a/x3/i0/l;-><init>(Lc/c/a/x3/i0/q;Lc/c/a/a4/g;)V

    invoke-virtual {p1, v1}, Lc/c/a/a4/g;->e(Lc/c/a/a4/c$a;)V

    invoke-virtual {p1}, Lc/c/a/a4/g;->g()V

    goto :goto_8

    :cond_18
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object p1

    const-string v1, "\u6ca1\u6709\u53ef\u6062\u590d\u7684\u5e94\u7528"

    invoke-static {p1, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_8
    iget-object p1, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v6, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_19
    iget-object p1, v0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    if-eqz p1, :cond_1a

    iget-object v0, v0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Lc/c/a/x3/i0/p;->b(Ljava/lang/StringBuilder;)V

    :cond_1a
    return v6
.end method
