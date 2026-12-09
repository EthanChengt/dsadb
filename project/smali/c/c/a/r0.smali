.class public final synthetic Lc/c/a/r0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;

.field public final synthetic c:Lc/c/a/a4/h;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;Lc/c/a/a4/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/r0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iput-object p2, p0, Lc/c/a/r0;->c:Lc/c/a/a4/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/r0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iget-object v0, p0, Lc/c/a/r0;->c:Lc/c/a/a4/h;

    const/4 v1, 0x0

    .line 1
    iput-boolean v1, p1, Lcom/didjdk/adbhelper/FastbootActivity;->u:Z

    .line 2
    iget-object v0, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 3
    invoke-virtual {p1}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    return-void
.end method
