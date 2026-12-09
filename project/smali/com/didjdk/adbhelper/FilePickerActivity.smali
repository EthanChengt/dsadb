.class public Lcom/didjdk/adbhelper/FilePickerActivity;
.super Lc/c/a/y2;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/didjdk/adbhelper/FilePickerActivity$f;,
        Lcom/didjdk/adbhelper/FilePickerActivity$g;
    }
.end annotation


# static fields
.field public static final synthetic B:I


# instance fields
.field public final A:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public q:I

.field public r:Z

.field public s:Landroid/widget/TextView;

.field public t:Landroidx/recyclerview/widget/RecyclerView;

.field public u:Lcom/didjdk/adbhelper/FilePickerActivity$f;

.field public v:[Ljava/io/File;

.field public w:Ljava/lang/String;

.field public x:Ljava/io/File;

.field public final y:Landroid/util/SparseBooleanArray;

.field public final z:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/c/a/y2;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->r:Z

    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->y:Landroid/util/SparseBooleanArray;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->z:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->A:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    sget-object v0, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    invoke-static {v0}, Ljava/text/Collator;->getInstance(Ljava/util/Locale;)Ljava/text/Collator;

    move-result-object v0

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    new-instance v2, Lcom/didjdk/adbhelper/FilePickerActivity$d;

    invoke-direct {v2, p0, v0}, Lcom/didjdk/adbhelper/FilePickerActivity$d;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity;Ljava/text/Collator;)V

    invoke-static {v1, v2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    new-instance v1, Lcom/didjdk/adbhelper/FilePickerActivity$e;

    invoke-direct {v1, p0}, Lcom/didjdk/adbhelper/FilePickerActivity$e;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity;)V

    invoke-static {v0, v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    return-void
.end method

.method public final B()V
    .locals 2

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    :cond_0
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->y:Landroid/util/SparseBooleanArray;

    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->clear()V

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->x()V

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->s:Landroid/widget/TextView;

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->A()V

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->u:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    .line 1
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    return-void
.end method

.method public onBackPressed()V
    .locals 2

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const/4 v1, -0x1

    invoke-virtual {p0, v1, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->f:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->y()V

    :goto_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NonConstantResourceId"
        }
    .end annotation

    iget-boolean v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->r:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f090285

    if-eq p1, v0, :cond_2

    const v0, 0x7f09028b

    if-eq p1, v0, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->y()V

    goto/16 :goto_2

    :cond_2
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    invoke-static {p0}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "last_used_directory"

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    if-eqz v0, :cond_5

    const-string v1, "currentDirectory_return"

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v0, v3, :cond_3

    if-eq v0, v2, :cond_4

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v3, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :cond_4
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v2, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    goto :goto_1

    :cond_5
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->A:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    array-length v2, v2

    if-ge v1, v2, :cond_7

    iget-object v2, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->y:Landroid/util/SparseBooleanArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v2

    if-eqz v2, :cond_6

    iget-object v2, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->A:Ljava/util/ArrayList;

    iget-object v3, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    aget-object v3, v3, v1

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_7
    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->A:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x5

    if-le v1, v2, :cond_8

    invoke-static {p0}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_8

    const-string p1, "\u672a\u89e3\u9501\u9ad8\u7ea7\u529f\u80fd\u6700\u591a\u9009\u62e95\u9879"

    invoke-static {p0, p1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    return-void

    :cond_8
    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->A:Ljava/util/ArrayList;

    const-string v2, "selectedFiles_return"

    invoke-virtual {p1, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :goto_2
    return-void
.end method

.method public native onCreate(Landroid/os/Bundle;)V
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x102002c

    if-ne v0, v1, :cond_0

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const/4 v1, -0x1

    invoke-virtual {p0, v1, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 0

    const/4 p2, 0x1

    if-eq p1, p2, :cond_0

    goto :goto_0

    :cond_0
    array-length p1, p3

    if-lez p1, :cond_1

    const/4 p1, 0x0

    aget p1, p3, p1

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->z()V

    goto :goto_0

    :cond_1
    const p1, 0x7f1100ba

    invoke-virtual {p0, p1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_0
    return-void
.end method

.method public final x()V
    .locals 3

    iget v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    sget-object v1, Lc/c/a/y0;->a:Lc/c/a/y0;

    invoke-virtual {v0, v1}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    goto :goto_0

    :cond_1
    new-instance v0, Lcom/didjdk/adbhelper/FilePickerActivity$b;

    invoke-direct {v0, p0}, Lcom/didjdk/adbhelper/FilePickerActivity$b;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity;)V

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    new-instance v2, Lcom/didjdk/adbhelper/FilePickerActivity$c;

    invoke-direct {v2, p0, v0}, Lcom/didjdk/adbhelper/FilePickerActivity$c;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity;Ljava/io/FileFilter;)V

    invoke-virtual {v1, v2}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    new-instance v1, Lcom/didjdk/adbhelper/FilePickerActivity$a;

    invoke-direct {v1, p0}, Lcom/didjdk/adbhelper/FilePickerActivity$a;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity;)V

    invoke-virtual {v0, v1}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    sget-object v1, Lc/c/a/z0;->a:Lc/c/a/z0;

    invoke-virtual {v0, v1}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    :goto_0
    return-void
.end method

.method public final y()V
    .locals 3

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->r:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->B()V

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->z:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_1

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->t:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->z:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->z:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_1
    :goto_0
    return-void
.end method

.method public final z()V
    .locals 3

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->x:Ljava/io/File;

    invoke-static {p0}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "last_used_directory"

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_0
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->s:Landroid/widget/TextView;

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->r:Z

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->x()V

    invoke-virtual {p0}, Lcom/didjdk/adbhelper/FilePickerActivity;->A()V

    const v1, 0x7f0901c8

    invoke-virtual {p0, v1}, Lb/b/c/j;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->t:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    const/4 v2, 0x0

    .line 1
    invoke-direct {v1, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(IZ)V

    .line 2
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->t:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    new-instance v0, Lcom/didjdk/adbhelper/FilePickerActivity$f;

    invoke-direct {v0, p0}, Lcom/didjdk/adbhelper/FilePickerActivity$f;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->u:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->t:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity;->u:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    .line 3
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    return-void
.end method
