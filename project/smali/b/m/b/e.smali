.class public Lb/m/b/e;
.super Landroidx/activity/ComponentActivity;
.source ""

# interfaces
.implements Lb/h/b/a$b;
.implements Lb/h/b/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/m/b/e$a;
    }
.end annotation


# instance fields
.field public final g:Lb/m/b/m;

.field public final h:Lb/o/h;

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:I

.field public n:Lb/e/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/e/i<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    new-instance v0, Lb/m/b/e$a;

    invoke-direct {v0, p0}, Lb/m/b/e$a;-><init>(Lb/m/b/e;)V

    .line 1
    new-instance v1, Lb/m/b/m;

    const-string v2, "callbacks == null"

    invoke-static {v0, v2}, Lb/h/b/f;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {v1, v0}, Lb/m/b/m;-><init>(Lb/m/b/o;)V

    .line 2
    iput-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    new-instance v0, Lb/o/h;

    invoke-direct {v0, p0}, Lb/o/h;-><init>(Lb/o/g;)V

    iput-object v0, p0, Lb/m/b/e;->h:Lb/o/h;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/m/b/e;->k:Z

    return-void
.end method

.method public static l(I)V
    .locals 1

    const/high16 v0, -0x10000

    and-int/2addr p0, v0

    if-nez p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Can only use lower 16 bits for requestCode"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static n(Lb/m/b/r;Lb/o/d$b;)Z
    .locals 6

    .line 1
    iget-object p0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {p0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object p0

    .line 2
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/Fragment;

    if-nez v3, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    iget-object v4, v3, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    if-nez v4, :cond_2

    const/4 v4, 0x0

    goto :goto_1

    :cond_2
    invoke-virtual {v4}, Lb/m/b/o;->h()Ljava/lang/Object;

    move-result-object v4

    :goto_1
    if-eqz v4, :cond_3

    .line 4
    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->j()Lb/m/b/r;

    move-result-object v4

    invoke-static {v4, p1}, Lb/m/b/e;->n(Lb/m/b/r;Lb/o/d$b;)Z

    move-result v4

    or-int/2addr v2, v4

    .line 5
    :cond_3
    iget-object v4, v3, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    .line 6
    iget-object v4, v4, Lb/o/h;->b:Lb/o/d$b;

    .line 7
    sget-object v5, Lb/o/d$b;->e:Lb/o/d$b;

    .line 8
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-ltz v4, :cond_4

    const/4 v4, 0x1

    goto :goto_2

    :cond_4
    const/4 v4, 0x0

    :goto_2
    if-eqz v4, :cond_0

    .line 9
    iget-object v2, v3, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    .line 10
    invoke-virtual {v2, p1}, Lb/o/h;->f(Lb/o/d$b;)V

    const/4 v2, 0x1

    goto :goto_0

    :cond_5
    return v2
.end method


# virtual methods
.method public final b(I)V
    .locals 1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    invoke-static {p1}, Lb/m/b/e;->l(I)V

    :cond_0
    return-void
.end method

.method public dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 2

    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, "Local FragmentActivity "

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, " State:"

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "  "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v1, "mCreated="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v1, p0, Lb/m/b/e;->i:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    const-string v1, " mResumed="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v1, p0, Lb/m/b/e;->j:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    const-string v1, " mStopped="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v1, p0, Lb/m/b/e;->k:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {p0}, Lb/p/a/a;->b(Lb/o/g;)Lb/p/a/a;

    move-result-object v1

    invoke-virtual {v1, v0, p2, p3, p4}, Lb/p/a/a;->a(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    .line 2
    invoke-virtual {v0, p1, p2, p3, p4}, Lb/m/b/r;->x(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    return-void
.end method

.method public final k(Landroidx/fragment/app/Fragment;)I
    .locals 4

    iget-object v0, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {v0}, Lb/e/i;->i()I

    move-result v0

    const v1, 0xfffe

    if-ge v0, v1, :cond_2

    :goto_0
    iget-object v0, p0, Lb/m/b/e;->n:Lb/e/i;

    iget v2, p0, Lb/m/b/e;->m:I

    .line 1
    iget-boolean v3, v0, Lb/e/i;->b:Z

    if-eqz v3, :cond_0

    invoke-virtual {v0}, Lb/e/i;->c()V

    :cond_0
    iget-object v3, v0, Lb/e/i;->c:[I

    iget v0, v0, Lb/e/i;->e:I

    invoke-static {v3, v0, v2}, Lb/e/d;->a([III)I

    move-result v0

    if-ltz v0, :cond_1

    .line 2
    iget v0, p0, Lb/m/b/e;->m:I

    add-int/lit8 v0, v0, 0x1

    rem-int/2addr v0, v1

    iput v0, p0, Lb/m/b/e;->m:I

    goto :goto_0

    :cond_1
    iget v0, p0, Lb/m/b/e;->m:I

    iget-object v2, p0, Lb/m/b/e;->n:Lb/e/i;

    iget-object p1, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v2, v0, p1}, Lb/e/i;->g(ILjava/lang/Object;)V

    iget p1, p0, Lb/m/b/e;->m:I

    add-int/lit8 p1, p1, 0x1

    rem-int/2addr p1, v1

    iput p1, p0, Lb/m/b/e;->m:I

    return v0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Too many pending Fragment activity results."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :goto_1
    throw p1

    :goto_2
    goto :goto_1
.end method

.method public m()Lb/m/b/r;
    .locals 1

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    return-object v0
.end method

.method public o()V
    .locals 0

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {v0}, Lb/m/b/m;->a()V

    shr-int/lit8 v0, p1, 0x10

    if-eqz v0, :cond_2

    add-int/lit8 v0, v0, -0x1

    iget-object p1, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {p1, v0}, Lb/e/i;->d(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object p2, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {p2, v0}, Lb/e/i;->h(I)V

    const-string p2, "FragmentActivity"

    if-nez p1, :cond_0

    const-string p1, "Activity result delivered for unknown Fragment."

    invoke-static {p2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-object p3, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object p3, p3, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object p3, p3, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {p3, p1}, Lb/m/b/r;->I(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object p3

    if-nez p3, :cond_1

    .line 2
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Activity result no fragment exists for who: "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Landroidx/fragment/app/Fragment;->G()V

    :goto_0
    return-void

    :cond_2
    sget v0, Lb/h/b/a;->b:I

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {v0}, Lb/m/b/m;->a()V

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0, p1}, Lb/m/b/r;->j(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 7

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v1, v0, Lb/m/b/o;->e:Lb/m/b/r;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v0, v2}, Lb/m/b/r;->c(Lb/m/b/o;Lb/m/b/k;Landroidx/fragment/app/Fragment;)V

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    const-string v1, "android:support:fragments"

    .line 2
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v1

    iget-object v2, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 3
    iget-object v2, v2, Lb/m/b/m;->a:Lb/m/b/o;

    instance-of v3, v2, Lb/o/u;

    if-eqz v3, :cond_2

    iget-object v2, v2, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v2, v1}, Lb/m/b/r;->b0(Landroid/os/Parcelable;)V

    const-string v1, "android:support:next_request_index"

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lb/m/b/e;->m:I

    const-string v1, "android:support:request_indicies"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getIntArray(Ljava/lang/String;)[I

    move-result-object v1

    const-string v2, "android:support:request_fragment_who"

    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    if-eqz v1, :cond_1

    if-eqz v2, :cond_1

    array-length v3, v1

    array-length v4, v2

    if-eq v3, v4, :cond_0

    goto :goto_1

    :cond_0
    new-instance v3, Lb/e/i;

    array-length v4, v1

    invoke-direct {v3, v4}, Lb/e/i;-><init>(I)V

    iput-object v3, p0, Lb/m/b/e;->n:Lb/e/i;

    const/4 v3, 0x0

    :goto_0
    array-length v4, v1

    if-ge v3, v4, :cond_3

    iget-object v4, p0, Lb/m/b/e;->n:Lb/e/i;

    aget v5, v1, v3

    aget-object v6, v2, v3

    invoke-virtual {v4, v5, v6}, Lb/e/i;->g(ILjava/lang/Object;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    const-string v1, "FragmentActivity"

    const-string v2, "Invalid requestCode mapping in savedInstanceState."

    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    .line 5
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you\'re still using retainNestedNonConfig()."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_3
    :goto_2
    iget-object v1, p0, Lb/m/b/e;->n:Lb/e/i;

    if-nez v1, :cond_4

    new-instance v1, Lb/e/i;

    const/16 v2, 0xa

    .line 7
    invoke-direct {v1, v2}, Lb/e/i;-><init>(I)V

    .line 8
    iput-object v1, p0, Lb/m/b/e;->n:Lb/e/i;

    iput v0, p0, Lb/m/b/e;->m:I

    :cond_4
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, Lb/m/b/e;->h:Lb/o/h;

    sget-object v0, Lb/o/d$a;->ON_CREATE:Lb/o/d$a;

    invoke-virtual {p1, v0}, Lb/o/h;->d(Lb/o/d$a;)V

    iget-object p1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 9
    iget-object p1, p1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object p1, p1, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {p1}, Lb/m/b/r;->l()V

    return-void
.end method

.method public onCreatePanelMenu(ILandroid/view/Menu;)Z
    .locals 2

    if-nez p1, :cond_0

    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result p1

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {p0}, Landroid/app/Activity;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v1

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0, p2, v1}, Lb/m/b/r;->m(Landroid/view/Menu;Landroid/view/MenuInflater;)Z

    move-result p2

    or-int/2addr p1, p2

    return p1

    .line 2
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 2
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    .line 3
    iget-object v0, v0, Lb/m/b/r;->f:Lb/m/b/p;

    .line 4
    invoke-virtual {v0, p1, p2, p3, p4}, Lb/m/b/p;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 2

    .line 6
    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 7
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    .line 8
    iget-object v0, v0, Lb/m/b/r;->f:Lb/m/b/p;

    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p1, p2, p3}, Lb/m/b/p;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 10
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public onDestroy()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0}, Lb/m/b/r;->n()V

    .line 2
    iget-object v0, p0, Lb/m/b/e;->h:Lb/o/h;

    sget-object v1, Lb/o/d$a;->ON_DESTROY:Lb/o/d$a;

    invoke-virtual {v0, v1}, Lb/o/h;->d(Lb/o/d$a;)V

    return-void
.end method

.method public onLowMemory()V
    .locals 1

    invoke-super {p0}, Landroid/app/Activity;->onLowMemory()V

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0}, Lb/m/b/r;->o()V

    return-void
.end method

.method public onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1

    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_2

    const/4 v0, 0x6

    if-eq p1, v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    iget-object p1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object p1, p1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object p1, p1, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {p1, p2}, Lb/m/b/r;->k(Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    .line 2
    :cond_2
    iget-object p1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 3
    iget-object p1, p1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object p1, p1, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {p1, p2}, Lb/m/b/r;->q(Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public onMultiWindowModeChanged(Z)V
    .locals 1

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0, p1}, Lb/m/b/r;->p(Z)V

    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 0
    .param p1    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    iget-object p1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {p1}, Lb/m/b/m;->a()V

    return-void
.end method

.method public onPanelClosed(ILandroid/view/Menu;)V
    .locals 1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0, p2}, Lb/m/b/r;->r(Landroid/view/Menu;)V

    .line 2
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onPanelClosed(ILandroid/view/Menu;)V

    return-void
.end method

.method public onPause()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/e;->j:Z

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    const/4 v1, 0x3

    .line 2
    invoke-virtual {v0, v1}, Lb/m/b/r;->v(I)V

    .line 3
    iget-object v0, p0, Lb/m/b/e;->h:Lb/o/h;

    sget-object v1, Lb/o/d$a;->ON_PAUSE:Lb/o/d$a;

    invoke-virtual {v0, v1}, Lb/o/h;->d(Lb/o/d$a;)V

    return-void
.end method

.method public onPictureInPictureModeChanged(Z)V
    .locals 1

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0, p1}, Lb/m/b/r;->t(Z)V

    return-void
.end method

.method public onPostResume()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 1
    iget-object v0, p0, Lb/m/b/e;->h:Lb/o/h;

    sget-object v1, Lb/o/d$a;->ON_RESUME:Lb/o/d$a;

    invoke-virtual {v0, v1}, Lb/o/h;->d(Lb/o/d$a;)V

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 2
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    const/4 v1, 0x0

    .line 3
    iput-boolean v1, v0, Lb/m/b/r;->t:Z

    iput-boolean v1, v0, Lb/m/b/r;->u:Z

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lb/m/b/r;->v(I)V

    return-void
.end method

.method public onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .locals 0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    .line 2
    iget-object p2, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 3
    iget-object p2, p2, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object p2, p2, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {p2, p3}, Lb/m/b/r;->u(Landroid/view/Menu;)Z

    move-result p2

    or-int/2addr p1, p2

    return p1

    .line 4
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    iget-object p2, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {p2}, Lb/m/b/m;->a()V

    shr-int/lit8 p1, p1, 0x10

    const p2, 0xffff

    and-int/2addr p1, p2

    if-eqz p1, :cond_2

    add-int/lit8 p1, p1, -0x1

    iget-object p2, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {p2, p1}, Lb/e/i;->d(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    iget-object p3, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {p3, p1}, Lb/e/i;->h(I)V

    const-string p1, "FragmentActivity"

    if-nez p2, :cond_0

    const-string p2, "Activity result delivered for unknown Fragment."

    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-object p3, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object p3, p3, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object p3, p3, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {p3, p2}, Lb/m/b/r;->I(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object p3

    if-nez p3, :cond_1

    .line 2
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Activity result no fragment exists for who: "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Landroidx/fragment/app/Fragment;->e0()V

    :cond_2
    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/m/b/e;->j:Z

    iget-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {v1}, Lb/m/b/m;->a()V

    iget-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v1, v1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v1, v1, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v1, v0}, Lb/m/b/r;->B(Z)Z

    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 4

    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 1
    :cond_0
    invoke-virtual {p0}, Lb/m/b/e;->m()Lb/m/b/r;

    move-result-object v0

    sget-object v1, Lb/o/d$b;->d:Lb/o/d$b;

    invoke-static {v0, v1}, Lb/m/b/e;->n(Lb/m/b/r;Lb/o/d$b;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lb/m/b/e;->h:Lb/o/h;

    sget-object v1, Lb/o/d$a;->ON_STOP:Lb/o/d$a;

    invoke-virtual {v0, v1}, Lb/o/h;->d(Lb/o/d$a;)V

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 3
    iget-object v0, v0, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v0, v0, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v0}, Lb/m/b/r;->c0()Landroid/os/Parcelable;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "android:support:fragments"

    .line 4
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    :cond_1
    iget-object v0, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {v0}, Lb/e/i;->i()I

    move-result v0

    if-lez v0, :cond_3

    iget v0, p0, Lb/m/b/e;->m:I

    const-string v1, "android:support:next_request_index"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {v0}, Lb/e/i;->i()I

    move-result v0

    new-array v0, v0, [I

    iget-object v1, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {v1}, Lb/e/i;->i()I

    move-result v1

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    :goto_0
    iget-object v3, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {v3}, Lb/e/i;->i()I

    move-result v3

    if-ge v2, v3, :cond_2

    iget-object v3, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {v3, v2}, Lb/e/i;->f(I)I

    move-result v3

    aput v3, v0, v2

    iget-object v3, p0, Lb/m/b/e;->n:Lb/e/i;

    invoke-virtual {v3, v2}, Lb/e/i;->j(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    const-string v2, "android:support:request_indicies"

    invoke-virtual {p1, v2, v0}, Landroid/os/Bundle;->putIntArray(Ljava/lang/String;[I)V

    const-string v0, "android:support:request_fragment_who"

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public onStart()V
    .locals 4

    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/e;->k:Z

    iget-boolean v1, p0, Lb/m/b/e;->i:Z

    const/4 v2, 0x1

    if-nez v1, :cond_0

    iput-boolean v2, p0, Lb/m/b/e;->i:Z

    iget-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 1
    iget-object v1, v1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v1, v1, Lb/m/b/o;->e:Lb/m/b/r;

    .line 2
    iput-boolean v0, v1, Lb/m/b/r;->t:Z

    iput-boolean v0, v1, Lb/m/b/r;->u:Z

    const/4 v3, 0x2

    invoke-virtual {v1, v3}, Lb/m/b/r;->v(I)V

    .line 3
    :cond_0
    iget-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {v1}, Lb/m/b/m;->a()V

    iget-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 4
    iget-object v1, v1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v1, v1, Lb/m/b/o;->e:Lb/m/b/r;

    invoke-virtual {v1, v2}, Lb/m/b/r;->B(Z)Z

    .line 5
    iget-object v1, p0, Lb/m/b/e;->h:Lb/o/h;

    sget-object v2, Lb/o/d$a;->ON_START:Lb/o/d$a;

    invoke-virtual {v1, v2}, Lb/o/h;->d(Lb/o/d$a;)V

    iget-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 6
    iget-object v1, v1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v1, v1, Lb/m/b/o;->e:Lb/m/b/r;

    .line 7
    iput-boolean v0, v1, Lb/m/b/r;->t:Z

    iput-boolean v0, v1, Lb/m/b/r;->u:Z

    const/4 v0, 0x3

    invoke-virtual {v1, v0}, Lb/m/b/r;->v(I)V

    return-void
.end method

.method public onStateNotSaved()V
    .locals 1

    iget-object v0, p0, Lb/m/b/e;->g:Lb/m/b/m;

    invoke-virtual {v0}, Lb/m/b/m;->a()V

    return-void
.end method

.method public onStop()V
    .locals 3

    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/m/b/e;->k:Z

    .line 1
    :cond_0
    invoke-virtual {p0}, Lb/m/b/e;->m()Lb/m/b/r;

    move-result-object v1

    sget-object v2, Lb/o/d$b;->d:Lb/o/d$b;

    invoke-static {v1, v2}, Lb/m/b/e;->n(Lb/m/b/r;Lb/o/d$b;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 2
    iget-object v1, p0, Lb/m/b/e;->g:Lb/m/b/m;

    .line 3
    iget-object v1, v1, Lb/m/b/m;->a:Lb/m/b/o;

    iget-object v1, v1, Lb/m/b/o;->e:Lb/m/b/r;

    .line 4
    iput-boolean v0, v1, Lb/m/b/r;->u:Z

    const/4 v0, 0x2

    invoke-virtual {v1, v0}, Lb/m/b/r;->v(I)V

    .line 5
    iget-object v0, p0, Lb/m/b/e;->h:Lb/o/h;

    sget-object v1, Lb/o/d$a;->ON_STOP:Lb/o/d$a;

    invoke-virtual {v0, v1}, Lb/o/h;->d(Lb/o/d$a;)V

    return-void
.end method

.method public p()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    return-void
.end method

.method public startActivityForResult(Landroid/content/Intent;I)V
    .locals 1
    .param p1    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    iget-boolean v0, p0, Lb/m/b/e;->l:Z

    if-nez v0, :cond_0

    const/4 v0, -0x1

    if-eq p2, v0, :cond_0

    invoke-static {p2}, Lb/m/b/e;->l(I)V

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    iget-boolean v0, p0, Lb/m/b/e;->l:Z

    if-nez v0, :cond_0

    const/4 v0, -0x1

    if-eq p2, v0, :cond_0

    invoke-static {p2}, Lb/m/b/e;->l(I)V

    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V
    .locals 1
    .param p1    # Landroid/content/IntentSender;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    const/4 v0, -0x1

    if-eq p2, v0, :cond_0

    invoke-static {p2}, Lb/m/b/e;->l(I)V

    :cond_0
    invoke-super/range {p0 .. p6}, Landroid/app/Activity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V

    return-void
.end method

.method public startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/content/IntentSender;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    const/4 v0, -0x1

    if-eq p2, v0, :cond_0

    invoke-static {p2}, Lb/m/b/e;->l(I)V

    :cond_0
    invoke-super/range {p0 .. p7}, Landroid/app/Activity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    return-void
.end method
