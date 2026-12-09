.class public Lb/o/o$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/o/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public onActivityPostCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    sget-object p2, Lb/o/d$a;->ON_CREATE:Lb/o/d$a;

    invoke-static {p1, p2}, Lb/o/o;->a(Landroid/app/Activity;Lb/o/d$a;)V

    return-void
.end method

.method public onActivityPostResumed(Landroid/app/Activity;)V
    .locals 1

    sget-object v0, Lb/o/d$a;->ON_RESUME:Lb/o/d$a;

    invoke-static {p1, v0}, Lb/o/o;->a(Landroid/app/Activity;Lb/o/d$a;)V

    return-void
.end method

.method public onActivityPostStarted(Landroid/app/Activity;)V
    .locals 1

    sget-object v0, Lb/o/d$a;->ON_START:Lb/o/d$a;

    invoke-static {p1, v0}, Lb/o/o;->a(Landroid/app/Activity;Lb/o/d$a;)V

    return-void
.end method

.method public onActivityPreDestroyed(Landroid/app/Activity;)V
    .locals 1

    sget-object v0, Lb/o/d$a;->ON_DESTROY:Lb/o/d$a;

    invoke-static {p1, v0}, Lb/o/o;->a(Landroid/app/Activity;Lb/o/d$a;)V

    return-void
.end method

.method public onActivityPrePaused(Landroid/app/Activity;)V
    .locals 1

    sget-object v0, Lb/o/d$a;->ON_PAUSE:Lb/o/d$a;

    invoke-static {p1, v0}, Lb/o/o;->a(Landroid/app/Activity;Lb/o/d$a;)V

    return-void
.end method

.method public onActivityPreStopped(Landroid/app/Activity;)V
    .locals 1

    sget-object v0, Lb/o/d$a;->ON_STOP:Lb/o/d$a;

    invoke-static {p1, v0}, Lb/o/o;->a(Landroid/app/Activity;Lb/o/d$a;)V

    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method
