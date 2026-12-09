.class public Lc/c/a/l3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FilePickerActivity$g;

.field public final synthetic c:Lcom/didjdk/adbhelper/FilePickerActivity$f;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FilePickerActivity$f;Lcom/didjdk/adbhelper/FilePickerActivity$g;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iput-object p2, p0, Lc/c/a/l3;->b:Lcom/didjdk/adbhelper/FilePickerActivity$g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lc/c/a/l3;->b:Lcom/didjdk/adbhelper/FilePickerActivity$g;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    move-result p1

    iget-object v0, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 1
    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    .line 2
    aget-object v0, v0, p1

    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v1, v1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 3
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    new-instance v0, Ljava/io/File;

    iget-object v2, v1, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, v1, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    invoke-virtual {v1}, Lcom/didjdk/adbhelper/FilePickerActivity;->B()V

    iget-object v0, v1, Lcom/didjdk/adbhelper/FilePickerActivity;->t:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 4
    iget-object v0, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 5
    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity;->z:Ljava/util/ArrayList;

    add-int/lit8 p1, p1, 0x5

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_0
    iget-object v1, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v1, v1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    iget v2, v1, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_1

    new-instance p1, Lc/c/a/a4/h;

    invoke-direct {p1, v1}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v2, v2, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    const v3, 0x7f110128

    invoke-virtual {v2, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "?"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    iget-object v1, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v1, v1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    const v2, 0x7f110035

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    iget-object v1, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v1, v1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    const v2, 0x7f1100bf

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v1, p1, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    new-instance v2, Lc/c/a/l3$a;

    invoke-direct {v2, p0, v0}, Lc/c/a/l3$a;-><init>(Lc/c/a/l3;Ljava/io/File;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    goto :goto_0

    :cond_1
    const/4 v3, 0x4

    if-ne v2, v3, :cond_2

    .line 8
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    iget-object v1, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v1, v1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-static {v1}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "last_used_directory"

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v4, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v4, v4, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    iget v4, v4, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v4, v4, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 9
    iget-object v4, v4, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    .line 10
    invoke-interface {v1, v2, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string v1, "selectedFile_return"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-virtual {v0, v3, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    iget-object p1, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object p1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    goto :goto_0

    .line 11
    :cond_2
    iget-object v0, v1, Lcom/didjdk/adbhelper/FilePickerActivity;->y:Landroid/util/SparseBooleanArray;

    .line 12
    invoke-virtual {v0, p1}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    iget-object v0, p0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->d(I)V

    :goto_0
    return-void
.end method
