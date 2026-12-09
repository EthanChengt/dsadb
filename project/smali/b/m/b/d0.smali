.class public final Lb/m/b/d0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lb/m/b/h0$a;

.field public final synthetic c:Landroidx/fragment/app/Fragment;

.field public final synthetic d:Lb/h/f/a;


# direct methods
.method public constructor <init>(Lb/m/b/h0$a;Landroidx/fragment/app/Fragment;Lb/h/f/a;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/d0;->b:Lb/m/b/h0$a;

    iput-object p2, p0, Lb/m/b/d0;->c:Landroidx/fragment/app/Fragment;

    iput-object p3, p0, Lb/m/b/d0;->d:Lb/h/f/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lb/m/b/d0;->b:Lb/m/b/h0$a;

    iget-object v1, p0, Lb/m/b/d0;->c:Landroidx/fragment/app/Fragment;

    iget-object v2, p0, Lb/m/b/d0;->d:Lb/h/f/a;

    check-cast v0, Lb/m/b/r$b;

    invoke-virtual {v0, v1, v2}, Lb/m/b/r$b;->a(Landroidx/fragment/app/Fragment;Lb/h/f/a;)V

    return-void
.end method
