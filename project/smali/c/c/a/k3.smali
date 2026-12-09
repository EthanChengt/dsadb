.class public Lc/c/a/k3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/core/widget/NestedScrollView;

.field public final synthetic c:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;Landroidx/core/widget/NestedScrollView;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/k3;->c:Lcom/didjdk/adbhelper/FastbootActivity;

    iput-object p2, p0, Lc/c/a/k3;->b:Landroidx/core/widget/NestedScrollView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/k3;->b:Landroidx/core/widget/NestedScrollView;

    const/16 v1, 0x82

    invoke-virtual {v0, v1}, Landroidx/core/widget/NestedScrollView;->q(I)Z

    iget-object v0, p0, Lc/c/a/k3;->c:Lcom/didjdk/adbhelper/FastbootActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/FastbootActivity;->P:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->requestFocus()Z

    return-void
.end method
