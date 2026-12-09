.class public final synthetic Lc/c/a/a1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/MainActivity$a;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/MainActivity$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/a1;->b:Lcom/didjdk/adbhelper/MainActivity$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/c/a/a1;->b:Lcom/didjdk/adbhelper/MainActivity$a;

    .line 1
    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity$a;->a:Lcom/didjdk/adbhelper/MainActivity;

    .line 2
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->f:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    return-void
.end method
