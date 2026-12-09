.class public final synthetic Lc/c/a/x3/i0/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/i0/o;

.field public final synthetic c:Lc/c/a/x3/i0/o$b;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/o;Lc/c/a/x3/i0/o$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/a;->b:Lc/c/a/x3/i0/o;

    iput-object p2, p0, Lc/c/a/x3/i0/a;->c:Lc/c/a/x3/i0/o$b;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    iget-object p1, p0, Lc/c/a/x3/i0/a;->b:Lc/c/a/x3/i0/o;

    iget-object v0, p0, Lc/c/a/x3/i0/a;->c:Lc/c/a/x3/i0/o$b;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    move-result v0

    iget-object p1, p1, Lc/c/a/x3/i0/o;->d:Lc/c/a/x3/i0/o$a;

    check-cast p1, Lc/c/a/x3/i0/q$a;

    .line 3
    iget-object v1, p1, Lc/c/a/x3/i0/q$a;->a:Lc/c/a/x3/i0/q;

    iget-object v1, v1, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/i0/u;

    iget-object p1, p1, Lc/c/a/x3/i0/q$a;->a:Lc/c/a/x3/i0/q;

    .line 4
    new-instance v1, Lc/c/a/a4/g;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {v1, v2}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    iget-object v2, v0, Lc/c/a/x3/i0/u;->p:Ljava/io/File;

    const v3, 0x7f08005c

    invoke-virtual {v1, v2, v3}, Lc/c/a/a4/g;->d(Ljava/io/File;I)V

    iget-object v2, v0, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lc/c/a/a4/g;->f(Ljava/lang/String;)V

    const v2, 0x7f110022

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    const v3, 0x7f0800cc

    invoke-virtual {v1, v2, v3}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    const v2, 0x7f110089

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, Lc/c/a/x3/i0/u;->h:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    iget-boolean v3, v0, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v3, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    .line 5
    :goto_0
    iget-object v4, v1, Lc/c/a/a4/g;->h:Ljava/util/List;

    new-instance v5, Lc/c/a/a4/d;

    const v6, 0x7f0800f1

    invoke-direct {v5, v2, v6, v3}, Lc/c/a/a4/d;-><init>(Ljava/lang/String;IZ)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-boolean v2, v0, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v2, :cond_1

    const v2, 0x7f11005a

    goto :goto_1

    :cond_1
    const v2, 0x7f110064

    :goto_1
    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    iget-boolean v3, v0, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v3, :cond_2

    const v3, 0x7f0800c6

    goto :goto_2

    :cond_2
    const v3, 0x7f0800de

    :goto_2
    invoke-virtual {v1, v2, v3}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    const v2, 0x7f110135

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    const v3, 0x7f0800e1

    invoke-virtual {v1, v2, v3}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    const v2, 0x7f11003d

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    const v3, 0x7f0800c1

    invoke-virtual {v1, v2, v3}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    const v2, 0x7f11005d

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    const v3, 0x7f0800c7

    invoke-virtual {v1, v2, v3}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    new-instance v2, Lc/c/a/x3/i0/k;

    invoke-direct {v2, p1, v0, v1}, Lc/c/a/x3/i0/k;-><init>(Lc/c/a/x3/i0/q;Lc/c/a/x3/i0/u;Lc/c/a/a4/g;)V

    invoke-virtual {v1, v2}, Lc/c/a/a4/g;->e(Lc/c/a/a4/c$a;)V

    invoke-virtual {v1}, Lc/c/a/a4/g;->g()V

    return-void
.end method
