.class public Lb/b/i/c$d$a;
.super Lb/b/i/h0;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/b/i/c$d;-><init>(Lb/b/i/c;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic k:Lb/b/i/c$d;


# direct methods
.method public constructor <init>(Lb/b/i/c$d;Landroid/view/View;Lb/b/i/c;)V
    .locals 0

    iput-object p1, p0, Lb/b/i/c$d$a;->k:Lb/b/i/c$d;

    invoke-direct {p0, p2}, Lb/b/i/h0;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public b()Lb/b/h/i/p;
    .locals 1

    iget-object v0, p0, Lb/b/i/c$d$a;->k:Lb/b/i/c$d;

    iget-object v0, v0, Lb/b/i/c$d;->d:Lb/b/i/c;

    iget-object v0, v0, Lb/b/i/c;->v:Lb/b/i/c$e;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-virtual {v0}, Lb/b/h/i/l;->a()Lb/b/h/i/k;

    move-result-object v0

    return-object v0
.end method

.method public c()Z
    .locals 1

    iget-object v0, p0, Lb/b/i/c$d$a;->k:Lb/b/i/c$d;

    iget-object v0, v0, Lb/b/i/c$d;->d:Lb/b/i/c;

    invoke-virtual {v0}, Lb/b/i/c;->q()Z

    const/4 v0, 0x1

    return v0
.end method

.method public d()Z
    .locals 2

    iget-object v0, p0, Lb/b/i/c$d$a;->k:Lb/b/i/c$d;

    iget-object v0, v0, Lb/b/i/c$d;->d:Lb/b/i/c;

    iget-object v1, v0, Lb/b/i/c;->x:Lb/b/i/c$c;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, Lb/b/i/c;->k()Z

    const/4 v0, 0x1

    return v0
.end method
