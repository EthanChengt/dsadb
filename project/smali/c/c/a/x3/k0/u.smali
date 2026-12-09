.class public Lc/c/a/x3/k0/u;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/k0/t;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/t;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/k0/u;->b:Lc/c/a/x3/k0/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/x3/k0/u;->b:Lc/c/a/x3/k0/t;

    iget v0, p1, Lc/c/a/x3/k0/t;->A0:I

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    iget-object v0, p0, Lc/c/a/x3/k0/u;->b:Lc/c/a/x3/k0/t;

    const v1, 0x7f1100bb

    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 1
    :goto_0
    iget-object v1, p1, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/k0/v;

    iget-boolean v1, v1, Lc/c/a/x3/k0/v;->r:Z

    if-nez v1, :cond_1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p1, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/c/a/x3/k0/v;

    new-instance v1, Lc/c/a/a4/g;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {v1, v2}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    const v3, 0x7f110053

    invoke-virtual {v2, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    const v3, 0x7f1100f4

    invoke-virtual {v2, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    const v3, 0x7f110055

    invoke-virtual {v2, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    new-instance v2, Lc/c/a/x3/k0/s;

    invoke-direct {v2, p1, v0, v1}, Lc/c/a/x3/k0/s;-><init>(Lc/c/a/x3/k0/t;Lc/c/a/x3/k0/v;Lc/c/a/a4/g;)V

    invoke-virtual {v1, v2}, Lc/c/a/a4/g;->e(Lc/c/a/a4/c$a;)V

    invoke-virtual {v1}, Lc/c/a/a4/g;->g()V

    return-void
.end method
