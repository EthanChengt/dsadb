.class public abstract Lb/s/f;
.super Landroidx/fragment/app/Fragment;
.source ""

# interfaces
.implements Lb/s/j$c;
.implements Lb/s/j$a;
.implements Lb/s/j$b;
.implements Landroidx/preference/DialogPreference$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/s/f$c;,
        Lb/s/f$d;,
        Lb/s/f$f;,
        Lb/s/f$e;
    }
.end annotation


# instance fields
.field public final V:Lb/s/f$c;

.field public W:Lb/s/j;

.field public X:Landroidx/recyclerview/widget/RecyclerView;

.field public Y:Z

.field public Z:Z

.field public a0:I

.field public b0:Landroid/os/Handler;

.field public final c0:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    new-instance v0, Lb/s/f$c;

    invoke-direct {v0, p0}, Lb/s/f$c;-><init>(Lb/s/f;)V

    iput-object v0, p0, Lb/s/f;->V:Lb/s/f$c;

    const v0, 0x7f0c0096

    iput v0, p0, Lb/s/f;->a0:I

    new-instance v0, Lb/s/f$a;

    invoke-direct {v0, p0}, Lb/s/f$a;-><init>(Lb/s/f;)V

    iput-object v0, p0, Lb/s/f;->b0:Landroid/os/Handler;

    new-instance v0, Lb/s/f$b;

    invoke-direct {v0, p0}, Lb/s/f$b;-><init>(Lb/s/f;)V

    iput-object v0, p0, Lb/s/f;->c0:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public abstract G0(Landroid/os/Bundle;Ljava/lang/String;)V
.end method

