.class public Lc/b/a/m/v/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/f$b;,
        Lc/b/a/m/v/f$e;,
        Lc/b/a/m/v/f$a;,
        Lc/b/a/m/v/f$c;,
        Lc/b/a/m/v/f$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/n<",
        "Ljava/io/File;",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/v/f$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/f$d<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/v/f$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/f$d<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/f;->a:Lc/b/a/m/v/f$d;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;
    .locals 1

    check-cast p1, Ljava/io/File;

    .line 1
    new-instance p2, Lc/b/a/m/v/n$a;

    new-instance p3, Lc/b/a/r/d;

    invoke-direct {p3, p1}, Lc/b/a/r/d;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lc/b/a/m/v/f$c;

    iget-object v0, p0, Lc/b/a/m/v/f;->a:Lc/b/a/m/v/f$d;

    invoke-direct {p4, p1, v0}, Lc/b/a/m/v/f$c;-><init>(Ljava/io/File;Lc/b/a/m/v/f$d;)V

    invoke-direct {p2, p3, p4}, Lc/b/a/m/v/n$a;-><init>(Lc/b/a/m/m;Lc/b/a/m/t/d;)V

    return-object p2
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/io/File;

    const/4 p1, 0x1

    return p1
.end method
