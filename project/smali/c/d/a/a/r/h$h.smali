.class public Lc/d/a/a/r/h$h;
.super Lb/t/b/u;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/a/a/r/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic f:Lc/d/a/a/r/h;


# direct methods
.method public constructor <init>(Lc/d/a/a/r/h;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/r/h$h;->f:Lc/d/a/a/r/h;

    invoke-direct {p0, p2}, Lb/t/b/u;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    return-void
.end method


# virtual methods
.method public d(Landroid/view/View;Lb/h/j/w/b;)V
    .locals 4

    invoke-super {p0, p1, p2}, Lb/t/b/u;->d(Landroid/view/View;Lb/h/j/w/b;)V

    iget-object p1, p0, Lc/d/a/a/r/h$h;->f:Lc/d/a/a/r/h;

    iget-object p1, p1, Lc/d/a/a/r/h;->f:Lc/d/a/a/r/h$c;

    .line 1
    iget-object v0, p1, Lc/d/a/a/r/h$c;->f:Lc/d/a/a/r/h;

    iget-object v0, v0, Lc/d/a/a/r/h;->c:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/4 v2, 0x0

    :goto_1
    iget-object v3, p1, Lc/d/a/a/r/h$c;->f:Lc/d/a/a/r/h;

    iget-object v3, v3, Lc/d/a/a/r/h;->f:Lc/d/a/a/r/h$c;

    invoke-virtual {v3}, Lc/d/a/a/r/h$c;->a()I

    move-result v3

    if-ge v2, v3, :cond_2

    iget-object v3, p1, Lc/d/a/a/r/h$c;->f:Lc/d/a/a/r/h;

    iget-object v3, v3, Lc/d/a/a/r/h;->f:Lc/d/a/a/r/h$c;

    invoke-virtual {v3, v2}, Lc/d/a/a/r/h$c;->c(I)I

    move-result v3

    if-nez v3, :cond_1

    add-int/lit8 v0, v0, 0x1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 2
    :cond_2
    new-instance p1, Lb/h/j/w/b$b;

    invoke-static {v0, v1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    move-result-object v0

    invoke-direct {p1, v0}, Lb/h/j/w/b$b;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p2, p1}, Lb/h/j/w/b;->l(Ljava/lang/Object;)V

    return-void
.end method
