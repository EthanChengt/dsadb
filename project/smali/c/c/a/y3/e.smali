.class public final synthetic Lc/c/a/y3/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/y3/h;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/y3/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/y3/e;->b:Lc/c/a/y3/h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/y3/e;->b:Lc/c/a/y3/h;

    .line 1
    iget-object v1, v0, Lc/c/a/y3/h;->h:Landroid/view/SurfaceView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/view/SurfaceView;->setVisibility(I)V

    iget-object v0, v0, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->U:Landroid/widget/ImageView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void
.end method
