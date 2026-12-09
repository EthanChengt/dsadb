.class public Lc/d/a/a/m/g$c;
.super Lc/d/a/a/m/y;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/a/a/m/g;->P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic G:I

.field public final synthetic H:Lc/d/a/a/m/g;


# direct methods
.method public constructor <init>(Lc/d/a/a/m/g;Landroid/content/Context;IZI)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/m/g$c;->H:Lc/d/a/a/m/g;

    iput p5, p0, Lc/d/a/a/m/g$c;->G:I

    invoke-direct {p0, p2, p3, p4}, Lc/d/a/a/m/y;-><init>(Landroid/content/Context;IZ)V

    return-void
.end method


# virtual methods
.method public X0(Landroidx/recyclerview/widget/RecyclerView$a0;[I)V
    .locals 2

    iget p1, p0, Lc/d/a/a/m/g$c;->G:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p1, :cond_0

    iget-object p1, p0, Lc/d/a/a/m/g$c;->H:Lc/d/a/a/m/g;

    .line 1
    iget-object p1, p1, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getWidth()I

    move-result p1

    aput p1, p2, v1

    iget-object p1, p0, Lc/d/a/a/m/g$c;->H:Lc/d/a/a/m/g;

    .line 3
    iget-object p1, p1, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getWidth()I

    move-result p1

    aput p1, p2, v0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lc/d/a/a/m/g$c;->H:Lc/d/a/a/m/g;

    .line 5
    iget-object p1, p1, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getHeight()I

    move-result p1

    aput p1, p2, v1

    iget-object p1, p0, Lc/d/a/a/m/g$c;->H:Lc/d/a/a/m/g;

    .line 7
    iget-object p1, p1, Lc/d/a/a/m/g;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getHeight()I

    move-result p1

    aput p1, p2, v0

    :goto_0
    return-void
.end method
