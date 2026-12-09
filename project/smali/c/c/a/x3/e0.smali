.class public Lc/c/a/x3/e0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/f0;


# direct methods
.method public constructor <init>(Lc/c/a/x3/f0;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/e0;->b:Lc/c/a/x3/f0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/e0;->b:Lc/c/a/x3/f0;

    .line 1
    iget-object v0, v0, Lc/c/a/x3/f0;->X:Landroidx/core/widget/NestedScrollView;

    const/16 v1, 0x82

    .line 2
    invoke-virtual {v0, v1}, Landroidx/core/widget/NestedScrollView;->q(I)Z

    iget-object v0, p0, Lc/c/a/x3/e0;->b:Lc/c/a/x3/f0;

    .line 3
    iget-object v0, v0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    .line 4
    invoke-virtual {v0}, Landroid/widget/EditText;->requestFocus()Z

    return-void
.end method
