.class public Lcom/didjdk/adbhelper/FilePickerActivity$f;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/didjdk/adbhelper/FilePickerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lcom/didjdk/adbhelper/FilePickerActivity$g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lcom/didjdk/adbhelper/FilePickerActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FilePickerActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 1
    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    if-eqz v0, :cond_0

    .line 2
    array-length v0, v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 9

    check-cast p1, Lcom/didjdk/adbhelper/FilePickerActivity$g;

    .line 1
    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 2
    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity;->v:[Ljava/io/File;

    .line 3
    aget-object v0, v0, p2

    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    iget-object v1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$g;->u:Landroid/widget/ImageView;

    const v3, 0x7f0800ec

    goto :goto_1

    :cond_0
    iget-object v1, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    iget v3, v1, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    const/4 v4, 0x3

    if-ne v3, v4, :cond_2

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    .line 4
    invoke-virtual {v1}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v1, v3, v2}, Landroid/content/pm/PackageManager;->getPackageArchiveInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v4

    if-eqz v4, :cond_1

    iget-object v4, v4, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iput-object v3, v4, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    iput-object v3, v4, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    :try_start_0
    invoke-virtual {v4, v1}, Landroid/content/pm/ApplicationInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_1
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v3, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-static {v3}, Lc/b/a/b;->f(Lb/m/b/e;)Lc/b/a/i;

    move-result-object v3

    .line 6
    invoke-virtual {v3}, Lc/b/a/i;->l()Lc/b/a/h;

    move-result-object v3

    .line 7
    invoke-virtual {v3, v1}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object v1

    sget-object v3, Lc/b/a/m/u/k;->a:Lc/b/a/m/u/k;

    invoke-static {v3}, Lc/b/a/q/f;->r(Lc/b/a/m/u/k;)Lc/b/a/q/f;

    move-result-object v3

    invoke-virtual {v1, v3}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object v1

    const v3, 0x7f080086

    .line 8
    invoke-virtual {v1, v3}, Lc/b/a/q/a;->e(I)Lc/b/a/q/a;

    move-result-object v1

    check-cast v1, Lc/b/a/h;

    iget-object v3, p1, Lcom/didjdk/adbhelper/FilePickerActivity$g;->u:Landroid/widget/ImageView;

    invoke-virtual {v1, v3}, Lc/b/a/h;->x(Landroid/widget/ImageView;)Lc/b/a/q/j/i;

    goto :goto_2

    :cond_2
    iget-object v1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$g;->u:Landroid/widget/ImageView;

    const v3, 0x7f080085

    :goto_1
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    :goto_2
    iget-object v1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$g;->v:Landroid/widget/TextView;

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$g;->w:Landroid/widget/TextView;

    iget-object v3, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 9
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_1
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-eqz v4, :cond_3

    iget v0, v3, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    if-nez v0, :cond_7

    const v0, 0x7f110074

    invoke-virtual {v3, v0}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_4

    :cond_3
    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    const-wide/32 v5, 0x40000000

    const-string v0, "%.2f"

    const/4 v7, 0x0

    cmp-long v8, v3, v5

    if-ltz v8, :cond_4

    :try_start_2
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    new-array v2, v2, [Ljava/lang/Object;

    long-to-float v3, v3

    const/high16 v4, 0x4e800000

    div-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    aput-object v3, v2, v7

    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " GB"

    goto :goto_3

    :cond_4
    const-wide/32 v5, 0x100000

    cmp-long v8, v3, v5

    if-ltz v8, :cond_5

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    new-array v2, v2, [Ljava/lang/Object;

    long-to-float v3, v3

    const/high16 v4, 0x49800000    # 1048576.0f

    div-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    aput-object v3, v2, v7

    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " MB"

    goto :goto_3

    :cond_5
    const-wide/16 v5, 0x400

    cmp-long v8, v3, v5

    if-ltz v8, :cond_6

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    new-array v2, v2, [Ljava/lang/Object;

    long-to-float v3, v3

    const/high16 v4, 0x44800000    # 1024.0f

    div-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    aput-object v3, v2, v7

    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " KB"

    goto :goto_3

    :cond_6
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "%.0f"

    new-array v2, v2, [Ljava/lang/Object;

    long-to-float v3, v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    aput-object v3, v2, v7

    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " B"

    :goto_3
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_4

    :catch_1
    :cond_7
    const-string v0, ""

    .line 10
    :goto_4
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$g;->y:Landroid/widget/CheckBox;

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 11
    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity;->y:Landroid/util/SparseBooleanArray;

    .line 12
    invoke-virtual {v0, p2}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/CheckBox;->setChecked(Z)V

    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 1

    const p2, 0x7f0c0059

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, p2, p1, v0}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lcom/didjdk/adbhelper/FilePickerActivity$g;

    iget-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {p2, v0, p1}, Lcom/didjdk/adbhelper/FilePickerActivity$g;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity;Landroid/view/View;)V

    iget-object p1, p2, Lcom/didjdk/adbhelper/FilePickerActivity$g;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/l3;

    invoke-direct {v0, p0, p2}, Lc/c/a/l3;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity$f;Lcom/didjdk/adbhelper/FilePickerActivity$g;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p2, Lcom/didjdk/adbhelper/FilePickerActivity$g;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/x0;

    invoke-direct {v0, p2}, Lc/c/a/x0;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity$g;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    iget-object p1, p2, Lcom/didjdk/adbhelper/FilePickerActivity$g;->y:Landroid/widget/CheckBox;

    new-instance v0, Lc/c/a/w0;

    invoke-direct {v0, p0, p2}, Lc/c/a/w0;-><init>(Lcom/didjdk/adbhelper/FilePickerActivity$f;Lcom/didjdk/adbhelper/FilePickerActivity$g;)V

    invoke-virtual {p1, v0}, Landroid/widget/CheckBox;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p2
.end method
