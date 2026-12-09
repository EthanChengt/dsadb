.class public Lc/c/a/x3/k0/t$e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/x3/k0/t;->P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/c/a/x3/k0/t;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/t;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/k0/t$e;->b:Lc/c/a/x3/k0/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 6

    iget-object p1, p0, Lc/c/a/x3/k0/t$e;->b:Lc/c/a/x3/k0/t;

    .line 1
    new-instance v0, Lc/c/a/a4/g;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const v2, 0x7f11004d

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f0800c5

    invoke-virtual {v0, v1, v2}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const v2, 0x7f11004c

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f0800d1

    invoke-virtual {v0, v1, v2}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const v2, 0x7f110138

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f0800d5

    invoke-virtual {v0, v1, v2}, Lc/c/a/a4/g;->c(Ljava/lang/String;I)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const v2, 0x7f1100d4

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p1, Lc/c/a/x3/k0/t;->D0:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 2
    :goto_0
    iget-object v3, v0, Lc/c/a/a4/g;->h:Ljava/util/List;

    new-instance v4, Lc/c/a/a4/d;

    const v5, 0x7f0800c4

    invoke-direct {v4, v1, v5, v2}, Lc/c/a/a4/d;-><init>(Ljava/lang/String;IZ)V

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    new-instance v1, Lc/c/a/x3/k0/r;

    invoke-direct {v1, p1, v0}, Lc/c/a/x3/k0/r;-><init>(Lc/c/a/x3/k0/t;Lc/c/a/a4/g;)V

    invoke-virtual {v0, v1}, Lc/c/a/a4/g;->e(Lc/c/a/a4/c$a;)V

    invoke-virtual {v0}, Lc/c/a/a4/g;->g()V

    return-void
.end method
