.class public Lc/b/a/m/v/y/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/y/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/n<",
        "Lc/b/a/m/v/g;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lc/b/a/m/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/n<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lc/b/a/m/v/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/m<",
            "Lc/b/a/m/v/g;",
            "Lc/b/a/m/v/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x9c4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout"

    invoke-static {v1, v0}, Lc/b/a/m/n;->a(Ljava/lang/String;Ljava/lang/Object;)Lc/b/a/m/n;

    move-result-object v0

    sput-object v0, Lc/b/a/m/v/y/a;->b:Lc/b/a/m/n;

    return-void
.end method

.method public constructor <init>(Lc/b/a/m/v/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/m<",
            "Lc/b/a/m/v/g;",
            "Lc/b/a/m/v/g;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/y/a;->a:Lc/b/a/m/v/m;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;
    .locals 2

    check-cast p1, Lc/b/a/m/v/g;

    .line 1
    iget-object p2, p0, Lc/b/a/m/v/y/a;->a:Lc/b/a/m/v/m;

    if-eqz p2, :cond_1

    const/4 p3, 0x0

    .line 2
    invoke-static {p1, p3, p3}, Lc/b/a/m/v/m$b;->a(Ljava/lang/Object;II)Lc/b/a/m/v/m$b;

    move-result-object v0

    iget-object p2, p2, Lc/b/a/m/v/m;->a:Lc/b/a/s/g;

    invoke-virtual {p2, v0}, Lc/b/a/s/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 3
    sget-object v1, Lc/b/a/m/v/m$b;->d:Ljava/util/Queue;

    monitor-enter v1

    :try_start_0
    invoke-interface {v1, v0}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    check-cast p2, Lc/b/a/m/v/g;

    if-nez p2, :cond_0

    iget-object p2, p0, Lc/b/a/m/v/y/a;->a:Lc/b/a/m/v/m;

    .line 5
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1, p3, p3}, Lc/b/a/m/v/m$b;->a(Ljava/lang/Object;II)Lc/b/a/m/v/m$b;

    move-result-object p3

    iget-object p2, p2, Lc/b/a/m/v/m;->a:Lc/b/a/s/g;

    invoke-virtual {p2, p3, p1}, Lc/b/a/s/g;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    move-object p1, p2

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 6
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    .line 7
    :cond_1
    :goto_0
    sget-object p2, Lc/b/a/m/v/y/a;->b:Lc/b/a/m/n;

    invoke-virtual {p4, p2}, Lc/b/a/m/o;->c(Lc/b/a/m/n;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    new-instance p3, Lc/b/a/m/v/n$a;

    new-instance p4, Lc/b/a/m/t/j;

    invoke-direct {p4, p1, p2}, Lc/b/a/m/t/j;-><init>(Lc/b/a/m/v/g;I)V

    invoke-direct {p3, p1, p4}, Lc/b/a/m/v/n$a;-><init>(Lc/b/a/m/m;Lc/b/a/m/t/d;)V

    return-object p3
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Lc/b/a/m/v/g;

    const/4 p1, 0x1

    return p1
.end method
