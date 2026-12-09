.class public Lc/c/a/x3/k0/t$h;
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

    iput-object p1, p0, Lc/c/a/x3/k0/t$h;->b:Lc/c/a/x3/k0/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/x3/k0/t$h;->b:Lc/c/a/x3/k0/t;

    .line 1
    iget-object v0, p1, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/k0/v;

    iget-boolean v2, v1, Lc/c/a/x3/k0/v;->r:Z

    xor-int/lit8 v2, v2, 0x1

    iput-boolean v2, v1, Lc/c/a/x3/k0/v;->r:Z

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    iget v1, p1, Lc/c/a/x3/k0/t;->A0:I

    sub-int/2addr v0, v1

    iput v0, p1, Lc/c/a/x3/k0/t;->A0:I

    iget-object v0, p1, Lc/c/a/x3/k0/t;->u0:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const v2, 0x7f11010b

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p1, Lc/c/a/x3/k0/t;->A0:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const v2, 0x7f110083

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lc/c/a/x3/k0/t;->a0:Lc/c/a/x3/k0/q;

    .line 2
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    return-void
.end method
