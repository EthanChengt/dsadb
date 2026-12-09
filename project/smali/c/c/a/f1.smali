.class public final synthetic Lc/c/a/f1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Landroidx/drawerlayout/widget/DrawerLayout;


# direct methods
.method public synthetic constructor <init>(Landroidx/drawerlayout/widget/DrawerLayout;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/f1;->b:Landroidx/drawerlayout/widget/DrawerLayout;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/c/a/f1;->b:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 1
    sget v0, Lcom/didjdk/adbhelper/MainActivity;->M:I

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroidx/drawerlayout/widget/DrawerLayout;->c(Z)V

    return-void
.end method