.method public H0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 2

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.type.automotive"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const v0, 0x7f0901cc

    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const v0, 0x7f0c0098

    const/4 v1, 0x0

    invoke-virtual {p1, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 1
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p2, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    new-instance p2, Lb/s/k;

    invoke-direct {p2, p1}, Lb/s/k;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAccessibilityDelegateCompat(Lb/t/b/u;)V

    return-object p1
.end method

.method public L(Landroid/os/Bundle;)V
    .locals 4

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->L(Landroid/os/Bundle;)V

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Activity;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x7f040216

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    if-nez v0, :cond_0

    const v0, 0x7f120116

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Activity;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    new-instance v0, Lb/s/j;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lb/s/j;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lb/s/f;->W:Lb/s/j;

    .line 1
    iput-object p0, v0, Lb/s/j;->j:Lb/s/j$b;

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/Fragment;->g:Landroid/os/Bundle;

    if-eqz v0, :cond_1

    const-string v1, "androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT"

    .line 3
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, p1, v0}, Lb/s/f;->G0(Landroid/os/Bundle;Ljava/lang/String;)V

    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object p3

    sget-object v0, Lb/s/n;->h:[I

    const/4 v1, 0x0

    const v2, 0x7f040210

    const/4 v3, 0x0

    invoke-virtual {p3, v1, v0, v2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p3

    iget v0, p0, Lb/s/f;->a0:I

    invoke-virtual {p3, v3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, p0, Lb/s/f;->a0:I

    const/4 v0, 0x1

    invoke-virtual {p3, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    const/4 v2, 0x2

    const/4 v4, -0x1

    invoke-virtual {p3, v2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    const/4 v5, 0x3

    invoke-virtual {p3, v5, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object p3

    invoke-virtual {p1, p3}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iget p3, p0, Lb/s/f;->a0:I

    invoke-virtual {p1, p3, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    const p3, 0x102003f

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    instance-of v5, p3, Landroid/view/ViewGroup;

    if-eqz v5, :cond_4

    check-cast p3, Landroid/view/ViewGroup;

    invoke-virtual {p0, p1, p3}, Lb/s/f;->H0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    if-eqz p1, :cond_3

    iput-object p1, p0, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v5, p0, Lb/s/f;->V:Lb/s/f$c;

    invoke-virtual {p1, v5}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 1
    iget-object p1, p0, Lb/s/f;->V:Lb/s/f$c;

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v3

    :cond_0
    iput v3, p1, Lb/s/f$c;->b:I

    iput-object v1, p1, Lb/s/f$c;->a:Landroid/graphics/drawable/Drawable;

    iget-object p1, p1, Lb/s/f$c;->d:Lb/s/f;

    iget-object p1, p1, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->invalidateItemDecorations()V

    if-eq v2, v4, :cond_1

    .line 3
    iget-object p1, p0, Lb/s/f;->V:Lb/s/f$c;

    .line 4
    iput v2, p1, Lb/s/f$c;->b:I

    iget-object p1, p1, Lb/s/f$c;->d:Lb/s/f;

    iget-object p1, p1, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->invalidateItemDecorations()V

    .line 5
    :cond_1
    iget-object p1, p0, Lb/s/f;->V:Lb/s/f$c;

    .line 6
    iput-boolean v0, p1, Lb/s/f$c;->c:Z

    .line 7
    iget-object p1, p0, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p3, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_2
    iget-object p1, p0, Lb/s/f;->b0:Landroid/os/Handler;

    iget-object p3, p0, Lb/s/f;->c0:Ljava/lang/Runnable;

    invoke-virtual {p1, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-object p2

    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Could not create RecyclerView"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Content has view with id attribute \'android.R.id.list_container\' that is not a ViewGroup class"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public R()V
    .locals 3

    iget-object v0, p0, Lb/s/f;->b0:Landroid/os/Handler;

    iget-object v1, p0, Lb/s/f;->c0:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v0, p0, Lb/s/f;->b0:Landroid/os/Handler;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    iget-boolean v0, p0, Lb/s/f;->Y:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, p0, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 3
    iget-object v0, p0, Lb/s/f;->W:Lb/s/j;

    .line 4
    iget-object v0, v0, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/preference/PreferenceGroup;->s()V

    .line 6
    :cond_0
    iput-object v2, p0, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    iput-boolean v1, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public b(Ljava/lang/CharSequence;)Landroidx/preference/Preference;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/preference/Preference;",
            ">(",
            "Ljava/lang/CharSequence;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Lb/s/f;->W:Lb/s/j;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 1
    :cond_0
    iget-object v0, v0, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1}, Landroidx/preference/PreferenceGroup;->H(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v1

    :goto_0
    return-object v1
.end method

.method public g0(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb/s/f;->W:Lb/s/j;

    .line 2
    iget-object v0, v0, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    if-eqz v0, :cond_0

    .line 3
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 4
    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->b(Landroid/os/Bundle;)V

    const-string v0, "android:preferences"

    .line 5
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public h0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    .line 2
    iget-object v0, p0, Lb/s/f;->W:Lb/s/j;

    .line 3
    iput-object p0, v0, Lb/s/j;->h:Lb/s/j$c;

    .line 4
    iput-object p0, v0, Lb/s/j;->i:Lb/s/j$a;

    return-void
.end method

.method public i0()V
    .locals 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    .line 2
    iget-object v0, p0, Lb/s/f;->W:Lb/s/j;

    const/4 v1, 0x0

    .line 3
    iput-object v1, v0, Lb/s/j;->h:Lb/s/j$c;

    .line 4
    iput-object v1, v0, Lb/s/j;->i:Lb/s/j$a;

    return-void
.end method

.method public j0(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    if-eqz p2, :cond_0

    const-string p1, "android:preferences"

    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 1
    iget-object p2, p0, Lb/s/f;->W:Lb/s/j;

    .line 2
    iget-object p2, p2, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2, p1}, Landroidx/preference/PreferenceGroup;->a(Landroid/os/Bundle;)V

    .line 4
    :cond_0
    iget-boolean p1, p0, Lb/s/f;->Y:Z

    if-eqz p1, :cond_1

    .line 5
    iget-object p1, p0, Lb/s/f;->W:Lb/s/j;

    .line 6
    iget-object p1, p1, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    if-eqz p1, :cond_1

    .line 7
    iget-object p2, p0, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    new-instance v0, Lb/s/g;

    invoke-direct {v0, p1}, Lb/s/g;-><init>(Landroidx/preference/PreferenceGroup;)V

    .line 9
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    invoke-virtual {p1}, Landroidx/preference/PreferenceGroup;->n()V

    :cond_1
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lb/s/f;->Z:Z

    return-void
.end method
