.class public Lc/b/a/m/w/g/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/s;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/s<",
        "Lc/b/a/m/w/g/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Lc/b/a/m/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/s<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/s;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/s<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lc/b/a/m/w/g/f;->b:Lc/b/a/m/s;

    return-void
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 1

    iget-object v0, p0, Lc/b/a/m/w/g/f;->b:Lc/b/a/m/s;

    invoke-interface {v0, p1}, Lc/b/a/m/m;->a(Ljava/security/MessageDigest;)V

    return-void
.end method

.method public b(Landroid/content/Context;Lc/b/a/m/u/w;II)Lc/b/a/m/u/w;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lc/b/a/m/u/w<",
            "Lc/b/a/m/w/g/c;",
            ">;II)",
            "Lc/b/a/m/u/w<",
            "Lc/b/a/m/w/g/c;",
            ">;"
        }
    .end annotation

    invoke-interface {p2}, Lc/b/a/m/u/w;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/b/a/m/w/g/c;

    invoke-static {p1}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object v1

    .line 1
    iget-object v1, v1, Lc/b/a/b;->b:Lc/b/a/m/u/c0/d;

    .line 2
    invoke-virtual {v0}, Lc/b/a/m/w/g/c;->b()Landroid/graphics/Bitmap;

    move-result-object v2

    new-instance v3, Lc/b/a/m/w/c/e;

    invoke-direct {v3, v2, v1}, Lc/b/a/m/w/c/e;-><init>(Landroid/graphics/Bitmap;Lc/b/a/m/u/c0/d;)V

    iget-object v1, p0, Lc/b/a/m/w/g/f;->b:Lc/b/a/m/s;

    invoke-interface {v1, p1, v3, p3, p4}, Lc/b/a/m/s;->b(Landroid/content/Context;Lc/b/a/m/u/w;II)Lc/b/a/m/u/w;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_0

    invoke-virtual {v3}, Lc/b/a/m/w/c/e;->e()V

    :cond_0
    invoke-interface {p1}, Lc/b/a/m/u/w;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Bitmap;

    iget-object p3, p0, Lc/b/a/m/w/g/f;->b:Lc/b/a/m/s;

    .line 3
    iget-object p4, v0, Lc/b/a/m/w/g/c;->b:Lc/b/a/m/w/g/c$a;

    iget-object p4, p4, Lc/b/a/m/w/g/c$a;->a:Lc/b/a/m/w/g/g;

    invoke-virtual {p4, p3, p1}, Lc/b/a/m/w/g/g;->c(Lc/b/a/m/s;Landroid/graphics/Bitmap;)V

    return-object p2
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lc/b/a/m/w/g/f;

    if-eqz v0, :cond_0

    check-cast p1, Lc/b/a/m/w/g/f;

    iget-object v0, p0, Lc/b/a/m/w/g/f;->b:Lc/b/a/m/s;

    iget-object p1, p1, Lc/b/a/m/w/g/f;->b:Lc/b/a/m/s;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lc/b/a/m/w/g/f;->b:Lc/b/a/m/s;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
