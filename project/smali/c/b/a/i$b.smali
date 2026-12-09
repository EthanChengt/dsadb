.class public Lc/b/a/i$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/n/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final a:Lc/b/a/n/r;

.field public final synthetic b:Lc/b/a/i;


# direct methods
.method public constructor <init>(Lc/b/a/i;Lc/b/a/n/r;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/i$b;->b:Lc/b/a/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/b/a/i$b;->a:Lc/b/a/n/r;

    return-void
.end method
