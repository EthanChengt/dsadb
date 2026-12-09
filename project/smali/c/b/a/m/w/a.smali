.class public abstract Lc/b/a/m/w/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/q<",
        "Landroid/graphics/ImageDecoder$Source;",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/w/c/r;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lc/b/a/m/w/c/r;->a()Lc/b/a/m/w/c/r;

    move-result-object v0

    iput-object v0, p0, Lc/b/a/m/w/a;->a:Lc/b/a/m/w/c/r;

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/u/w;
    .locals 0

    check-cast p1, Landroid/graphics/ImageDecoder$Source;

    invoke-virtual {p0, p1, p2, p3, p4}, Lc/b/a/m/w/a;->c(Landroid/graphics/ImageDecoder$Source;IILc/b/a/m/o;)Lc/b/a/m/u/w;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;Lc/b/a/m/o;)Z
    .locals 0

    check-cast p1, Landroid/graphics/ImageDecoder$Source;

    const/4 p1, 0x1

    return p1
.end method

.method public final c(Landroid/graphics/ImageDecoder$Source;IILc/b/a/m/o;)Lc/b/a/m/u/w;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/ImageDecoder$Source;",
            "II",
            "Lc/b/a/m/o;",
            ")",
            "Lc/b/a/m/u/w<",
            "TT;>;"
        }
    .end annotation

    sget-object v0, Lc/b/a/m/w/c/m;->f:Lc/b/a/m/n;

    invoke-virtual {p4, v0}, Lc/b/a/m/o;->c(Lc/b/a/m/n;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lc/b/a/m/b;

    sget-object v0, Lc/b/a/m/w/c/l;->f:Lc/b/a/m/n;

    invoke-virtual {p4, v0}, Lc/b/a/m/o;->c(Lc/b/a/m/n;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lc/b/a/m/w/c/l;

    sget-object v0, Lc/b/a/m/w/c/m;->i:Lc/b/a/m/n;

    invoke-virtual {p4, v0}, Lc/b/a/m/o;->c(Lc/b/a/m/n;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {p4, v0}, Lc/b/a/m/o;->c(Lc/b/a/m/n;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    const/4 v5, 0x0

    :goto_0
    sget-object v0, Lc/b/a/m/w/c/m;->g:Lc/b/a/m/n;

    invoke-virtual {p4, v0}, Lc/b/a/m/o;->c(Lc/b/a/m/n;)Ljava/lang/Object;

    move-result-object p4

    move-object v8, p4

    check-cast v8, Lc/b/a/m/p;

    new-instance p4, Lc/b/a/m/w/a$a;

    move-object v1, p4

    move-object v2, p0

    move v3, p2

    move v4, p3

    invoke-direct/range {v1 .. v8}, Lc/b/a/m/w/a$a;-><init>(Lc/b/a/m/w/a;IIZLc/b/a/m/b;Lc/b/a/m/w/c/l;Lc/b/a/m/p;)V

    move-object v0, p0

    check-cast v0, Lc/b/a/m/w/c/d;

    .line 1
    invoke-static {p1, p4}, Landroid/graphics/ImageDecoder;->decodeBitmap(Landroid/graphics/ImageDecoder$Source;Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;)Landroid/graphics/Bitmap;

    move-result-object p1

    const-string p4, "BitmapImageDecoder"

    const/4 v1, 0x2

    invoke-static {p4, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "Decoded ["

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "] for ["

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "]"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p4, p2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    new-instance p2, Lc/b/a/m/w/c/e;

    iget-object p3, v0, Lc/b/a/m/w/c/d;->b:Lc/b/a/m/u/c0/d;

    invoke-direct {p2, p1, p3}, Lc/b/a/m/w/c/e;-><init>(Landroid/graphics/Bitmap;Lc/b/a/m/u/c0/d;)V

    return-object p2
.end method
