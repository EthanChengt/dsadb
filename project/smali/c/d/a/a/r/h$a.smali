.class public Lc/d/a/a/r/h$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/a/a/r/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/d/a/a/r/h;


# direct methods
.method public constructor <init>(Lc/d/a/a/r/h;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/r/h$a;->b:Lc/d/a/a/r/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    check-cast p1, Lcom/google/android/material/internal/NavigationMenuItemView;

    iget-object v0, p0, Lc/d/a/a/r/h$a;->b:Lc/d/a/a/r/h;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lc/d/a/a/r/h;->k(Z)V

    invoke-virtual {p1}, Lcom/google/android/material/internal/NavigationMenuItemView;->getItemData()Lb/b/h/i/i;

    move-result-object p1

    iget-object v0, p0, Lc/d/a/a/r/h$a;->b:Lc/d/a/a/r/h;

    iget-object v2, v0, Lc/d/a/a/r/h;->d:Lb/b/h/i/g;

    const/4 v3, 0x0

    invoke-virtual {v2, p1, v0, v3}, Lb/b/h/i/g;->s(Landroid/view/MenuItem;Lb/b/h/i/m;I)Z

    move-result v0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lb/b/h/i/i;->isCheckable()Z

    move-result v2

    if-eqz v2, :cond_0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/a/a/r/h$a;->b:Lc/d/a/a/r/h;

    iget-object v0, v0, Lc/d/a/a/r/h;->f:Lc/d/a/a/r/h$c;

    invoke-virtual {v0, p1}, Lc/d/a/a/r/h$c;->j(Lb/b/h/i/i;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object p1, p0, Lc/d/a/a/r/h$a;->b:Lc/d/a/a/r/h;

    invoke-virtual {p1, v3}, Lc/d/a/a/r/h;->k(Z)V

    if-eqz v1, :cond_1

    iget-object p1, p0, Lc/d/a/a/r/h$a;->b:Lc/d/a/a/r/h;

    invoke-virtual {p1, v3}, Lc/d/a/a/r/h;->n(Z)V

    :cond_1
    return-void
.end method
