.class public Lb/b/i/m;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/widget/ImageView;

.field public b:Lb/b/i/v0;

.field public c:Lb/b/i/v0;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 9

    iget-object v0, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lb/b/i/e0;->b(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    if-eqz v0, :cond_d

    .line 1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v2, 0x1

    const/16 v3, 0x15

    const/4 v4, 0x0

    if-le v1, v3, :cond_2

    :cond_1
    const/4 v5, 0x0

    goto :goto_0

    :cond_2
    if-ne v1, v3, :cond_1

    const/4 v5, 0x1

    :goto_0
    if-eqz v5, :cond_c

    .line 2
    iget-object v5, p0, Lb/b/i/m;->c:Lb/b/i/v0;

    if-nez v5, :cond_3

    new-instance v5, Lb/b/i/v0;

    invoke-direct {v5}, Lb/b/i/v0;-><init>()V

    iput-object v5, p0, Lb/b/i/m;->c:Lb/b/i/v0;

    :cond_3
    iget-object v5, p0, Lb/b/i/m;->c:Lb/b/i/v0;

    const/4 v6, 0x0

    .line 3
    iput-object v6, v5, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    iput-boolean v4, v5, Lb/b/i/v0;->d:Z

    iput-object v6, v5, Lb/b/i/v0;->b:Landroid/graphics/PorterDuff$Mode;

    iput-boolean v4, v5, Lb/b/i/v0;->c:Z

    .line 4
    iget-object v7, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    if-lt v1, v3, :cond_4

    .line 5
    invoke-virtual {v7}, Landroid/widget/ImageView;->getImageTintList()Landroid/content/res/ColorStateList;

    move-result-object v7

    goto :goto_1

    :cond_4
    instance-of v8, v7, Lb/h/k/g;

    if-eqz v8, :cond_5

    check-cast v7, Lb/h/k/g;

    invoke-interface {v7}, Lb/h/k/g;->getSupportImageTintList()Landroid/content/res/ColorStateList;

    move-result-object v7

    goto :goto_1

    :cond_5
    move-object v7, v6

    :goto_1
    if-eqz v7, :cond_6

    .line 6
    iput-boolean v2, v5, Lb/b/i/v0;->d:Z

    iput-object v7, v5, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    :cond_6
    iget-object v7, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    if-lt v1, v3, :cond_7

    .line 7
    invoke-virtual {v7}, Landroid/widget/ImageView;->getImageTintMode()Landroid/graphics/PorterDuff$Mode;

    move-result-object v6

    goto :goto_2

    :cond_7
    instance-of v1, v7, Lb/h/k/g;

    if-eqz v1, :cond_8

    check-cast v7, Lb/h/k/g;

    invoke-interface {v7}, Lb/h/k/g;->getSupportImageTintMode()Landroid/graphics/PorterDuff$Mode;

    move-result-object v6

    :cond_8
    :goto_2
    if-eqz v6, :cond_9

    .line 8
    iput-boolean v2, v5, Lb/b/i/v0;->c:Z

    iput-object v6, v5, Lb/b/i/v0;->b:Landroid/graphics/PorterDuff$Mode;

    :cond_9
    iget-boolean v1, v5, Lb/b/i/v0;->d:Z

    if-nez v1, :cond_b

    iget-boolean v1, v5, Lb/b/i/v0;->c:Z

    if-eqz v1, :cond_a

    goto :goto_3

    :cond_a
    const/4 v2, 0x0

    goto :goto_4

    :cond_b
    :goto_3
    iget-object v1, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getDrawableState()[I

    move-result-object v1

    invoke-static {v0, v5, v1}, Lb/b/i/j;->f(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;[I)V

    :goto_4
    if-eqz v2, :cond_c

    return-void

    .line 9
    :cond_c
    iget-object v1, p0, Lb/b/i/m;->b:Lb/b/i/v0;

    if-eqz v1, :cond_d

    iget-object v2, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getDrawableState()[I

    move-result-object v2

    invoke-static {v0, v1, v2}, Lb/b/i/j;->f(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;[I)V

    :cond_d
    return-void
.end method

.method public b()Z
    .locals 3

    iget-object v0, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x15

    if-lt v1, v2, :cond_0

    instance-of v0, v0, Landroid/graphics/drawable/RippleDrawable;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public c(Landroid/util/AttributeSet;I)V
    .locals 5

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v1, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Lb/b/b;->f:[I

    const/4 v3, 0x0

    invoke-static {v1, p1, v2, p2, v3}, Lb/b/i/x0;->q(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lb/b/i/x0;

    move-result-object p1

    :try_start_0
    iget-object p2, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {p2}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    const/4 v1, -0x1

    if-nez p2, :cond_0

    const/4 v2, 0x1

    invoke-virtual {p1, v2, v1}, Lb/b/i/x0;->l(II)I

    move-result v2

    if-eq v2, v1, :cond_0

    iget-object p2, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {p2}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2, v2}, Lb/b/d/a/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_0

    iget-object v2, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    if-eqz p2, :cond_1

    invoke-static {p2}, Lb/b/i/e0;->b(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    const/4 p2, 0x2

    invoke-virtual {p1, p2}, Lb/b/i/x0;->o(I)Z

    move-result v2

    const/16 v3, 0x15

    if-eqz v2, :cond_4

    iget-object v2, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    if-lt v0, v3, :cond_3

    .line 1
    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    if-ne v0, v3, :cond_4

    invoke-virtual {v2}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {v2}, Landroid/widget/ImageView;->getImageTintList()Landroid/content/res/ColorStateList;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {v2}, Landroid/widget/ImageView;->getDrawableState()[I

    move-result-object v4

    invoke-virtual {p2, v4}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_2
    :goto_0
    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_1

    :cond_3
    instance-of v4, v2, Lb/h/k/g;

    if-eqz v4, :cond_4

    check-cast v2, Lb/h/k/g;

    invoke-interface {v2, p2}, Lb/h/k/g;->setSupportImageTintList(Landroid/content/res/ColorStateList;)V

    :cond_4
    :goto_1
    const/4 p2, 0x3

    .line 2
    invoke-virtual {p1, p2}, Lb/b/i/x0;->o(I)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v2, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {p1, p2, v1}, Lb/b/i/x0;->j(II)I

    move-result p2

    const/4 v1, 0x0

    invoke-static {p2, v1}, Lb/b/i/e0;->d(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object p2

    if-lt v0, v3, :cond_6

    .line 3
    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setImageTintMode(Landroid/graphics/PorterDuff$Mode;)V

    if-ne v0, v3, :cond_7

    invoke-virtual {v2}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_7

    invoke-virtual {v2}, Landroid/widget/ImageView;->getImageTintList()Landroid/content/res/ColorStateList;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v2}, Landroid/widget/ImageView;->getDrawableState()[I

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    :cond_5
    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_2

    :cond_6
    instance-of v0, v2, Lb/h/k/g;

    if-eqz v0, :cond_7

    check-cast v2, Lb/h/k/g;

    invoke-interface {v2, p2}, Lb/h/k/g;->setSupportImageTintMode(Landroid/graphics/PorterDuff$Mode;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :cond_7
    :goto_2
    iget-object p1, p1, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :goto_3
    iget-object p1, p1, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 5
    throw p2
.end method

.method public d(I)V
    .locals 1

    if-eqz p1, :cond_1

    iget-object v0, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lb/b/d/a/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Lb/b/i/e0;->b(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    iget-object v0, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lb/b/i/m;->a:Landroid/widget/ImageView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    invoke-virtual {p0}, Lb/b/i/m;->a()V

    return-void
.end method

.method public e(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/m;->b:Lb/b/i/v0;

    if-nez v0, :cond_0

    new-instance v0, Lb/b/i/v0;

    invoke-direct {v0}, Lb/b/i/v0;-><init>()V

    iput-object v0, p0, Lb/b/i/m;->b:Lb/b/i/v0;

    :cond_0
    iget-object v0, p0, Lb/b/i/m;->b:Lb/b/i/v0;

    iput-object p1, v0, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lb/b/i/v0;->d:Z

    invoke-virtual {p0}, Lb/b/i/m;->a()V

    return-void
.end method

.method public f(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/m;->b:Lb/b/i/v0;

    if-nez v0, :cond_0

    new-instance v0, Lb/b/i/v0;

    invoke-direct {v0}, Lb/b/i/v0;-><init>()V

    iput-object v0, p0, Lb/b/i/m;->b:Lb/b/i/v0;

    :cond_0
    iget-object v0, p0, Lb/b/i/m;->b:Lb/b/i/v0;

    iput-object p1, v0, Lb/b/i/v0;->b:Landroid/graphics/PorterDuff$Mode;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lb/b/i/v0;->c:Z

    invoke-virtual {p0}, Lb/b/i/m;->a()V

    return-void
.end method
