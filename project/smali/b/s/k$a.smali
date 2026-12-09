.class public Lb/s/k$a;
.super Lb/h/j/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/s/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lb/s/k;


# direct methods
.method public constructor <init>(Lb/s/k;)V
    .locals 0

    iput-object p1, p0, Lb/s/k$a;->d:Lb/s/k;

    invoke-direct {p0}, Lb/h/j/a;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Landroid/view/View;Lb/h/j/w/b;)V
    .locals 2

    iget-object v0, p0, Lb/s/k$a;->d:Lb/s/k;

    iget-object v0, v0, Lb/s/k;->g:Lb/h/j/a;

    invoke-virtual {v0, p1, p2}, Lb/h/j/a;->d(Landroid/view/View;Lb/h/j/w/b;)V

    iget-object v0, p0, Lb/s/k$a;->d:Lb/s/k;

    iget-object v0, v0, Lb/s/k;->f:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    move-result p1

    iget-object v0, p0, Lb/s/k$a;->d:Lb/s/k;

    iget-object v0, v0, Lb/s/k;->f:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    move-result-object v0

    instance-of v1, v0, Lb/s/g;

    if-nez v1, :cond_0

    return-void

    :cond_0
    check-cast v0, Lb/s/g;

    invoke-virtual {v0, p1}, Lb/s/g;->k(I)Landroidx/preference/Preference;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1, p2}, Landroidx/preference/Preference;->u(Lb/h/j/w/b;)V

    return-void
.end method

.method public g(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 1

    iget-object v0, p0, Lb/s/k$a;->d:Lb/s/k;

    iget-object v0, v0, Lb/s/k;->g:Lb/h/j/a;

    invoke-virtual {v0, p1, p2, p3}, Lb/h/j/a;->g(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method
