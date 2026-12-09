.class public final Lc/b/a/m/w/c/v;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/q<",
        "Landroid/os/ParcelFileDescriptor;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/w/c/m;


# direct methods
.method public constructor <init>(Lc/b/a/m/w/c/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/w/c/v;->a:Lc/b/a/m/w/c/m;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/u/w;
    .locals 6

    check-cast p1, Landroid/os/ParcelFileDescriptor;

    .line 1
    iget-object v0, p0, Lc/b/a/m/w/c/v;->a:Lc/b/a/m/w/c/m;

    .line 2
    new-instance v1, Lc/b/a/m/w/c/s$b;

    iget-object v2, v0, Lc/b/a/m/w/c/m;->d:Ljava/util/List;

    iget-object v3, v0, Lc/b/a/m/w/c/m;->c:Lc/b/a/m/u/c0/b;

    invoke-direct {v1, p1, v2, v3}, Lc/b/a/m/w/c/s$b;-><init>(Landroid/os/ParcelFileDescriptor;Ljava/util/List;Lc/b/a/m/u/c0/b;)V

    sget-object v5, Lc/b/a/m/w/c/m;->k:Lc/b/a/m/w/c/m$b;

    move v2, p2

    move v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v5}, Lc/b/a/m/w/c/m;->a(Lc/b/a/m/w/c/s;IILc/b/a/m/o;Lc/b/a/m/w/c/m$b;)Lc/b/a/m/u/w;

    move-result-object p1

    return-object p1
.end method

.method public b(Ljava/lang/Object;Lc/b/a/m/o;)Z
    .locals 0

    check-cast p1, Landroid/os/ParcelFileDescriptor;

    .line 1
    iget-object p1, p0, Lc/b/a/m/w/c/v;->a:Lc/b/a/m/w/c/m;

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder;->c()Z

    move-result p1

    return p1
.end method
