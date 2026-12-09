.class public Lc/c/a/y3/g$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/y3/g;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Paint;

.field public final synthetic b:Lc/c/a/y3/g;


# direct methods
.method public constructor <init>(Lc/c/a/y3/g;Landroid/graphics/Paint;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/y3/g$a;->b:Lc/c/a/y3/g;

    iput-object p2, p0, Lc/c/a/y3/g$a;->a:Landroid/graphics/Paint;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 6

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Bitmap;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lc/c/a/y3/g$a;->b:Lc/c/a/y3/g;

    iget-object v0, v0, Lc/c/a/y3/g;->b:Lc/c/a/y3/h;

    .line 1
    iget-object v0, v0, Lc/c/a/y3/h;->h:Landroid/view/SurfaceView;

    .line 2
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/SurfaceHolder;->lockCanvas()Landroid/graphics/Canvas;

    move-result-object v1

    new-instance v2, Landroid/graphics/Matrix;

    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    iget-object v3, p0, Lc/c/a/y3/g$a;->b:Lc/c/a/y3/g;

    iget-object v3, v3, Lc/c/a/y3/g;->b:Lc/c/a/y3/h;

    .line 3
    iget-object v3, v3, Lc/c/a/y3/h;->h:Landroid/view/SurfaceView;

    .line 4
    invoke-virtual {v3}, Landroid/view/SurfaceView;->getWidth()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v3, v4

    iget-object v4, p0, Lc/c/a/y3/g$a;->b:Lc/c/a/y3/g;

    iget-object v4, v4, Lc/c/a/y3/g;->b:Lc/c/a/y3/h;

    .line 5
    iget-object v4, v4, Lc/c/a/y3/h;->h:Landroid/view/SurfaceView;

    .line 6
    invoke-virtual {v4}, Landroid/view/SurfaceView;->getHeight()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v4, v5

    invoke-virtual {v2, v3, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    iget-object v3, p0, Lc/c/a/y3/g$a;->a:Landroid/graphics/Paint;

    invoke-virtual {v1, p1, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    invoke-interface {v0, v1}, Landroid/view/SurfaceHolder;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
