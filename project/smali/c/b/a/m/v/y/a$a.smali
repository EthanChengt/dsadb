.class public Lc/b/a/m/v/y/a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/v/y/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/o<",
        "Lc/b/a/m/v/g;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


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
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/b/a/m/v/m;

    const-wide/16 v1, 0x1f4

    invoke-direct {v0, v1, v2}, Lc/b/a/m/v/m;-><init>(J)V

    iput-object v0, p0, Lc/b/a/m/v/y/a$a;->a:Lc/b/a/m/v/m;

    return-void
.end method


# virtual methods
.method public b(Lc/b/a/m/v/r;)Lc/b/a/m/v/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/r;",
            ")",
            "Lc/b/a/m/v/n<",
            "Lc/b/a/m/v/g;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    new-instance p1, Lc/b/a/m/v/y/a;

    iget-object v0, p0, Lc/b/a/m/v/y/a$a;->a:Lc/b/a/m/v/m;

    invoke-direct {p1, v0}, Lc/b/a/m/v/y/a;-><init>(Lc/b/a/m/v/m;)V

    return-object p1
.end method
