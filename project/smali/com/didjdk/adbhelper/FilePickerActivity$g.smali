.class public Lcom/didjdk/adbhelper/FilePickerActivity$g;
.super Landroidx/recyclerview/widget/RecyclerView$d0;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/didjdk/adbhelper/FilePickerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public t:Landroid/view/View;

.field public u:Landroid/widget/ImageView;

.field public v:Landroid/widget/TextView;

.field public w:Landroid/widget/TextView;

.field public x:Landroid/widget/TextView;

.field public y:Landroid/widget/CheckBox;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FilePickerActivity;Landroid/view/View;)V
    .locals 4

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$d0;-><init>(Landroid/view/View;)V

    iput-object p2, p0, Lcom/didjdk/adbhelper/FilePickerActivity$g;->t:Landroid/view/View;

    const v0, 0x7f090110

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$g;->u:Landroid/widget/ImageView;

    const v0, 0x7f090260

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$g;->v:Landroid/widget/TextView;

    const v0, 0x7f090261

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$g;->w:Landroid/widget/TextView;

    const v0, 0x7f090262

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$g;->x:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    const v0, 0x7f09007a

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/CheckBox;

    iput-object v0, p0, Lcom/didjdk/adbhelper/FilePickerActivity$g;->y:Landroid/widget/CheckBox;

    iget p1, p1, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    if-eqz p1, :cond_1

    const/4 v2, 0x1

    const/4 v3, 0x4

    if-eq p1, v2, :cond_0

    const/4 v2, 0x2

    if-eq p1, v2, :cond_0

    const/4 v2, 0x3

    if-eq p1, v2, :cond_0

    if-eq p1, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v3}, Landroid/widget/CheckBox;->setVisibility(I)V

    iget-object p1, p0, Lcom/didjdk/adbhelper/FilePickerActivity$g;->w:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/widget/CheckBox;->setVisibility(I)V

    :goto_0
    const p1, 0x7f0900d8

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method
