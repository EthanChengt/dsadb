.class public final synthetic Lc/c/a/n2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/UnlockActivity;

.field public final synthetic c:Landroid/widget/EditText;

.field public final synthetic d:Lb/b/c/i;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/UnlockActivity;Landroid/widget/EditText;Lb/b/c/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/n2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    iput-object p2, p0, Lc/c/a/n2;->c:Landroid/widget/EditText;

    iput-object p3, p0, Lc/c/a/n2;->d:Lb/b/c/i;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/n2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    iget-object v0, p0, Lc/c/a/n2;->c:Landroid/widget/EditText;

    iget-object v1, p0, Lc/c/a/n2;->d:Lb/b/c/i;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, " "

    const-string v3, ""

    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x14

    if-lt v2, v3, :cond_1

    iget-boolean v2, p1, Lcom/didjdk/adbhelper/UnlockActivity;->q:Z

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "payment"

    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 3
    new-instance v2, Ljava/lang/Thread;

    new-instance v3, Lc/c/a/m2;

    invoke-direct {v3, p1, v0, v1}, Lc/c/a/m2;-><init>(Lcom/didjdk/adbhelper/UnlockActivity;Ljava/lang/String;Lb/b/c/i;)V

    invoke-direct {v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    :cond_1
    :goto_0
    return-void
.end method
