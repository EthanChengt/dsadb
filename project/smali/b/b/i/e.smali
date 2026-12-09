.class public Lb/b/i/e;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/view/View;

.field public final b:Lb/b/i/j;

.field public c:I

.field public d:Lb/b/i/v0;

.field public e:Lb/b/i/v0;

.field public f:Lb/b/i/v0;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lb/b/i/e;->c:I

    iput-object p1, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-static {}, Lb/b/i/j;->a()Lb/b/i/j;

    move-result-object p1

    iput-object p1, p0, Lb/b/i/e;->b:Lb/b/i/j;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 8

    iget-object v0, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_b

    .line 1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x15

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-le v1, v2, :cond_1

    iget-object v5, p0, Lb/b/i/e;->d:Lb/b/i/v0;

    if-eqz v5, :cond_0

    :goto_0
    const/4 v5, 0x1

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    goto :goto_1

    :cond_1
    if-ne v1, v2, :cond_0

    goto :goto_0

    :goto_1
    if-eqz v5, :cond_9

    .line 2
    iget-object v5, p0, Lb/b/i/e;->f:Lb/b/i/v0;

    if-nez v5, :cond_2

    new-instance v5, Lb/b/i/v0;

    invoke-direct {v5}, Lb/b/i/v0;-><init>()V

    iput-object v5, p0, Lb/b/i/e;->f:Lb/b/i/v0;

    :cond_2
    iget-object v5, p0, Lb/b/i/e;->f:Lb/b/i/v0;

    const/4 v6, 0x0

    .line 3
    iput-object v6, v5, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    iput-boolean v4, v5, Lb/b/i/v0;->d:Z

    iput-object v6, v5, Lb/b/i/v0;->b:Landroid/graphics/PorterDuff$Mode;

    iput-boolean v4, v5, Lb/b/i/v0;->c:Z

    .line 4
    iget-object v7, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-static {v7}, Lb/h/j/m;->h(Landroid/view/View;)Landroid/content/res/ColorStateList;

    move-result-object v7

    if-eqz v7, :cond_3

    iput-boolean v3, v5, Lb/b/i/v0;->d:Z

    iput-object v7, v5, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    :cond_3
    iget-object v7, p0, Lb/b/i/e;->a:Landroid/view/View;

    if-lt v1, v2, :cond_4

    .line 5
    invoke-virtual {v7}, Landroid/view/View;->getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;

    move-result-object v6

    goto :goto_2

    :cond_4
    instance-of v1, v7, Lb/h/j/l;

    if-eqz v1, :cond_5

    check-cast v7, Lb/h/j/l;

    invoke-interface {v7}, Lb/h/j/l;->getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;

    move-result-object v6

    :cond_5
    :goto_2
    if-eqz v6, :cond_6

    .line 6
    iput-boolean v3, v5, Lb/b/i/v0;->c:Z

    iput-object v6, v5, Lb/b/i/v0;->b:Landroid/graphics/PorterDuff$Mode;

    :cond_6
    iget-boolean v1, v5, Lb/b/i/v0;->d:Z

    if-nez v1, :cond_8

    iget-boolean v1, v5, Lb/b/i/v0;->c:Z

    if-eqz v1, :cond_7

    goto :goto_3

    :cond_7
    const/4 v3, 0x0

    goto :goto_4

    :cond_8
    :goto_3
    iget-object v1, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getDrawableState()[I

    move-result-object v1

    invoke-static {v0, v5, v1}, Lb/b/i/j;->f(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;[I)V

    :goto_4
    if-eqz v3, :cond_9

    return-void

    .line 7
    :cond_9
    iget-object v1, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    if-eqz v1, :cond_a

    iget-object v2, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getDrawableState()[I

    move-result-object v2

    invoke-static {v0, v1, v2}, Lb/b/i/j;->f(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;[I)V

    goto :goto_5

    :cond_a
    iget-object v1, p0, Lb/b/i/e;->d:Lb/b/i/v0;

    if-eqz v1, :cond_b

    iget-object v2, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getDrawableState()[I

    move-result-object v2

    invoke-static {v0, v1, v2}, Lb/b/i/j;->f(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;[I)V

    :cond_b
    :goto_5
    return-void
.end method

.method public b()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public c()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lb/b/i/v0;->b:Landroid/graphics/PorterDuff$Mode;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public d(Landroid/util/AttributeSet;I)V
    .locals 7

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v1, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Lb/b/b;->A:[I

    const/4 v3, 0x0

    invoke-static {v1, p1, v2, p2, v3}, Lb/b/i/x0;->q(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lb/b/i/x0;

    move-result-object p1

    :try_start_0
    invoke-virtual {p1, v3}, Lb/b/i/x0;->o(I)Z

    move-result p2

    const/4 v1, -0x1

    if-eqz p2, :cond_0

    invoke-virtual {p1, v3, v1}, Lb/b/i/x0;->l(II)I

    move-result p2

    iput p2, p0, Lb/b/i/e;->c:I

    iget-object p2, p0, Lb/b/i/e;->b:Lb/b/i/j;

    iget-object v2, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    iget v4, p0, Lb/b/i/e;->c:I

    invoke-virtual {p2, v2, v4}, Lb/b/i/j;->d(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, Lb/b/i/e;->g(Landroid/content/res/ColorStateList;)V

    :cond_0
    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Lb/b/i/x0;->o(I)Z

    move-result v2

    const/16 v4, 0x15

    if-eqz v2, :cond_5

    iget-object v2, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {p1, p2}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    .line 1
    sget-object v6, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    if-lt v0, v4, :cond_4

    invoke-virtual {v2, v5}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    if-ne v0, v4, :cond_5

    invoke-virtual {v2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    invoke-virtual {v2}, Landroid/view/View;->getBackgroundTintList()Landroid/content/res/ColorStateList;

    move-result-object v6

    if-nez v6, :cond_2

    invoke-virtual {v2}, Landroid/view/View;->getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;

    move-result-object v6

    if-eqz v6, :cond_1

    goto :goto_0

    :cond_1
    const/4 v6, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v6, 0x1

    :goto_1
    if-eqz v5, :cond_5

    if-eqz v6, :cond_5

    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v2}, Landroid/view/View;->getDrawableState()[I

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_5

    :cond_3
    :goto_2
    invoke-virtual {v2, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_3

    :cond_4
    instance-of v6, v2, Lb/h/j/l;

    if-eqz v6, :cond_5

    check-cast v2, Lb/h/j/l;

    invoke-interface {v2, v5}, Lb/h/j/l;->setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V

    :cond_5
    :goto_3
    const/4 v2, 0x2

    .line 2
    invoke-virtual {p1, v2}, Lb/b/i/x0;->o(I)Z

    move-result v5

    if-eqz v5, :cond_a

    iget-object v5, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {p1, v2, v1}, Lb/b/i/x0;->j(II)I

    move-result v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lb/b/i/e0;->d(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v1

    .line 3
    sget-object v2, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    if-lt v0, v4, :cond_9

    invoke-virtual {v5, v1}, Landroid/view/View;->setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V

    if-ne v0, v4, :cond_a

    invoke-virtual {v5}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v5}, Landroid/view/View;->getBackgroundTintList()Landroid/content/res/ColorStateList;

    move-result-object v1

    if-nez v1, :cond_6

    invoke-virtual {v5}, Landroid/view/View;->getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;

    move-result-object v1

    if-eqz v1, :cond_7

    :cond_6
    const/4 v3, 0x1

    :cond_7
    if-eqz v0, :cond_a

    if-eqz v3, :cond_a

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-virtual {v5}, Landroid/view/View;->getDrawableState()[I

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    :cond_8
    invoke-virtual {v5, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_4

    :cond_9
    instance-of p2, v5, Lb/h/j/l;

    if-eqz p2, :cond_a

    check-cast v5, Lb/h/j/l;

    invoke-interface {v5, v1}, Lb/h/j/l;->setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :cond_a
    :goto_4
    iget-object p1, p1, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :goto_5
    iget-object p1, p1, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 5
    throw p2
.end method

.method public e()V
    .locals 1

    const/4 v0, -0x1

    iput v0, p0, Lb/b/i/e;->c:I

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lb/b/i/e;->g(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p0}, Lb/b/i/e;->a()V

    return-void
.end method

.method public f(I)V
    .locals 2

    iput p1, p0, Lb/b/i/e;->c:I

    iget-object v0, p0, Lb/b/i/e;->b:Lb/b/i/j;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lb/b/i/e;->a:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lb/b/i/j;->d(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lb/b/i/e;->g(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p0}, Lb/b/i/e;->a()V

    return-void
.end method

.method public g(Landroid/content/res/ColorStateList;)V
    .locals 1

    if-eqz p1, :cond_1

    iget-object v0, p0, Lb/b/i/e;->d:Lb/b/i/v0;

    if-nez v0, :cond_0

    new-instance v0, Lb/b/i/v0;

    invoke-direct {v0}, Lb/b/i/v0;-><init>()V

    iput-object v0, p0, Lb/b/i/e;->d:Lb/b/i/v0;

    :cond_0
    iget-object v0, p0, Lb/b/i/e;->d:Lb/b/i/v0;

    iput-object p1, v0, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lb/b/i/v0;->d:Z

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    iput-object p1, p0, Lb/b/i/e;->d:Lb/b/i/v0;

    :goto_0
    invoke-virtual {p0}, Lb/b/i/e;->a()V

    return-void
.end method

.method public h(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    if-nez v0, :cond_0

    new-instance v0, Lb/b/i/v0;

    invoke-direct {v0}, Lb/b/i/v0;-><init>()V

    iput-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    :cond_0
    iget-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    iput-object p1, v0, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lb/b/i/v0;->d:Z

    invoke-virtual {p0}, Lb/b/i/e;->a()V

    return-void
.end method

.method public i(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    if-nez v0, :cond_0

    new-instance v0, Lb/b/i/v0;

    invoke-direct {v0}, Lb/b/i/v0;-><init>()V

    iput-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    :cond_0
    iget-object v0, p0, Lb/b/i/e;->e:Lb/b/i/v0;

    iput-object p1, v0, Lb/b/i/v0;->b:Landroid/graphics/PorterDuff$Mode;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lb/b/i/v0;->c:Z

    invoke-virtual {p0}, Lb/b/i/e;->a()V

    return-void
.end method
