.class public final synthetic Lc/c/a/z;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;

.field public final synthetic c:Landroid/content/SharedPreferences;

.field public final synthetic d:Lc/c/a/a4/h;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;Landroid/content/SharedPreferences;Lc/c/a/a4/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/z;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iput-object p2, p0, Lc/c/a/z;->c:Landroid/content/SharedPreferences;

    iput-object p3, p0, Lc/c/a/z;->d:Lc/c/a/a4/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lc/c/a/z;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iget-object v0, p0, Lc/c/a/z;->c:Landroid/content/SharedPreferences;

    iget-object v1, p0, Lc/c/a/z;->d:Lc/c/a/a4/h;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-object v2, v1, Lc/c/a/a4/h;->d:Landroid/widget/CheckBox;

    invoke-virtual {v2}, Landroid/widget/CheckBox;->isChecked()Z

    move-result v2

    const/4 v3, 0x1

    xor-int/2addr v2, v3

    const-string v4, "show_fastboot_dialog"

    invoke-interface {v0, v4, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    iput-boolean v3, p1, Lcom/didjdk/adbhelper/FastbootActivity;->u:Z

    invoke-virtual {p1}, Lcom/didjdk/adbhelper/FastbootActivity;->D()V

    .line 3
    iget-object p1, v1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
