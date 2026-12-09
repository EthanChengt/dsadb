.class public Lc/c/a/f3;
.super Ljava/lang/Thread;
.source ""


# direct methods
.method public constructor <init>(Lc/c/a/g3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 0

    invoke-static {}, Landroid/os/Looper;->prepare()V

    invoke-static {}, Landroid/os/Looper;->loop()V

    return-void
.end method
