.class public Lc/b/a/m/u/l$b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/u/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Lc/b/a/m/u/e0/a;

.field public final b:Lc/b/a/m/u/e0/a;

.field public final c:Lc/b/a/m/u/e0/a;

.field public final d:Lc/b/a/m/u/e0/a;

.field public final e:Lc/b/a/m/u/n;

.field public final f:Lc/b/a/m/u/q$a;

.field public final g:Lb/h/i/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/h/i/c<",
            "Lc/b/a/m/u/m<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/b/a/m/u/e0/a;Lc/b/a/m/u/e0/a;Lc/b/a/m/u/e0/a;Lc/b/a/m/u/e0/a;Lc/b/a/m/u/n;Lc/b/a/m/u/q$a;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/b/a/m/u/l$b$a;

    invoke-direct {v0, p0}, Lc/b/a/m/u/l$b$a;-><init>(Lc/b/a/m/u/l$b;)V

    const/16 v1, 0x96

    invoke-static {v1, v0}, Lc/b/a/s/k/a;->a(ILc/b/a/s/k/a$b;)Lb/h/i/c;

    move-result-object v0

    iput-object v0, p0, Lc/b/a/m/u/l$b;->g:Lb/h/i/c;

    iput-object p1, p0, Lc/b/a/m/u/l$b;->a:Lc/b/a/m/u/e0/a;

    iput-object p2, p0, Lc/b/a/m/u/l$b;->b:Lc/b/a/m/u/e0/a;

    iput-object p3, p0, Lc/b/a/m/u/l$b;->c:Lc/b/a/m/u/e0/a;

    iput-object p4, p0, Lc/b/a/m/u/l$b;->d:Lc/b/a/m/u/e0/a;

    iput-object p5, p0, Lc/b/a/m/u/l$b;->e:Lc/b/a/m/u/n;

    iput-object p6, p0, Lc/b/a/m/u/l$b;->f:Lc/b/a/m/u/q$a;

    return-void
.end method
