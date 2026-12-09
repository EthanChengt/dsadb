.class public Lc/d/a/a/r/k$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/h/j/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/a/a/r/k;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/d/a/a/r/k;


# direct methods
.method public constructor <init>(Lc/d/a/a/r/k;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/r/k$a;->a:Lc/d/a/a/r/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lb/h/j/v;)Lb/h/j/v;
    .locals 4

    iget-object p1, p0, Lc/d/a/a/r/k$a;->a:Lc/d/a/a/r/k;

    iget-object v0, p1, Lc/d/a/a/r/k;->c:Landroid/graphics/Rect;

    if-nez v0, :cond_0

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p1, Lc/d/a/a/r/k;->c:Landroid/graphics/Rect;

    :cond_0
    iget-object p1, p0, Lc/d/a/a/r/k$a;->a:Lc/d/a/a/r/k;

    iget-object p1, p1, Lc/d/a/a/r/k;->c:Landroid/graphics/Rect;

    invoke-virtual {p2}, Lb/h/j/v;->b()I

    move-result v0

    invoke-virtual {p2}, Lb/h/j/v;->d()I

    move-result v1

    invoke-virtual {p2}, Lb/h/j/v;->c()I

    move-result v2

    invoke-virtual {p2}, Lb/h/j/v;->a()I

    move-result v3

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    iget-object p1, p0, Lc/d/a/a/r/k$a;->a:Lc/d/a/a/r/k;

    invoke-virtual {p1, p2}, Lc/d/a/a/r/k;->a(Lb/h/j/v;)V

    iget-object p1, p0, Lc/d/a/a/r/k$a;->a:Lc/d/a/a/r/k;

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x0

    const/16 v2, 0x14

    if-lt v0, v2, :cond_1

    iget-object v3, p2, Lb/h/j/v;->a:Ljava/lang/Object;

    check-cast v3, Landroid/view/WindowInsets;

    invoke-virtual {v3}, Landroid/view/WindowInsets;->hasSystemWindowInsets()Z

    move-result v3

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_2

    .line 2
    iget-object v3, p0, Lc/d/a/a/r/k$a;->a:Lc/d/a/a/r/k;

    iget-object v3, v3, Lc/d/a/a/r/k;->b:Landroid/graphics/drawable/Drawable;

    if-nez v3, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->setWillNotDraw(Z)V

    iget-object p1, p0, Lc/d/a/a/r/k$a;->a:Lc/d/a/a/r/k;

    .line 3
    sget-object v1, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    if-lt v0, v2, :cond_4

    .line 4
    new-instance p1, Lb/h/j/v;

    iget-object p2, p2, Lb/h/j/v;->a:Ljava/lang/Object;

    check-cast p2, Landroid/view/WindowInsets;

    invoke-virtual {p2}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/h/j/v;-><init>(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    const/4 p1, 0x0

    :goto_1
    return-object p1
.end method
