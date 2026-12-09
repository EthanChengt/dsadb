.class public final synthetic Lc/c/a/x3/m0/r;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/m0/z;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/r;->b:Lc/c/a/x3/m0/z;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/m0/r;->b:Lc/c/a/x3/m0/z;

    .line 1
    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    .line 2
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->f:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    return-void
.end method
