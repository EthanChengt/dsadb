.class public Lc/b/a/m/u/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/u/d0/a$b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DataType:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/u/d0/a$b;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/d<",
            "TDataType;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TDataType;"
        }
    .end annotation
.end field

.field public final c:Lc/b/a/m/o;


# direct methods
.method public constructor <init>(Lc/b/a/m/d;Ljava/lang/Object;Lc/b/a/m/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/d<",
            "TDataType;>;TDataType;",
            "Lc/b/a/m/o;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/u/f;->a:Lc/b/a/m/d;

    iput-object p2, p0, Lc/b/a/m/u/f;->b:Ljava/lang/Object;

    iput-object p3, p0, Lc/b/a/m/u/f;->c:Lc/b/a/m/o;

    return-void
.end method
