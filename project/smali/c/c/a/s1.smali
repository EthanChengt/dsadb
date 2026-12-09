.class public final synthetic Lc/c/a/s1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/RemoteActivity;

.field public final synthetic c:Lc/c/a/a4/h;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/RemoteActivity;Lc/c/a/a4/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/s1;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    iput-object p2, p0, Lc/c/a/s1;->c:Lc/c/a/a4/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lc/c/a/s1;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v0, p0, Lc/c/a/s1;->c:Lc/c/a/a4/h;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p1, Lcom/didjdk/adbhelper/RemoteActivity;->O:Z

    iget-boolean v1, p1, Lcom/didjdk/adbhelper/RemoteActivity;->A:Z

    if-nez v1, :cond_0

    iget-object v1, p1, Lcom/didjdk/adbhelper/RemoteActivity;->J:Lc/c/a/y3/j/a;

    if-eqz v1, :cond_0

    iget-boolean v2, p1, Lcom/didjdk/adbhelper/RemoteActivity;->x:Z

    if-eqz v2, :cond_0

    const/4 v2, 0x2

    new-array v3, v2, [B

    const/16 v4, 0xa

    aput-byte v4, v3, v0

    int-to-byte v0, v2

    const/4 v2, 0x1

    aput-byte v0, v3, v2

    .line 4
    invoke-virtual {v1, v3}, Lc/c/a/y3/j/a;->a([B)V

    .line 5
    :cond_0
    iget-object v0, p1, Landroidx/activity/ComponentActivity;->f:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    .line 6
    invoke-virtual {p1}, Lcom/didjdk/adbhelper/RemoteActivity;->A()V

    return-void
.end method
