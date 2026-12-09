.class public final synthetic Lc/c/a/p1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/RemoteActivity;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/RemoteActivity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/p1;->a:Lcom/didjdk/adbhelper/RemoteActivity;

    iput-object p2, p0, Lc/c/a/p1;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/c/a/p1;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 7

    iget-object v0, p0, Lc/c/a/p1;->a:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v1, p0, Lc/c/a/p1;->b:Ljava/lang/String;

    iget-object v2, p0, Lc/c/a/p1;->c:Ljava/lang/String;

    .line 1
    iget-object v3, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v3, v0, Lcom/didjdk/adbhelper/RemoteActivity;->D:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v3, 0x0

    if-eqz p1, :cond_0

    new-instance p1, Ljava/io/File;

    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lc/b/a/b;->f(Lb/m/b/e;)Lc/b/a/i;

    move-result-object v4

    .line 2
    invoke-virtual {v4}, Lc/b/a/i;->l()Lc/b/a/h;

    move-result-object v4

    .line 3
    invoke-virtual {v4, p1}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object p1

    const/4 v4, 0x1

    .line 4
    invoke-virtual {p1, v4}, Lc/b/a/q/a;->n(Z)Lc/b/a/q/a;

    move-result-object p1

    check-cast p1, Lc/b/a/h;

    sget-object v5, Lc/b/a/m/u/k;->a:Lc/b/a/m/u/k;

    invoke-virtual {p1, v5}, Lc/b/a/q/a;->d(Lc/b/a/m/u/k;)Lc/b/a/q/a;

    move-result-object p1

    check-cast p1, Lc/b/a/h;

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v5, Lc/b/a/m/w/g/i;->b:Lc/b/a/m/n;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v5, v6}, Lc/b/a/q/a;->l(Lc/b/a/m/n;Ljava/lang/Object;)Lc/b/a/q/a;

    move-result-object p1

    .line 6
    check-cast p1, Lc/b/a/h;

    iget-object v5, v0, Lcom/didjdk/adbhelper/RemoteActivity;->U:Landroid/widget/ImageView;

    invoke-virtual {v5}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    invoke-virtual {p1, v5}, Lc/b/a/q/a;->i(Landroid/graphics/drawable/Drawable;)Lc/b/a/q/a;

    move-result-object p1

    check-cast p1, Lc/b/a/h;

    iget-object v5, v0, Lcom/didjdk/adbhelper/RemoteActivity;->U:Landroid/widget/ImageView;

    invoke-virtual {p1, v5}, Lc/b/a/h;->x(Landroid/widget/ImageView;)Lc/b/a/q/j/i;

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->K:Lc/c/a/r3;

    invoke-virtual {p1, v2}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->M:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    invoke-virtual {p1, v3, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    iget-boolean p1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->E:Z

    if-nez p1, :cond_0

    invoke-static {v1}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    if-eqz p1, :cond_0

    iput-boolean v4, v0, Lcom/didjdk/adbhelper/RemoteActivity;->E:Z

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    iget-object v4, v0, Lcom/didjdk/adbhelper/RemoteActivity;->U:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, v2, v4}, Lcom/didjdk/adbhelper/RemoteActivity;->z(IILandroid/view/View;)V

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    :cond_0
    return v3
.end method
