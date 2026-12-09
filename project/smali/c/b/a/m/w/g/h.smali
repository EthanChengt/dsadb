.class public final Lc/b/a/m/w/g/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/q<",
        "Lc/b/a/l/a;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/u/c0/d;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/c0/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/w/g/h;->a:Lc/b/a/m/u/c0/d;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/u/w;
    .locals 0

    check-cast p1, Lc/b/a/l/a;

    .line 1
    invoke-interface {p1}, Lc/b/a/l/a;->c()Landroid/graphics/Bitmap;

    move-result-object p1

    iget-object p2, p0, Lc/b/a/m/w/g/h;->a:Lc/b/a/m/u/c0/d;

    invoke-static {p1, p2}, Lc/b/a/m/w/c/e;->f(Landroid/graphics/Bitmap;Lc/b/a/m/u/c0/d;)Lc/b/a/m/w/c/e;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;Lc/b/a/m/o;)Z
    .locals 0

    check-cast p1, Lc/b/a/l/a;

    const/4 p1, 0x1

    return p1
.end method
