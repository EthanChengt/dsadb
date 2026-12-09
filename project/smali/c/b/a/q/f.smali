.class public Lc/b/a/q/f;
.super Lc/b/a/q/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/b/a/q/a<",
        "Lc/b/a/q/f;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/b/a/q/a;-><init>()V

    return-void
.end method

.method public static r(Lc/b/a/m/u/k;)Lc/b/a/q/f;
    .locals 1

    new-instance v0, Lc/b/a/q/f;

    invoke-direct {v0}, Lc/b/a/q/f;-><init>()V

    invoke-virtual {v0, p0}, Lc/b/a/q/a;->d(Lc/b/a/m/u/k;)Lc/b/a/q/a;

    move-result-object p0

    check-cast p0, Lc/b/a/q/f;

    return-object p0
.end method
