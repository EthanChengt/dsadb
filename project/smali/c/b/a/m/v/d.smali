.class public Lc/b/a/m/v/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/d$a;,
        Lc/b/a/m/v/d$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/n<",
        "Ljava/io/File;",
        "Ljava/nio/ByteBuffer;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;
    .locals 0

    check-cast p1, Ljava/io/File;

    .line 1
    new-instance p2, Lc/b/a/m/v/n$a;

    new-instance p3, Lc/b/a/r/d;

    invoke-direct {p3, p1}, Lc/b/a/r/d;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lc/b/a/m/v/d$a;

    invoke-direct {p4, p1}, Lc/b/a/m/v/d$a;-><init>(Ljava/io/File;)V

    invoke-direct {p2, p3, p4}, Lc/b/a/m/v/n$a;-><init>(Lc/b/a/m/m;Lc/b/a/m/t/d;)V

    return-object p2
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/io/File;

    const/4 p1, 0x1

    return p1
.end method
