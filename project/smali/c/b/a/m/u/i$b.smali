.class public final Lc/b/a/m/u/i$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/u/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/u/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/u/j$a<",
        "TZ;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/a;

.field public final synthetic b:Lc/b/a/m/u/i;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/i;Lc/b/a/m/a;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/m/u/i$b;->b:Lc/b/a/m/u/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/b/a/m/u/i$b;->a:Lc/b/a/m/a;

    return-void
.end method
