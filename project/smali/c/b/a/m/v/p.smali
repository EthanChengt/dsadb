.class public Lc/b/a/m/v/p;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/p$a;
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/v/r;

.field public final b:Lc/b/a/m/v/p$a;


# direct methods
.method public constructor <init>(Lb/h/i/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/h/i/c<",
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;>;)V"
        }
    .end annotation

    new-instance v0, Lc/b/a/m/v/r;

    invoke-direct {v0, p1}, Lc/b/a/m/v/r;-><init>(Lb/h/i/c;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Lc/b/a/m/v/p$a;

    invoke-direct {p1}, Lc/b/a/m/v/p$a;-><init>()V

    iput-object p1, p0, Lc/b/a/m/v/p;->b:Lc/b/a/m/v/p$a;

    iput-object v0, p0, Lc/b/a/m/v/p;->a:Lc/b/a/m/v/r;

    return-void
.end method
