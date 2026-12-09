.class public Lc/c/a/x3/i0/q$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/MenuItem$OnActionExpandListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/x3/i0/q;->Y(Landroid/view/MenuItem;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/c/a/x3/i0/q;


# direct methods
.method public constructor <init>(Lc/c/a/x3/i0/q;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/i0/q$b;->a:Lc/c/a/x3/i0/q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onMenuItemActionCollapse(Landroid/view/MenuItem;)Z
    .locals 2

    iget-object p1, p0, Lc/c/a/x3/i0/q$b;->a:Lc/c/a/x3/i0/q;

    .line 1
    iget-object p1, p1, Lc/c/a/x3/i0/q;->w0:Landroid/view/Menu;

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    const v1, 0x7f090158

    .line 2
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    iget-object p1, p0, Lc/c/a/x3/i0/q$b;->a:Lc/c/a/x3/i0/q;

    .line 3
    iget-object p1, p1, Lc/c/a/x3/i0/q;->w0:Landroid/view/Menu;

    const v1, 0x7f090157

    .line 4
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    :cond_0
    return v0
.end method

.method public onMenuItemActionExpand(Landroid/view/MenuItem;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method
