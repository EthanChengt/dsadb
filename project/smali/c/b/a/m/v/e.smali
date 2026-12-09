.class public final Lc/b/a/m/v/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/e$c;,
        Lc/b/a/m/v/e$b;,
        Lc/b/a/m/v/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        "Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/n<",
        "TModel;TData;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/v/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/e$a<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/v/e$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/e$a<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/e;->a:Lc/b/a/m/v/e$a;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
            "Lc/b/a/m/o;",
            ")",
            "Lc/b/a/m/v/n$a<",
            "TData;>;"
        }
    .end annotation

    new-instance p2, Lc/b/a/m/v/n$a;

    new-instance p3, Lc/b/a/r/d;

    invoke-direct {p3, p1}, Lc/b/a/r/d;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lc/b/a/m/v/e$b;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lc/b/a/m/v/e;->a:Lc/b/a/m/v/e$a;

    invoke-direct {p4, p1, v0}, Lc/b/a/m/v/e$b;-><init>(Ljava/lang/String;Lc/b/a/m/v/e$a;)V

    invoke-direct {p2, p3, p4}, Lc/b/a/m/v/n$a;-><init>(Lc/b/a/m/m;Lc/b/a/m/t/d;)V

    return-object p2
.end method

.method public b(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;)Z"
        }
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "data:image"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
