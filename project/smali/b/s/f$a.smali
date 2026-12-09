.class public Lb/s/f$a;
.super Landroid/os/Handler;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/s/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/s/f;


# direct methods
.method public constructor <init>(Lb/s/f;)V
    .locals 0

    iput-object p1, p0, Lb/s/f$a;->a:Lb/s/f;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    iget p1, p1, Landroid/os/Message;->what:I

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lb/s/f$a;->a:Lb/s/f;

    .line 1
    iget-object v0, p1, Lb/s/f;->W:Lb/s/j;

    .line 2
    iget-object v0, v0, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    if-eqz v0, :cond_1

    .line 3
    iget-object p1, p1, Lb/s/f;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    new-instance v1, Lb/s/g;

    invoke-direct {v1, v0}, Lb/s/g;-><init>(Landroidx/preference/PreferenceGroup;)V

    .line 5
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    invoke-virtual {v0}, Landroidx/preference/PreferenceGroup;->n()V

    :cond_1
    :goto_0
    return-void
.end method
