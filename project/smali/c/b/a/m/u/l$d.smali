.class public Lc/b/a/m/u/l$d;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/u/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final a:Lc/b/a/m/u/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/u/m<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Lc/b/a/q/g;

.field public final synthetic c:Lc/b/a/m/u/l;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/l;Lc/b/a/q/g;Lc/b/a/m/u/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/q/g;",
            "Lc/b/a/m/u/m<",
            "*>;)V"
        }
    .end annotation

    iput-object p1, p0, Lc/b/a/m/u/l$d;->c:Lc/b/a/m/u/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/b/a/m/u/l$d;->b:Lc/b/a/q/g;

    iput-object p3, p0, Lc/b/a/m/u/l$d;->a:Lc/b/a/m/u/m;

    return-void
.end method
