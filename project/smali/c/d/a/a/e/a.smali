.class public Lc/d/a/a/e/a;
.super Landroid/graphics/drawable/Drawable;
.source ""

# interfaces
.implements Lc/d/a/a/r/m$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/a/a/e/a$a;
    }
.end annotation


# instance fields
.field public final b:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/a/a/x/g;

.field public final d:Lc/d/a/a/r/m;

.field public final e:Landroid/graphics/Rect;

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:Lc/d/a/a/e/a$a;

.field public j:F

.field public k:F

.field public l:I

.field public m:F

.field public n:F

.field public o:F

.field public p:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public q:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/ViewGroup;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lc/d/a/a/e/a;->b:Ljava/lang/ref/WeakReference;

    .line 1
    sget-object v1, Lc/d/a/a/r/n;->b:[I

    const-string v2, "Theme.MaterialComponents"

    invoke-static {p1, v1, v2}, Lc/d/a/a/r/n;->c(Landroid/content/Context;[ILjava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, p0, Lc/d/a/a/e/a;->e:Landroid/graphics/Rect;

    new-instance v2, Lc/d/a/a/x/g;

    invoke-direct {v2}, Lc/d/a/a/x/g;-><init>()V

    iput-object v2, p0, Lc/d/a/a/e/a;->c:Lc/d/a/a/x/g;

    const v2, 0x7f0700a7

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    int-to-float v2, v2

    iput v2, p0, Lc/d/a/a/e/a;->f:F

    const v2, 0x7f0700a6

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    int-to-float v2, v2

    iput v2, p0, Lc/d/a/a/e/a;->h:F

    const v2, 0x7f0700aa

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    int-to-float v1, v1

    iput v1, p0, Lc/d/a/a/e/a;->g:F

    new-instance v1, Lc/d/a/a/r/m;

    invoke-direct {v1, p0}, Lc/d/a/a/r/m;-><init>(Lc/d/a/a/r/m$b;)V

    iput-object v1, p0, Lc/d/a/a/e/a;->d:Lc/d/a/a/r/m;

    .line 3
    iget-object v2, v1, Lc/d/a/a/r/m;->a:Landroid/text/TextPaint;

    .line 4
    sget-object v3, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v2, v3}, Landroid/text/TextPaint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    new-instance v2, Lc/d/a/a/e/a$a;

    invoke-direct {v2, p1}, Lc/d/a/a/e/a$a;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Lc/d/a/a/u/b;

    const v3, 0x7f12018b

    invoke-direct {v2, p1, v3}, Lc/d/a/a/u/b;-><init>(Landroid/content/Context;I)V

    .line 6
    iget-object p1, v1, Lc/d/a/a/r/m;->f:Lc/d/a/a/u/b;

    if-ne p1, v2, :cond_1

    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v1, v2, p1}, Lc/d/a/a/r/m;->b(Lc/d/a/a/u/b;Landroid/content/Context;)V

    invoke-virtual {p0}, Lc/d/a/a/e/a;->e()V

    :goto_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public final b()Ljava/lang/String;
    .locals 5

    invoke-virtual {p0}, Lc/d/a/a/e/a;->c()I

    move-result v0

    iget v1, p0, Lc/d/a/a/e/a;->l:I

    if-gt v0, v1, :cond_0

    invoke-virtual {p0}, Lc/d/a/a/e/a;->c()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/a/a/e/a;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    if-nez v0, :cond_1

    const-string v0, ""

    return-object v0

    :cond_1
    const v1, 0x7f110093

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    iget v4, p0, Lc/d/a/a/e/a;->l:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, v3

    const/4 v3, 0x1

    const-string v4, "+"

    aput-object v4, v2, v3

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public c()I
    .locals 1

    invoke-virtual {p0}, Lc/d/a/a/e/a;->d()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 1
    iget v0, v0, Lc/d/a/a/e/a$a;->e:I

    return v0
.end method

.method public d()Z
    .locals 2

    iget-object v0, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 1
    iget v0, v0, Lc/d/a/a/e/a$a;->e:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 5

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    .line 1
    iget-object v0, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 2
    iget v0, v0, Lc/d/a/a/e/a$a;->d:I

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/a/a/e/a;->c:Lc/d/a/a/x/g;

    invoke-virtual {v0, p1}, Lc/d/a/a/x/g;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, Lc/d/a/a/e/a;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0}, Lc/d/a/a/e/a;->b()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lc/d/a/a/e/a;->d:Lc/d/a/a/r/m;

    .line 5
    iget-object v2, v2, Lc/d/a/a/r/m;->a:Landroid/text/TextPaint;

    const/4 v3, 0x0

    .line 6
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {v2, v1, v3, v4, v0}, Landroid/text/TextPaint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget v2, p0, Lc/d/a/a/e/a;->j:F

    iget v3, p0, Lc/d/a/a/e/a;->k:F

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    int-to-float v0, v0

    add-float/2addr v3, v0

    iget-object v0, p0, Lc/d/a/a/e/a;->d:Lc/d/a/a/r/m;

    .line 7
    iget-object v0, v0, Lc/d/a/a/r/m;->a:Landroid/text/TextPaint;

    .line 8
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final e()V
    .locals 8

    iget-object v0, p0, Lc/d/a/a/e/a;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lc/d/a/a/e/a;->p:Ljava/lang/ref/WeakReference;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    if-eqz v0, :cond_c

    if-nez v1, :cond_1

    goto/16 :goto_8

    :cond_1
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iget-object v4, p0, Lc/d/a/a/e/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v3, v4}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    new-instance v4, Landroid/graphics/Rect;

    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v1, v4}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    iget-object v5, p0, Lc/d/a/a/e/a;->q:Ljava/lang/ref/WeakReference;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup;

    :cond_2
    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    if-nez v2, :cond_4

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup;

    :cond_4
    invoke-virtual {v2, v1, v4}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 1
    :goto_1
    iget-object v2, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 2
    iget v2, v2, Lc/d/a/a/e/a$a;->i:I

    const v5, 0x800053

    if-eq v2, v5, :cond_5

    const v6, 0x800055

    if-eq v2, v6, :cond_5

    .line 3
    iget v2, v4, Landroid/graphics/Rect;->top:I

    goto :goto_2

    :cond_5
    iget v2, v4, Landroid/graphics/Rect;->bottom:I

    :goto_2
    int-to-float v2, v2

    iput v2, p0, Lc/d/a/a/e/a;->k:F

    invoke-virtual {p0}, Lc/d/a/a/e/a;->c()I

    move-result v2

    const/16 v6, 0x9

    if-gt v2, v6, :cond_7

    invoke-virtual {p0}, Lc/d/a/a/e/a;->d()Z

    move-result v2

    if-nez v2, :cond_6

    iget v2, p0, Lc/d/a/a/e/a;->f:F

    goto :goto_3

    :cond_6
    iget v2, p0, Lc/d/a/a/e/a;->g:F

    :goto_3
    iput v2, p0, Lc/d/a/a/e/a;->m:F

    iput v2, p0, Lc/d/a/a/e/a;->o:F

    goto :goto_4

    :cond_7
    iget v2, p0, Lc/d/a/a/e/a;->g:F

    iput v2, p0, Lc/d/a/a/e/a;->m:F

    iput v2, p0, Lc/d/a/a/e/a;->o:F

    invoke-virtual {p0}, Lc/d/a/a/e/a;->b()Ljava/lang/String;

    move-result-object v2

    iget-object v6, p0, Lc/d/a/a/e/a;->d:Lc/d/a/a/r/m;

    invoke-virtual {v6, v2}, Lc/d/a/a/r/m;->a(Ljava/lang/String;)F

    move-result v2

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v2, v6

    iget v6, p0, Lc/d/a/a/e/a;->h:F

    add-float/2addr v2, v6

    :goto_4
    iput v2, p0, Lc/d/a/a/e/a;->n:F

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {p0}, Lc/d/a/a/e/a;->d()Z

    move-result v2

    if-eqz v2, :cond_8

    const v2, 0x7f0700a8

    goto :goto_5

    :cond_8
    const v2, 0x7f0700a5

    :goto_5
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    iget-object v2, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 4
    iget v2, v2, Lc/d/a/a/e/a$a;->i:I

    const v6, 0x800033

    if-eq v2, v6, :cond_9

    if-eq v2, v5, :cond_9

    .line 5
    sget-object v2, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    if-nez v1, :cond_a

    goto :goto_6

    :cond_9
    sget-object v2, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    if-nez v1, :cond_b

    .line 6
    :cond_a
    iget v1, v4, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v2, p0, Lc/d/a/a/e/a;->n:F

    sub-float/2addr v1, v2

    int-to-float v0, v0

    add-float/2addr v1, v0

    goto :goto_7

    :cond_b
    :goto_6
    iget v1, v4, Landroid/graphics/Rect;->right:I

    int-to-float v1, v1

    iget v2, p0, Lc/d/a/a/e/a;->n:F

    add-float/2addr v1, v2

    int-to-float v0, v0

    sub-float/2addr v1, v0

    :goto_7
    iput v1, p0, Lc/d/a/a/e/a;->j:F

    .line 7
    iget-object v0, p0, Lc/d/a/a/e/a;->e:Landroid/graphics/Rect;

    iget v2, p0, Lc/d/a/a/e/a;->k:F

    iget v4, p0, Lc/d/a/a/e/a;->n:F

    iget v5, p0, Lc/d/a/a/e/a;->o:F

    sub-float v6, v1, v4

    float-to-int v6, v6

    sub-float v7, v2, v5

    float-to-int v7, v7

    add-float/2addr v1, v4

    float-to-int v1, v1

    add-float/2addr v2, v5

    float-to-int v2, v2

    .line 8
    invoke-virtual {v0, v6, v7, v1, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 9
    iget-object v0, p0, Lc/d/a/a/e/a;->c:Lc/d/a/a/x/g;

    iget v1, p0, Lc/d/a/a/e/a;->m:F

    .line 10
    iget-object v2, v0, Lc/d/a/a/x/g;->b:Lc/d/a/a/x/g$b;

    iget-object v2, v2, Lc/d/a/a/x/g$b;->a:Lc/d/a/a/x/j;

    invoke-virtual {v2, v1}, Lc/d/a/a/x/j;->e(F)Lc/d/a/a/x/j;

    move-result-object v1

    .line 11
    iget-object v2, v0, Lc/d/a/a/x/g;->b:Lc/d/a/a/x/g$b;

    iput-object v1, v2, Lc/d/a/a/x/g$b;->a:Lc/d/a/a/x/j;

    invoke-virtual {v0}, Lc/d/a/a/x/g;->invalidateSelf()V

    .line 12
    iget-object v0, p0, Lc/d/a/a/e/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v3, v0}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    iget-object v0, p0, Lc/d/a/a/e/a;->c:Lc/d/a/a/x/g;

    iget-object v1, p0, Lc/d/a/a/e/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    :cond_c
    :goto_8
    return-void
.end method

.method public getAlpha()I
    .locals 1

    iget-object v0, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 1
    iget v0, v0, Lc/d/a/a/e/a$a;->d:I

    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    iget-object v0, p0, Lc/d/a/a/e/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    iget-object v0, p0, Lc/d/a/a/e/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    return v0
.end method

.method public getOpacity()I
    .locals 1

    const/4 v0, -0x3

    return v0
.end method

.method public isStateful()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onStateChange([I)Z
    .locals 0

    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onStateChange([I)Z

    move-result p1

    return p1
.end method

.method public setAlpha(I)V
    .locals 1

    iget-object v0, p0, Lc/d/a/a/e/a;->i:Lc/d/a/a/e/a$a;

    .line 1
    iput p1, v0, Lc/d/a/a/e/a$a;->d:I

    .line 2
    iget-object v0, p0, Lc/d/a/a/e/a;->d:Lc/d/a/a/r/m;

    .line 3
    iget-object v0, v0, Lc/d/a/a/r/m;->a:Landroid/text/TextPaint;

    .line 4
    invoke-virtual {v0, p1}, Landroid/text/TextPaint;->setAlpha(I)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    return-void
.end method
