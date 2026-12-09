.class public final Lc/b/a/s/e;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Ljava/util/concurrent/Executor;

.field public static final b:Ljava/util/concurrent/Executor;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/s/e$a;

    invoke-direct {v0}, Lc/b/a/s/e$a;-><init>()V

    sput-object v0, Lc/b/a/s/e;->a:Ljava/util/concurrent/Executor;

    new-instance v0, Lc/b/a/s/e$b;

    invoke-direct {v0}, Lc/b/a/s/e$b;-><init>()V

    sput-object v0, Lc/b/a/s/e;->b:Ljava/util/concurrent/Executor;

    return-void
.end method
