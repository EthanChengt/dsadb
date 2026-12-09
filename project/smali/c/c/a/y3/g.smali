.class public Lc/c/a/y3/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/y3/h;


# direct methods
.method public constructor <init>(Lc/c/a/y3/h;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/y3/g;->b:Lc/c/a/y3/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-static {}, Landroid/os/Looper;->prepare()V

    iget-object v1, p0, Lc/c/a/y3/g;->b:Lc/c/a/y3/h;

    new-instance v2, Landroid/os/Handler;

    new-instance v3, Lc/c/a/y3/g$a;

    invoke-direct {v3, p0, v0}, Lc/c/a/y3/g$a;-><init>(Lc/c/a/y3/g;Landroid/graphics/Paint;)V

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 1
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-static {}, Landroid/os/Looper;->loop()V

    return-void
.end method
