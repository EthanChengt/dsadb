.class public Lc/b/a/m/v/y/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/y/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/n<",
        "Ljava/net/URL;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/v/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/n<",
            "Lc/b/a/m/v/g;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/v/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/n<",
            "Lc/b/a/m/v/g;",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/y/e;->a:Lc/b/a/m/v/n;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;
    .locals 2

    check-cast p1, Ljava/net/URL;

    .line 1
    iget-object v0, p0, Lc/b/a/m/v/y/e;->a:Lc/b/a/m/v/n;

    new-instance v1, Lc/b/a/m/v/g;

    invoke-direct {v1, p1}, Lc/b/a/m/v/g;-><init>(Ljava/net/URL;)V

    invoke-interface {v0, v1, p2, p3, p4}, Lc/b/a/m/v/n;->a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/net/URL;

    const/4 p1, 0x1

    return p1
.end method
