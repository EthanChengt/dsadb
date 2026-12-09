.class public final Lc/b/a/m/v/e$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/t/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/v/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/t/d<",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Lc/b/a/m/v/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/e$a<",
            "TData;>;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TData;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/b/a/m/v/e$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/b/a/m/v/e$a<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/e$b;->b:Ljava/lang/String;

    iput-object p2, p0, Lc/b/a/m/v/e$b;->c:Lc/b/a/m/v/e$a;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TData;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/b/a/m/v/e$b;->c:Lc/b/a/m/v/e$a;

    check-cast v0, Lc/b/a/m/v/e$c$a;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Ljava/io/InputStream;

    return-object v0
.end method

.method public b()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/b/a/m/v/e$b;->c:Lc/b/a/m/v/e$a;

    iget-object v1, p0, Lc/b/a/m/v/e$b;->d:Ljava/lang/Object;

    check-cast v0, Lc/b/a/m/v/e$c$a;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Ljava/io/InputStream;

    .line 2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public c()Lc/b/a/m/a;
    .locals 1

    sget-object v0, Lc/b/a/m/a;->b:Lc/b/a/m/a;

    return-object v0
.end method

.method public cancel()V
    .locals 0

    return-void
.end method

.method public e(Lc/b/a/f;Lc/b/a/m/t/d$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/f;",
            "Lc/b/a/m/t/d$a<",
            "-TData;>;)V"
        }
    .end annotation

    :try_start_0
    iget-object p1, p0, Lc/b/a/m/v/e$b;->c:Lc/b/a/m/v/e$a;

    iget-object v0, p0, Lc/b/a/m/v/e$b;->b:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    check-cast p1, Lc/b/a/m/v/e$c$a;

    :try_start_1
    invoke-virtual {p1, v0}, Lc/b/a/m/v/e$c$a;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Lc/b/a/m/v/e$b;->d:Ljava/lang/Object;

    invoke-interface {p2, p1}, Lc/b/a/m/t/d$a;->f(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-interface {p2, p1}, Lc/b/a/m/t/d$a;->d(Ljava/lang/Exception;)V

    :goto_0
    return-void
.end method
