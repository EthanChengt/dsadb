.class public final synthetic Lc/c/a/x3/m0/s;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/m0/z;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lc/c/a/a4/g;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;Ljava/util/List;Lc/c/a/a4/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/s;->a:Lc/c/a/x3/m0/z;

    iput-object p2, p0, Lc/c/a/x3/m0/s;->b:Ljava/util/List;

    iput-object p3, p0, Lc/c/a/x3/m0/s;->c:Lc/c/a/a4/g;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 5

    iget-object v0, p0, Lc/c/a/x3/m0/s;->a:Lc/c/a/x3/m0/z;

    iget-object v1, p0, Lc/c/a/x3/m0/s;->b:Ljava/util/List;

    iget-object v2, p0, Lc/c/a/x3/m0/s;->c:Lc/c/a/a4/g;

    .line 1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v4, 0x7f110121

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/a4/d;

    iget-object v1, v1, Lc/c/a/a4/d;->b:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v1, 0x7f110147

    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    add-int/lit8 p1, p1, 0x2

    invoke-virtual {v0, v1, p1}, Lc/c/a/x3/m0/z;->J0(Ljava/lang/String;I)V

    .line 2
    iget-object p1, v2, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
