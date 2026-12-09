.class public Lc/c/a/x3/k0/n;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/k0/q$b;

.field public final synthetic c:Lc/c/a/x3/k0/q;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/q;Lc/c/a/x3/k0/q$b;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/k0/n;->c:Lc/c/a/x3/k0/q;

    iput-object p2, p0, Lc/c/a/x3/k0/n;->b:Lc/c/a/x3/k0/q$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/x3/k0/n;->b:Lc/c/a/x3/k0/q$b;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    move-result p1

    iget-object v0, p0, Lc/c/a/x3/k0/n;->c:Lc/c/a/x3/k0/q;

    .line 1
    iget-object v0, v0, Lc/c/a/x3/k0/q;->d:Lc/c/a/x3/k0/q$a;

    .line 2
    check-cast v0, Lc/c/a/x3/k0/t$i;

    .line 3
    iget-object v0, v0, Lc/c/a/x3/k0/t$i;->a:Lc/c/a/x3/k0/t;

    .line 4
    iget-object v1, v0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/k0/v;

    iget-boolean v2, v0, Lc/c/a/x3/k0/t;->w0:Z

    const/4 v3, 0x1

    if-nez v2, :cond_2

    iget v2, v1, Lc/c/a/x3/k0/v;->b:I

    if-eqz v2, :cond_1

    if-eq v2, v3, :cond_1

    const/4 p1, 0x2

    if-eq v2, p1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Lc/c/a/a4/g;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {p1, v2}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    iget-object v2, v1, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {p1, v2}, Lc/c/a/a4/g;->f(Ljava/lang/String;)V

    const v2, 0x7f1100c2

    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    const v2, 0x7f11005c

    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    const v2, 0x7f110056

    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    new-instance v2, Lc/c/a/x3/k0/b;

    invoke-direct {v2, v0, v1, p1}, Lc/c/a/x3/k0/b;-><init>(Lc/c/a/x3/k0/t;Lc/c/a/x3/k0/v;Lc/c/a/a4/g;)V

    invoke-virtual {p1, v2}, Lc/c/a/a4/g;->e(Lc/c/a/a4/c$a;)V

    invoke-virtual {p1}, Lc/c/a/a4/g;->g()V

    goto :goto_0

    .line 6
    :cond_1
    iget-object v1, v0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/c/a/x3/k0/v;

    iget-object p1, p1, Lc/c/a/x3/k0/v;->l:Ljava/lang/String;

    iput-object p1, v0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {v0}, Lc/c/a/x3/k0/t;->N0()V

    goto :goto_0

    :cond_2
    invoke-virtual {v0, v1}, Lc/c/a/x3/k0/t;->K0(Lc/c/a/x3/k0/v;)V

    iget-object v0, v0, Lc/c/a/x3/k0/t;->a0:Lc/c/a/x3/k0/q;

    .line 7
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p1, v3, v1}, Landroidx/recyclerview/widget/RecyclerView$h;->c(IILjava/lang/Object;)V

    :goto_0
    return-void
.end method
