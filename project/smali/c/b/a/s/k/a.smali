.class public final Lc/b/a/s/k/a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/s/k/a$c;,
        Lc/b/a/s/k/a$d;,
        Lc/b/a/s/k/a$e;,
        Lc/b/a/s/k/a$b;
    }
.end annotation


# static fields
.field public static final a:Lc/b/a/s/k/a$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/s/k/a$e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/s/k/a$a;

    invoke-direct {v0}, Lc/b/a/s/k/a$a;-><init>()V

    sput-object v0, Lc/b/a/s/k/a;->a:Lc/b/a/s/k/a$e;

    return-void
.end method

.method public static a(ILc/b/a/s/k/a$b;)Lb/h/i/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lc/b/a/s/k/a$d;",
            ">(I",
            "Lc/b/a/s/k/a$b<",
            "TT;>;)",
            "Lb/h/i/c<",
            "TT;>;"
        }
    .end annotation

    new-instance v0, Lb/h/i/e;

    invoke-direct {v0, p0}, Lb/h/i/e;-><init>(I)V

    .line 1
    sget-object p0, Lc/b/a/s/k/a;->a:Lc/b/a/s/k/a$e;

    .line 2
    new-instance v1, Lc/b/a/s/k/a$c;

    invoke-direct {v1, v0, p1, p0}, Lc/b/a/s/k/a$c;-><init>(Lb/h/i/c;Lc/b/a/s/k/a$b;Lc/b/a/s/k/a$e;)V

    return-object v1
.end method
