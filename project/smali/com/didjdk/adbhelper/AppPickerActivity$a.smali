.class public Lcom/didjdk/adbhelper/AppPickerActivity$a;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/didjdk/adbhelper/AppPickerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lcom/didjdk/adbhelper/AppPickerActivity$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lcom/didjdk/adbhelper/AppPickerActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/AppPickerActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 1
    iget-object v0, v0, Lcom/didjdk/adbhelper/AppPickerActivity;->s:Ljava/util/List;

    .line 2
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public e(Landroidx/recyclerview/widget/RecyclerView$d0;I)V
    .locals 3

    check-cast p1, Lcom/didjdk/adbhelper/AppPickerActivity$b;

    .line 1
    iget-object v0, p0, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 2
    iget-object v0, v0, Lcom/didjdk/adbhelper/AppPickerActivity;->s:Ljava/util/List;

    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/content/pm/PackageInfo;

    iget-object v0, p0, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-static {v0}, Lc/b/a/b;->f(Lb/m/b/e;)Lc/b/a/i;

    move-result-object v0

    iget-object v1, p2, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-object v2, p0, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-virtual {v2}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/pm/ApplicationInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    .line 4
    invoke-virtual {v0}, Lc/b/a/i;->l()Lc/b/a/h;

    move-result-object v0

    .line 5
    invoke-virtual {v0, v1}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object v0

    sget-object v1, Lc/b/a/m/u/k;->a:Lc/b/a/m/u/k;

    invoke-static {v1}, Lc/b/a/q/f;->r(Lc/b/a/m/u/k;)Lc/b/a/q/f;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object v0

    .line 6
    iget-object v1, p1, Lcom/didjdk/adbhelper/AppPickerActivity$b;->u:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Lc/b/a/h;->x(Landroid/widget/ImageView;)Lc/b/a/q/j/i;

    iget-object v0, p1, Lcom/didjdk/adbhelper/AppPickerActivity$b;->w:Landroid/widget/TextView;

    iget-object v1, p2, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-object v2, p0, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-virtual {v2}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/pm/ApplicationInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lcom/didjdk/adbhelper/AppPickerActivity$b;->v:Landroid/widget/TextView;

    iget-object p2, p2, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public f(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$d0;
    .locals 1

    const p2, 0x7f0c0053

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, p2, p1, v0}, Lc/a/a/a/a;->b(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lcom/didjdk/adbhelper/AppPickerActivity$b;

    invoke-direct {p2, p1}, Lcom/didjdk/adbhelper/AppPickerActivity$b;-><init>(Landroid/view/View;)V

    iget-object p1, p2, Lcom/didjdk/adbhelper/AppPickerActivity$b;->t:Landroid/view/View;

    new-instance v0, Lc/c/a/x2;

    invoke-direct {v0, p0, p2}, Lc/c/a/x2;-><init>(Lcom/didjdk/adbhelper/AppPickerActivity$a;Lcom/didjdk/adbhelper/AppPickerActivity$b;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p2
.end method
