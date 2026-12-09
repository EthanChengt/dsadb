.class public final Lc/b/a/m/u/a$b;
.super Ljava/lang/ref/WeakReference;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/u/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ref/WeakReference<",
        "Lc/b/a/m/u/q<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/m;

.field public final b:Z

.field public c:Lc/b/a/m/u/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/u/w<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/m;Lc/b/a/m/u/q;Ljava/lang/ref/ReferenceQueue;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/m;",
            "Lc/b/a/m/u/q<",
            "*>;",
            "Ljava/lang/ref/ReferenceQueue<",
            "-",
            "Lc/b/a/m/u/q<",
            "*>;>;Z)V"
        }
    .end annotation

    invoke-direct {p0, p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    const-string p3, "Argument must not be null"

    .line 1
    invoke-static {p1, p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lc/b/a/m/u/a$b;->a:Lc/b/a/m/m;

    .line 3
    iget-boolean p1, p2, Lc/b/a/m/u/q;->b:Z

    if-eqz p1, :cond_0

    if-eqz p4, :cond_0

    .line 4
    iget-object p1, p2, Lc/b/a/m/u/q;->d:Lc/b/a/m/u/w;

    .line 5
    invoke-static {p1, p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-object p1, p0, Lc/b/a/m/u/a$b;->c:Lc/b/a/m/u/w;

    .line 7
    iget-boolean p1, p2, Lc/b/a/m/u/q;->b:Z

    .line 8
    iput-boolean p1, p0, Lc/b/a/m/u/a$b;->b:Z

    return-void
.end method
