.class public final synthetic Lc/c/a/x3/z;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/h0;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/z;->b:Lc/c/a/x3/h0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/z;->b:Lc/c/a/x3/h0;

    .line 1
    iget-boolean v1, v0, Lc/c/a/x3/h0;->c0:Z

    invoke-virtual {v0, v1}, Lc/c/a/x3/h0;->J0(Z)V

    return-void
.end method
