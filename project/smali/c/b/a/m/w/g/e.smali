.class public Lc/b/a/m/w/g/e;
.super Lc/b/a/m/w/e/b;
.source ""

# interfaces
.implements Lc/b/a/m/u/s;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/b/a/m/w/e/b<",
        "Lc/b/a/m/w/g/c;",
        ">;",
        "Lc/b/a/m/u/s;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/b/a/m/w/g/c;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/b/a/m/w/e/b;-><init>(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lc/b/a/m/w/e/b;->b:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lc/b/a/m/w/g/c;

    invoke-virtual {v0}, Lc/b/a/m/w/g/c;->b()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    return-void
.end method

.method public c()I
    .locals 2

    iget-object v0, p0, Lc/b/a/m/w/e/b;->b:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lc/b/a/m/w/g/c;

    .line 1
    iget-object v0, v0, Lc/b/a/m/w/g/c;->b:Lc/b/a/m/w/g/c$a;

    iget-object v0, v0, Lc/b/a/m/w/g/c$a;->a:Lc/b/a/m/w/g/g;

    .line 2
    iget-object v1, v0, Lc/b/a/m/w/g/g;->a:Lc/b/a/l/a;

    invoke-interface {v1}, Lc/b/a/l/a;->b()I

    move-result v1

    iget v0, v0, Lc/b/a/m/w/g/g;->o:I

    add-int/2addr v1, v0

    return v1
.end method

.method public d()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lc/b/a/m/w/g/c;",
            ">;"
        }
    .end annotation

    const-class v0, Lc/b/a/m/w/g/c;

    return-object v0
.end method

.method public e()V
    .locals 5

    iget-object v0, p0, Lc/b/a/m/w/e/b;->b:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lc/b/a/m/w/g/c;

    invoke-virtual {v0}, Lc/b/a/m/w/g/c;->stop()V

    iget-object v0, p0, Lc/b/a/m/w/e/b;->b:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lc/b/a/m/w/g/c;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lc/b/a/m/w/g/c;->e:Z

    iget-object v0, v0, Lc/b/a/m/w/g/c;->b:Lc/b/a/m/w/g/c$a;

    iget-object v0, v0, Lc/b/a/m/w/g/c$a;->a:Lc/b/a/m/w/g/g;

    .line 2
    iget-object v2, v0, Lc/b/a/m/w/g/g;->c:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 3
    iget-object v2, v0, Lc/b/a/m/w/g/g;->l:Landroid/graphics/Bitmap;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v4, v0, Lc/b/a/m/w/g/g;->e:Lc/b/a/m/u/c0/d;

    invoke-interface {v4, v2}, Lc/b/a/m/u/c0/d;->e(Landroid/graphics/Bitmap;)V

    iput-object v3, v0, Lc/b/a/m/w/g/g;->l:Landroid/graphics/Bitmap;

    :cond_0
    const/4 v2, 0x0

    .line 4
    iput-boolean v2, v0, Lc/b/a/m/w/g/g;->f:Z

    .line 5
    iget-object v2, v0, Lc/b/a/m/w/g/g;->i:Lc/b/a/m/w/g/g$a;

    if-eqz v2, :cond_1

    iget-object v4, v0, Lc/b/a/m/w/g/g;->d:Lc/b/a/i;

    invoke-virtual {v4, v2}, Lc/b/a/i;->m(Lc/b/a/q/j/h;)V

    iput-object v3, v0, Lc/b/a/m/w/g/g;->i:Lc/b/a/m/w/g/g$a;

    :cond_1
    iget-object v2, v0, Lc/b/a/m/w/g/g;->k:Lc/b/a/m/w/g/g$a;

    if-eqz v2, :cond_2

    iget-object v4, v0, Lc/b/a/m/w/g/g;->d:Lc/b/a/i;

    invoke-virtual {v4, v2}, Lc/b/a/i;->m(Lc/b/a/q/j/h;)V

    iput-object v3, v0, Lc/b/a/m/w/g/g;->k:Lc/b/a/m/w/g/g$a;

    :cond_2
    iget-object v2, v0, Lc/b/a/m/w/g/g;->n:Lc/b/a/m/w/g/g$a;

    if-eqz v2, :cond_3

    iget-object v4, v0, Lc/b/a/m/w/g/g;->d:Lc/b/a/i;

    invoke-virtual {v4, v2}, Lc/b/a/i;->m(Lc/b/a/q/j/h;)V

    iput-object v3, v0, Lc/b/a/m/w/g/g;->n:Lc/b/a/m/w/g/g$a;

    :cond_3
    iget-object v2, v0, Lc/b/a/m/w/g/g;->a:Lc/b/a/l/a;

    invoke-interface {v2}, Lc/b/a/l/a;->clear()V

    iput-boolean v1, v0, Lc/b/a/m/w/g/g;->j:Z

    return-void
.end method
