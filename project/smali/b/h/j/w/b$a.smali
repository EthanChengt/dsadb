.class public Lb/h/j/w/b$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/h/j/w/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final e:Lb/h/j/w/b$a;

.field public static final f:Lb/h/j/w/b$a;

.field public static final g:Lb/h/j/w/b$a;

.field public static final h:Lb/h/j/w/b$a;

.field public static final i:Lb/h/j/w/b$a;

.field public static final j:Lb/h/j/w/b$a;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:I

.field public final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lb/h/j/w/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lb/h/j/w/d;


# direct methods
.method public static constructor <clinit>()V
    .locals 6

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    new-instance v1, Lb/h/j/w/b$a;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lb/h/j/w/b$a;-><init>(ILjava/lang/CharSequence;)V

    sput-object v1, Lb/h/j/w/b$a;->e:Lb/h/j/w/b$a;

    new-instance v1, Lb/h/j/w/b$a;

    const/4 v2, 0x2

    invoke-direct {v1, v2, v3}, Lb/h/j/w/b$a;-><init>(ILjava/lang/CharSequence;)V

    sput-object v1, Lb/h/j/w/b$a;->f:Lb/h/j/w/b$a;

    const/16 v1, 0x15

    if-lt v0, v1, :cond_0

    .line 1
    new-instance v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    const/4 v4, 0x4

    invoke-direct {v2, v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_0
    const/16 v2, 0x8

    if-lt v0, v1, :cond_1

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 2
    :cond_1
    new-instance v2, Lb/h/j/w/b$a;

    const/16 v4, 0x10

    invoke-direct {v2, v4, v3}, Lb/h/j/w/b$a;-><init>(ILjava/lang/CharSequence;)V

    sput-object v2, Lb/h/j/w/b$a;->g:Lb/h/j/w/b$a;

    const/16 v2, 0x20

    if-lt v0, v1, :cond_2

    .line 3
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_2
    const/16 v2, 0x40

    if-lt v0, v1, :cond_3

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_3
    const/16 v2, 0x80

    if-lt v0, v1, :cond_4

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_4
    const/16 v2, 0x100

    if-lt v0, v1, :cond_5

    .line 4
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_5
    const/16 v2, 0x200

    if-lt v0, v1, :cond_6

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_6
    const/16 v2, 0x400

    if-lt v0, v1, :cond_7

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_7
    const/16 v2, 0x800

    if-lt v0, v1, :cond_8

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_8
    const/16 v2, 0x1000

    if-lt v0, v1, :cond_9

    .line 5
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_9
    const/16 v2, 0x2000

    if-lt v0, v1, :cond_a

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_a
    const/16 v2, 0x4000

    if-lt v0, v1, :cond_b

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_b
    const v2, 0x8000

    if-lt v0, v1, :cond_c

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_c
    const/high16 v2, 0x10000

    if-lt v0, v1, :cond_d

    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_d
    const/high16 v2, 0x20000

    if-lt v0, v1, :cond_e

    .line 6
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 7
    :cond_e
    new-instance v2, Lb/h/j/w/b$a;

    const/high16 v4, 0x40000

    invoke-direct {v2, v4, v3}, Lb/h/j/w/b$a;-><init>(ILjava/lang/CharSequence;)V

    sput-object v2, Lb/h/j/w/b$a;->h:Lb/h/j/w/b$a;

    new-instance v2, Lb/h/j/w/b$a;

    const/high16 v4, 0x80000

    invoke-direct {v2, v4, v3}, Lb/h/j/w/b$a;-><init>(ILjava/lang/CharSequence;)V

    sput-object v2, Lb/h/j/w/b$a;->i:Lb/h/j/w/b$a;

    new-instance v2, Lb/h/j/w/b$a;

    const/high16 v4, 0x100000

    invoke-direct {v2, v4, v3}, Lb/h/j/w/b$a;-><init>(ILjava/lang/CharSequence;)V

    sput-object v2, Lb/h/j/w/b$a;->j:Lb/h/j/w/b$a;

    const/high16 v2, 0x200000

    if-lt v0, v1, :cond_f

    .line 8
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_f
    const/16 v2, 0x17

    if-lt v0, v2, :cond_10

    .line 9
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SHOW_ON_SCREEN:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_0

    :cond_10
    move-object v4, v3

    :goto_0
    const v5, 0x1020036

    if-lt v0, v1, :cond_11

    if-nez v4, :cond_11

    .line 10
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v5, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_11
    if-lt v0, v2, :cond_12

    .line 11
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_TO_POSITION:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_1

    :cond_12
    move-object v4, v3

    :goto_1
    const v5, 0x1020037

    if-lt v0, v1, :cond_13

    if-nez v4, :cond_13

    .line 12
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v5, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_13
    if-lt v0, v2, :cond_14

    .line 13
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_UP:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_2

    :cond_14
    move-object v4, v3

    :goto_2
    const v5, 0x1020038

    if-lt v0, v1, :cond_15

    if-nez v4, :cond_15

    .line 14
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v5, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_15
    if-lt v0, v2, :cond_16

    .line 15
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_LEFT:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_3

    :cond_16
    move-object v4, v3

    :goto_3
    const v5, 0x1020039

    if-lt v0, v1, :cond_17

    if-nez v4, :cond_17

    .line 16
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v5, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_17
    if-lt v0, v2, :cond_18

    .line 17
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_DOWN:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_4

    :cond_18
    move-object v4, v3

    :goto_4
    const v5, 0x102003a

    if-lt v0, v1, :cond_19

    if-nez v4, :cond_19

    .line 18
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v5, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_19
    if-lt v0, v2, :cond_1a

    .line 19
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_RIGHT:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_5

    :cond_1a
    move-object v4, v3

    :goto_5
    const v5, 0x102003b

    if-lt v0, v1, :cond_1b

    if-nez v4, :cond_1b

    .line 20
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v5, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_1b
    if-lt v0, v2, :cond_1c

    .line 21
    sget-object v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_CONTEXT_CLICK:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_6

    :cond_1c
    move-object v2, v3

    :goto_6
    const v4, 0x102003c

    if-lt v0, v1, :cond_1d

    if-nez v2, :cond_1d

    .line 22
    new-instance v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v2, v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_1d
    const/16 v2, 0x18

    if-lt v0, v2, :cond_1e

    .line 23
    sget-object v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SET_PROGRESS:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_7

    :cond_1e
    move-object v2, v3

    :goto_7
    const v4, 0x102003d

    if-lt v0, v1, :cond_1f

    if-nez v2, :cond_1f

    .line 24
    new-instance v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v2, v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_1f
    const/16 v2, 0x1a

    if-lt v0, v2, :cond_20

    .line 25
    sget-object v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_MOVE_WINDOW:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_8

    :cond_20
    move-object v2, v3

    :goto_8
    const v4, 0x1020042

    if-lt v0, v1, :cond_21

    if-nez v2, :cond_21

    .line 26
    new-instance v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v2, v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_21
    const/16 v2, 0x1c

    if-lt v0, v2, :cond_22

    .line 27
    sget-object v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SHOW_TOOLTIP:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_9

    :cond_22
    move-object v4, v3

    :goto_9
    const v5, 0x1020044

    if-lt v0, v1, :cond_23

    if-nez v4, :cond_23

    .line 28
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v4, v5, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_23
    if-lt v0, v2, :cond_24

    .line 29
    sget-object v2, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_HIDE_TOOLTIP:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    goto :goto_a

    :cond_24
    move-object v2, v3

    :goto_a
    const v4, 0x1020045

    if-lt v0, v1, :cond_25

    if-nez v2, :cond_25

    .line 30
    new-instance v0, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {v0, v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    :cond_25
    return-void
.end method

.method public constructor <init>(ILjava/lang/CharSequence;)V
    .locals 6

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move v2, p1

    invoke-direct/range {v0 .. v5}, Lb/h/j/w/b$a;-><init>(Ljava/lang/Object;ILjava/lang/CharSequence;Lb/h/j/w/d;Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;ILjava/lang/CharSequence;Lb/h/j/w/d;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "I",
            "Ljava/lang/CharSequence;",
            "Lb/h/j/w/d;",
            "Ljava/lang/Class<",
            "+",
            "Lb/h/j/w/d$a;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Lb/h/j/w/b$a;->b:I

    iput-object p4, p0, Lb/h/j/w/b$a;->d:Lb/h/j/w/d;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x15

    if-lt p1, p4, :cond_0

    new-instance p1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-direct {p1, p2, p3}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lb/h/j/w/b$a;->a:Ljava/lang/Object;

    iput-object p5, p0, Lb/h/j/w/b$a;->c:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lb/h/j/w/b$a;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->getId()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
