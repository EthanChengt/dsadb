.class public Lc/b/a/i$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/b/a/i;


# direct methods
.method public constructor <init>(Lc/b/a/i;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/i$a;->b:Lc/b/a/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc/b/a/i$a;->b:Lc/b/a/i;

    iget-object v1, v0, Lc/b/a/i;->d:Lc/b/a/n/l;

    invoke-interface {v1, v0}, Lc/b/a/n/l;->a(Lc/b/a/n/m;)V

    return-void
.end method
