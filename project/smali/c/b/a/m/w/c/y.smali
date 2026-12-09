.class public Lc/b/a/m/w/c/y;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/w/c/y$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/q<",
        "Ljava/io/InputStream;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/w/c/m;

.field public final b:Lc/b/a/m/u/c0/b;


# direct methods
.method public constructor <init>(Lc/b/a/m/w/c/m;Lc/b/a/m/u/c0/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/w/c/y;->a:Lc/b/a/m/w/c/m;

    iput-object p2, p0, Lc/b/a/m/w/c/y;->b:Lc/b/a/m/u/c0/b;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/u/w;
    .locals 9

    check-cast p1, Ljava/io/InputStream;

    .line 1
    instance-of v0, p1, Lc/b/a/m/w/c/w;

    if-eqz v0, :cond_0

    check-cast p1, Lc/b/a/m/w/c/w;

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, Lc/b/a/m/w/c/w;

    iget-object v1, p0, Lc/b/a/m/w/c/y;->b:Lc/b/a/m/u/c0/b;

    invoke-direct {v0, p1, v1}, Lc/b/a/m/w/c/w;-><init>(Ljava/io/InputStream;Lc/b/a/m/u/c0/b;)V

    const/4 p1, 0x1

    move-object p1, v0

    const/4 v0, 0x1

    .line 2
    :goto_0
    sget-object v1, Lc/b/a/s/d;->d:Ljava/util/Queue;

    monitor-enter v1

    :try_start_0
    invoke-interface {v1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/b/a/s/d;

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v2, :cond_1

    new-instance v2, Lc/b/a/s/d;

    invoke-direct {v2}, Lc/b/a/s/d;-><init>()V

    .line 3
    :cond_1
    iput-object p1, v2, Lc/b/a/s/d;->b:Ljava/io/InputStream;

    .line 4
    new-instance v4, Lc/b/a/s/h;

    invoke-direct {v4, v2}, Lc/b/a/s/h;-><init>(Ljava/io/InputStream;)V

    new-instance v8, Lc/b/a/m/w/c/y$a;

    invoke-direct {v8, p1, v2}, Lc/b/a/m/w/c/y$a;-><init>(Lc/b/a/m/w/c/w;Lc/b/a/s/d;)V

    :try_start_1
    iget-object v3, p0, Lc/b/a/m/w/c/y;->a:Lc/b/a/m/w/c/m;

    move v5, p2

    move v6, p3

    move-object v7, p4

    invoke-virtual/range {v3 .. v8}, Lc/b/a/m/w/c/m;->b(Ljava/io/InputStream;IILc/b/a/m/o;Lc/b/a/m/w/c/m$b;)Lc/b/a/m/u/w;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v2}, Lc/b/a/s/d;->a()V

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lc/b/a/m/w/c/w;->b()V

    :cond_2
    return-object p2

    :catchall_0
    move-exception p2

    invoke-virtual {v2}, Lc/b/a/s/d;->a()V

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Lc/b/a/m/w/c/w;->b()V

    :cond_3
    throw p2

    :catchall_1
    move-exception p1

    .line 5
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public b(Ljava/lang/Object;Lc/b/a/m/o;)Z
    .locals 0

    check-cast p1, Ljava/io/InputStream;

    .line 1
    iget-object p1, p0, Lc/b/a/m/w/c/y;->a:Lc/b/a/m/w/c/m;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1
.end method
