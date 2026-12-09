.class public final Lc/b/a/m/w/c/u;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/u/w;
.implements Lc/b/a/m/u/s;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/u/w<",
        "Landroid/graphics/drawable/BitmapDrawable;",
        ">;",
        "Lc/b/a/m/u/s;"
    }
.end annotation


# instance fields
.field public final b:Landroid/content/res/Resources;

.field public final c:Lc/b/a/m/u/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/u/w<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;Lc/b/a/m/u/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lc/b/a/m/u/w<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lc/b/a/m/w/c/u;->b:Landroid/content/res/Resources;

    iput-object p2, p0, Lc/b/a/m/w/c/u;->c:Lc/b/a/m/u/w;

    return-void
.end method

.method public static f(Landroid/content/res/Resources;Lc/b/a/m/u/w;)Lc/b/a/m/u/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lc/b/a/m/u/w<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Lc/b/a/m/u/w<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    if-nez p1, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Lc/b/a/m/w/c/u;

    invoke-direct {v0, p0, p1}, Lc/b/a/m/w/c/u;-><init>(Landroid/content/res/Resources;Lc/b/a/m/u/w;)V

    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 2

    iget-object v0, p0, Lc/b/a/m/w/c/u;->c:Lc/b/a/m/u/w;

    instance-of v1, v0, Lc/b/a/m/u/s;

    if-eqz v1, :cond_0

    check-cast v0, Lc/b/a/m/u/s;

    invoke-interface {v0}, Lc/b/a/m/u/s;->a()V

    :cond_0
    return-void
.end method

.method public b()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    iget-object v1, p0, Lc/b/a/m/w/c/u;->b:Landroid/content/res/Resources;

    iget-object v2, p0, Lc/b/a/m/w/c/u;->c:Lc/b/a/m/u/w;

    invoke-interface {v2}, Lc/b/a/m/u/w;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-direct {v0, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    return-object v0
.end method

.method public c()I
    .locals 1

    iget-object v0, p0, Lc/b/a/m/w/c/u;->c:Lc/b/a/m/u/w;

    invoke-interface {v0}, Lc/b/a/m/u/w;->c()I

    move-result v0

    return v0
.end method

.method public d()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    const-class v0, Landroid/graphics/drawable/BitmapDrawable;

    return-object v0
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lc/b/a/m/w/c/u;->c:Lc/b/a/m/u/w;

    invoke-interface {v0}, Lc/b/a/m/u/w;->e()V

    return-void
.end method
