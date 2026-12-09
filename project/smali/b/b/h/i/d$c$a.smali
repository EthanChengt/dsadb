.class public Lb/b/h/i/d$c$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/b/h/i/d$c;->e(Lb/b/h/i/g;Landroid/view/MenuItem;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lb/b/h/i/d$d;

.field public final synthetic c:Landroid/view/MenuItem;

.field public final synthetic d:Lb/b/h/i/g;

.field public final synthetic e:Lb/b/h/i/d$c;


# direct methods
.method public constructor <init>(Lb/b/h/i/d$c;Lb/b/h/i/d$d;Landroid/view/MenuItem;Lb/b/h/i/g;)V
    .locals 0

    iput-object p1, p0, Lb/b/h/i/d$c$a;->e:Lb/b/h/i/d$c;

    iput-object p2, p0, Lb/b/h/i/d$c$a;->b:Lb/b/h/i/d$d;

    iput-object p3, p0, Lb/b/h/i/d$c$a;->c:Landroid/view/MenuItem;

    iput-object p4, p0, Lb/b/h/i/d$c$a;->d:Lb/b/h/i/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lb/b/h/i/d$c$a;->b:Lb/b/h/i/d$d;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lb/b/h/i/d$c$a;->e:Lb/b/h/i/d$c;

    iget-object v1, v1, Lb/b/h/i/d$c;->b:Lb/b/h/i/d;

    const/4 v2, 0x1

    iput-boolean v2, v1, Lb/b/h/i/d;->B:Z

    iget-object v0, v0, Lb/b/h/i/d$d;->b:Lb/b/h/i/g;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/b/h/i/g;->c(Z)V

    iget-object v0, p0, Lb/b/h/i/d$c$a;->e:Lb/b/h/i/d$c;

    iget-object v0, v0, Lb/b/h/i/d$c;->b:Lb/b/h/i/d;

    iput-boolean v1, v0, Lb/b/h/i/d;->B:Z

    :cond_0
    iget-object v0, p0, Lb/b/h/i/d$c$a;->c:Landroid/view/MenuItem;

    invoke-interface {v0}, Landroid/view/MenuItem;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lb/b/h/i/d$c$a;->c:Landroid/view/MenuItem;

    invoke-interface {v0}, Landroid/view/MenuItem;->hasSubMenu()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lb/b/h/i/d$c$a;->d:Lb/b/h/i/g;

    iget-object v1, p0, Lb/b/h/i/d$c$a;->c:Landroid/view/MenuItem;

    const/4 v2, 0x4

    invoke-virtual {v0, v1, v2}, Lb/b/h/i/g;->r(Landroid/view/MenuItem;I)Z

    :cond_1
    return-void
.end method
