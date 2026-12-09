.class public final Lc/b/a/m/w/h/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/w/h/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/w/h/e<",
        "Landroid/graphics/drawable/Drawable;",
        "[B>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/u/c0/d;

.field public final b:Lc/b/a/m/w/h/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/w/h/e<",
            "Landroid/graphics/Bitmap;",
            "[B>;"
        }
    .end annotation
.end field

.field public final c:Lc/b/a/m/w/h/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/w/h/e<",
            "Lc/b/a/m/w/g/c;",
            "[B>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/u/c0/d;Lc/b/a/m/w/h/e;Lc/b/a/m/w/h/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/u/c0/d;",
            "Lc/b/a/m/w/h/e<",
            "Landroid/graphics/Bitmap;",
            "[B>;",
            "Lc/b/a/m/w/h/e<",
            "Lc/b/a/m/w/g/c;",
            "[B>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/w/h/c;->a:Lc/b/a/m/u/c0/d;

    iput-object p2, p0, Lc/b/a/m/w/h/c;->b:Lc/b/a/m/w/h/e;

    iput-object p3, p0, Lc/b/a/m/w/h/c;->c:Lc/b/a/m/w/h/e;

    return-void
.end method


# virtual methods
.method public a(Lc/b/a/m/u/w;Lc/b/a/m/o;)Lc/b/a/m/u/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/u/w<",
            "Landroid/graphics/drawable/Drawable;",
            ">;",
            "Lc/b/a/m/o;",
            ")",
            "Lc/b/a/m/u/w<",
            "[B>;"
        }
    .end annotation

    invoke-interface {p1}, Lc/b/a/m/u/w;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v1, :cond_0

    iget-object p1, p0, Lc/b/a/m/w/h/c;->b:Lc/b/a/m/w/h/e;

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, Lc/b/a/m/w/h/c;->a:Lc/b/a/m/u/c0/d;

    invoke-static {v0, v1}, Lc/b/a/m/w/c/e;->f(Landroid/graphics/Bitmap;Lc/b/a/m/u/c0/d;)Lc/b/a/m/w/c/e;

    move-result-object v0

    invoke-interface {p1, v0, p2}, Lc/b/a/m/w/h/e;->a(Lc/b/a/m/u/w;Lc/b/a/m/o;)Lc/b/a/m/u/w;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, v0, Lc/b/a/m/w/g/c;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/b/a/m/w/h/c;->c:Lc/b/a/m/w/h/e;

    invoke-interface {v0, p1, p2}, Lc/b/a/m/w/h/e;->a(Lc/b/a/m/u/w;Lc/b/a/m/o;)Lc/b/a/m/u/w;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method
