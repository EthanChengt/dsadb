.class public Lc/b/a/m/v/m;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/m$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/s/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/s/g<",
            "Lc/b/a/m/v/m$b<",
            "TA;>;TB;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(J)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/b/a/m/v/m$a;

    invoke-direct {v0, p0, p1, p2}, Lc/b/a/m/v/m$a;-><init>(Lc/b/a/m/v/m;J)V

    iput-object v0, p0, Lc/b/a/m/v/m;->a:Lc/b/a/s/g;

    return-void
.end method
