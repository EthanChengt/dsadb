.class public Lc/c/a/x2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/AppPickerActivity$b;

.field public final synthetic c:Lcom/didjdk/adbhelper/AppPickerActivity$a;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/AppPickerActivity$a;Lcom/didjdk/adbhelper/AppPickerActivity$b;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x2;->c:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    iput-object p2, p0, Lc/c/a/x2;->b:Lcom/didjdk/adbhelper/AppPickerActivity$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/x2;->b:Lcom/didjdk/adbhelper/AppPickerActivity$b;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    move-result p1

    iget-object v0, p0, Lc/c/a/x2;->c:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    iget-object v0, v0, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 1
    iget-object v0, v0, Lcom/didjdk/adbhelper/AppPickerActivity;->s:Ljava/util/List;

    .line 2
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/PackageInfo;

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    new-instance v1, Lc/c/a/a4/h;

    iget-object v2, p0, Lc/c/a/x2;->c:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    iget-object v2, v2, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-direct {v1, v2}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const-string v2, "\u786e\u5b9a\u8981\u5b89\u88c5 "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lc/c/a/x2;->c:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    iget-object v3, v3, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 3
    iget-object v3, v3, Lcom/didjdk/adbhelper/AppPickerActivity;->s:Ljava/util/List;

    .line 4
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/pm/PackageInfo;

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-object v3, p0, Lc/c/a/x2;->c:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    iget-object v3, v3, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-virtual {v3}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroid/content/pm/ApplicationInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " ?"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lc/c/a/a4/h;->a(Ljava/lang/CharSequence;)V

    .line 5
    iget-object p1, v1, Lc/c/a/a4/h;->g:Landroid/widget/Button;

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, Landroid/widget/Button;->setVisibility(I)V

    iget-object p1, v1, Lc/c/a/a4/h;->g:Landroid/widget/Button;

    const-string v2, "\u53d6\u6d88"

    invoke-virtual {p1, v2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v1, Lc/c/a/a4/h;->g:Landroid/widget/Button;

    new-instance v2, Lc/c/a/a4/i;

    invoke-direct {v2, v1}, Lc/c/a/a4/i;-><init>(Lc/c/a/a4/h;)V

    invoke-virtual {p1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    new-instance p1, Lc/c/a/b;

    invoke-direct {p1, p0, v1, v0}, Lc/c/a/b;-><init>(Lc/c/a/x2;Lc/c/a/a4/h;Ljava/lang/String;)V

    const-string v0, "\u786e\u5b9a"

    invoke-virtual {v1, v0, p1}, Lc/c/a/a4/h;->d(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 7
    iget-object p1, v1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
