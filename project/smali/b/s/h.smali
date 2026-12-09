.class public Lb/s/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroidx/preference/Preference$d;


# instance fields
.field public final synthetic a:Landroidx/preference/PreferenceGroup;

.field public final synthetic b:Lb/s/g;


# direct methods
.method public constructor <init>(Lb/s/g;Landroidx/preference/PreferenceGroup;)V
    .locals 0

    iput-object p1, p0, Lb/s/h;->b:Lb/s/g;

    iput-object p2, p0, Lb/s/h;->a:Landroidx/preference/PreferenceGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;)Z
    .locals 2

    iget-object p1, p0, Lb/s/h;->a:Landroidx/preference/PreferenceGroup;

    const v0, 0x7fffffff

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->L(I)V

    iget-object p1, p0, Lb/s/h;->b:Lb/s/g;

    .line 1
    iget-object v0, p1, Lb/s/g;->g:Landroid/os/Handler;

    iget-object v1, p1, Lb/s/g;->h:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v0, p1, Lb/s/g;->g:Landroid/os/Handler;

    iget-object p1, p1, Lb/s/g;->h:Ljava/lang/Runnable;

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 2
    iget-object p1, p0, Lb/s/h;->a:Landroidx/preference/PreferenceGroup;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1
.end method
