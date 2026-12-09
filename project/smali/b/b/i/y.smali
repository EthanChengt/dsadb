.class public Lb/b/i/y;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/b/i/y$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/widget/TextView;

.field public b:Lb/b/i/v0;

.field public c:Lb/b/i/v0;

.field public d:Lb/b/i/v0;

.field public e:Lb/b/i/v0;

.field public f:Lb/b/i/v0;

.field public g:Lb/b/i/v0;

.field public h:Lb/b/i/v0;

.field public final i:Lb/b/i/a0;

.field public j:I

.field public k:I

.field public l:Landroid/graphics/Typeface;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lb/b/i/y;->j:I

    const/4 v0, -0x1

    iput v0, p0, Lb/b/i/y;->k:I

    iput-object p1, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    new-instance v0, Lb/b/i/a0;

    invoke-direct {v0, p1}, Lb/b/i/a0;-><init>(Landroid/widget/TextView;)V

    iput-object v0, p0, Lb/b/i/y;->i:Lb/b/i/a0;

    return-void
.end method

.method public static c(Landroid/content/Context;Lb/b/i/j;I)Lb/b/i/v0;
    .locals 0

    invoke-virtual {p1, p0, p2}, Lb/b/i/j;->d(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object p0

    if-eqz p0, :cond_0

    new-instance p1, Lb/b/i/v0;

    invoke-direct {p1}, Lb/b/i/v0;-><init>()V

    const/4 p2, 0x1

    iput-boolean p2, p1, Lb/b/i/v0;->d:Z

    iput-object p0, p1, Lb/b/i/v0;->a:Landroid/content/res/ColorStateList;

    return-object p1

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;)V
    .locals 1

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object v0, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getDrawableState()[I

    move-result-object v0

    invoke-static {p1, p2, v0}, Lb/b/i/j;->f(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;[I)V

    :cond_0
    return-void
.end method

.method public b()V
    .locals 5

    iget-object v0, p0, Lb/b/i/y;->b:Lb/b/i/v0;

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/i/y;->c:Lb/b/i/v0;

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/i/y;->d:Lb/b/i/v0;

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/i/y;->e:Lb/b/i/v0;

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    move-result-object v0

    aget-object v3, v0, v2

    iget-object v4, p0, Lb/b/i/y;->b:Lb/b/i/v0;

    invoke-virtual {p0, v3, v4}, Lb/b/i/y;->a(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;)V

    const/4 v3, 0x1

    aget-object v3, v0, v3

    iget-object v4, p0, Lb/b/i/y;->c:Lb/b/i/v0;

    invoke-virtual {p0, v3, v4}, Lb/b/i/y;->a(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;)V

    aget-object v3, v0, v1

    iget-object v4, p0, Lb/b/i/y;->d:Lb/b/i/v0;

    invoke-virtual {p0, v3, v4}, Lb/b/i/y;->a(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;)V

    const/4 v3, 0x3

    aget-object v0, v0, v3

    iget-object v3, p0, Lb/b/i/y;->e:Lb/b/i/v0;

    invoke-virtual {p0, v0, v3}, Lb/b/i/y;->a(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;)V

    :cond_1
    iget-object v0, p0, Lb/b/i/y;->f:Lb/b/i/v0;

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/b/i/y;->g:Lb/b/i/v0;

    if-eqz v0, :cond_3

    :cond_2
    iget-object v0, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    move-result-object v0

    aget-object v2, v0, v2

    iget-object v3, p0, Lb/b/i/y;->f:Lb/b/i/v0;

    invoke-virtual {p0, v2, v3}, Lb/b/i/y;->a(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;)V

    aget-object v0, v0, v1

    iget-object v1, p0, Lb/b/i/y;->g:Lb/b/i/v0;

    invoke-virtual {p0, v0, v1}, Lb/b/i/y;->a(Landroid/graphics/drawable/Drawable;Lb/b/i/v0;)V

    :cond_3
    return-void
.end method

.method public d()Z
    .locals 2

    iget-object v0, p0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 1
    invoke-virtual {v0}, Lb/b/i/a0;->i()Z

    move-result v1

    if-eqz v1, :cond_0

    iget v0, v0, Lb/b/i/a0;->a:I

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public e(Landroid/util/AttributeSet;I)V
    .locals 28
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    sget-object v3, Lb/b/b;->i:[I

    sget-object v4, Lb/b/b;->x:[I

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v6, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v6}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {}, Lb/b/i/j;->a()Lb/b/i/j;

    move-result-object v7

    sget-object v8, Lb/b/b;->h:[I

    const/4 v9, 0x0

    invoke-static {v6, v1, v8, v2, v9}, Lb/b/i/x0;->q(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lb/b/i/x0;

    move-result-object v8

    const/4 v10, -0x1

    invoke-virtual {v8, v9, v10}, Lb/b/i/x0;->l(II)I

    move-result v11

    const/4 v12, 0x3

    invoke-virtual {v8, v12}, Lb/b/i/x0;->o(I)Z

    move-result v13

    if-eqz v13, :cond_0

    invoke-virtual {v8, v12, v9}, Lb/b/i/x0;->l(II)I

    move-result v13

    invoke-static {v6, v7, v13}, Lb/b/i/y;->c(Landroid/content/Context;Lb/b/i/j;I)Lb/b/i/v0;

    move-result-object v13

    iput-object v13, v0, Lb/b/i/y;->b:Lb/b/i/v0;

    :cond_0
    const/4 v13, 0x1

    invoke-virtual {v8, v13}, Lb/b/i/x0;->o(I)Z

    move-result v14

    if-eqz v14, :cond_1

    invoke-virtual {v8, v13, v9}, Lb/b/i/x0;->l(II)I

    move-result v14

    invoke-static {v6, v7, v14}, Lb/b/i/y;->c(Landroid/content/Context;Lb/b/i/j;I)Lb/b/i/v0;

    move-result-object v14

    iput-object v14, v0, Lb/b/i/y;->c:Lb/b/i/v0;

    :cond_1
    const/4 v14, 0x4

    invoke-virtual {v8, v14}, Lb/b/i/x0;->o(I)Z

    move-result v15

    if-eqz v15, :cond_2

    invoke-virtual {v8, v14, v9}, Lb/b/i/x0;->l(II)I

    move-result v15

    invoke-static {v6, v7, v15}, Lb/b/i/y;->c(Landroid/content/Context;Lb/b/i/j;I)Lb/b/i/v0;

    move-result-object v15

    iput-object v15, v0, Lb/b/i/y;->d:Lb/b/i/v0;

    :cond_2
    const/4 v15, 0x2

    invoke-virtual {v8, v15}, Lb/b/i/x0;->o(I)Z

    move-result v16

    if-eqz v16, :cond_3

    invoke-virtual {v8, v15, v9}, Lb/b/i/x0;->l(II)I

    move-result v13

    invoke-static {v6, v7, v13}, Lb/b/i/y;->c(Landroid/content/Context;Lb/b/i/j;I)Lb/b/i/v0;

    move-result-object v13

    iput-object v13, v0, Lb/b/i/y;->e:Lb/b/i/v0;

    :cond_3
    const/4 v13, 0x5

    invoke-virtual {v8, v13}, Lb/b/i/x0;->o(I)Z

    move-result v17

    if-eqz v17, :cond_4

    invoke-virtual {v8, v13, v9}, Lb/b/i/x0;->l(II)I

    move-result v15

    invoke-static {v6, v7, v15}, Lb/b/i/y;->c(Landroid/content/Context;Lb/b/i/j;I)Lb/b/i/v0;

    move-result-object v15

    iput-object v15, v0, Lb/b/i/y;->f:Lb/b/i/v0;

    :cond_4
    const/4 v15, 0x6

    invoke-virtual {v8, v15}, Lb/b/i/x0;->o(I)Z

    move-result v18

    if-eqz v18, :cond_5

    invoke-virtual {v8, v15, v9}, Lb/b/i/x0;->l(II)I

    move-result v13

    invoke-static {v6, v7, v13}, Lb/b/i/y;->c(Landroid/content/Context;Lb/b/i/j;I)Lb/b/i/v0;

    move-result-object v13

    iput-object v13, v0, Lb/b/i/y;->g:Lb/b/i/v0;

    .line 1
    :cond_5
    iget-object v8, v8, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    .line 2
    iget-object v8, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v8}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    move-result-object v8

    instance-of v8, v8, Landroid/text/method/PasswordTransformationMethod;

    const/16 v13, 0xe

    const/16 v15, 0x17

    if-eq v11, v10, :cond_d

    .line 3
    new-instance v14, Lb/b/i/x0;

    invoke-virtual {v6, v11, v4}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v11

    invoke-direct {v14, v6, v11}, Lb/b/i/x0;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    if-nez v8, :cond_6

    .line 4
    invoke-virtual {v14, v13}, Lb/b/i/x0;->o(I)Z

    move-result v11

    if-eqz v11, :cond_6

    invoke-virtual {v14, v13, v9}, Lb/b/i/x0;->a(IZ)Z

    move-result v11

    const/16 v22, 0x1

    goto :goto_0

    :cond_6
    const/4 v11, 0x0

    const/16 v22, 0x0

    :goto_0
    invoke-virtual {v0, v6, v14}, Lb/b/i/y;->j(Landroid/content/Context;Lb/b/i/x0;)V

    if-ge v5, v15, :cond_9

    invoke-virtual {v14, v12}, Lb/b/i/x0;->o(I)Z

    move-result v23

    if-eqz v23, :cond_7

    invoke-virtual {v14, v12}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v23

    const/4 v10, 0x4

    goto :goto_1

    :cond_7
    const/4 v10, 0x4

    const/16 v23, 0x0

    :goto_1
    invoke-virtual {v14, v10}, Lb/b/i/x0;->o(I)Z

    move-result v21

    if-eqz v21, :cond_8

    invoke-virtual {v14, v10}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v24

    const/4 v10, 0x5

    goto :goto_2

    :cond_8
    const/4 v10, 0x5

    const/16 v24, 0x0

    :goto_2
    invoke-virtual {v14, v10}, Lb/b/i/x0;->o(I)Z

    move-result v18

    if-eqz v18, :cond_a

    invoke-virtual {v14, v10}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v25

    const/16 v10, 0xf

    goto :goto_3

    :cond_9
    const/16 v23, 0x0

    const/16 v24, 0x0

    :cond_a
    const/16 v10, 0xf

    const/16 v25, 0x0

    :goto_3
    invoke-virtual {v14, v10}, Lb/b/i/x0;->o(I)Z

    move-result v19

    if-eqz v19, :cond_b

    invoke-virtual {v14, v10}, Lb/b/i/x0;->m(I)Ljava/lang/String;

    move-result-object v26

    const/16 v10, 0x1a

    goto :goto_4

    :cond_b
    const/16 v10, 0x1a

    const/16 v26, 0x0

    :goto_4
    if-lt v5, v10, :cond_c

    const/16 v10, 0xd

    invoke-virtual {v14, v10}, Lb/b/i/x0;->o(I)Z

    move-result v20

    if-eqz v20, :cond_c

    invoke-virtual {v14, v10}, Lb/b/i/x0;->m(I)Ljava/lang/String;

    move-result-object v27

    goto :goto_5

    :cond_c
    const/16 v27, 0x0

    .line 5
    :goto_5
    iget-object v10, v14, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v10}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_6

    :cond_d
    const/4 v11, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    .line 6
    :goto_6
    new-instance v10, Lb/b/i/x0;

    invoke-virtual {v6, v1, v4, v2, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v4

    invoke-direct {v10, v6, v4}, Lb/b/i/x0;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    if-nez v8, :cond_e

    .line 7
    invoke-virtual {v10, v13}, Lb/b/i/x0;->o(I)Z

    move-result v4

    if-eqz v4, :cond_e

    invoke-virtual {v10, v13, v9}, Lb/b/i/x0;->a(IZ)Z

    move-result v11

    const/16 v22, 0x1

    :cond_e
    if-ge v5, v15, :cond_11

    invoke-virtual {v10, v12}, Lb/b/i/x0;->o(I)Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-virtual {v10, v12}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v23

    :cond_f
    const/4 v4, 0x4

    invoke-virtual {v10, v4}, Lb/b/i/x0;->o(I)Z

    move-result v14

    if-eqz v14, :cond_10

    invoke-virtual {v10, v4}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v24

    :cond_10
    const/4 v4, 0x5

    invoke-virtual {v10, v4}, Lb/b/i/x0;->o(I)Z

    move-result v14

    if-eqz v14, :cond_11

    invoke-virtual {v10, v4}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v25

    :cond_11
    move-object/from16 v4, v23

    move-object/from16 v14, v24

    move-object/from16 v13, v25

    const/16 v15, 0xf

    invoke-virtual {v10, v15}, Lb/b/i/x0;->o(I)Z

    move-result v24

    if-eqz v24, :cond_12

    invoke-virtual {v10, v15}, Lb/b/i/x0;->m(I)Ljava/lang/String;

    move-result-object v26

    :cond_12
    move-object/from16 v15, v26

    const/16 v12, 0x1a

    if-lt v5, v12, :cond_13

    const/16 v12, 0xd

    invoke-virtual {v10, v12}, Lb/b/i/x0;->o(I)Z

    move-result v20

    if-eqz v20, :cond_13

    invoke-virtual {v10, v12}, Lb/b/i/x0;->m(I)Ljava/lang/String;

    move-result-object v27

    :cond_13
    move-object/from16 v24, v7

    move-object/from16 v12, v27

    const/16 v7, 0x1c

    if-lt v5, v7, :cond_14

    invoke-virtual {v10, v9}, Lb/b/i/x0;->o(I)Z

    move-result v7

    if-eqz v7, :cond_14

    const/4 v7, -0x1

    invoke-virtual {v10, v9, v7}, Lb/b/i/x0;->f(II)I

    move-result v25

    if-nez v25, :cond_14

    iget-object v7, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v7, v9, v1}, Landroid/widget/TextView;->setTextSize(IF)V

    :cond_14
    invoke-virtual {v0, v6, v10}, Lb/b/i/y;->j(Landroid/content/Context;Lb/b/i/x0;)V

    .line 8
    iget-object v1, v10, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz v4, :cond_15

    .line 9
    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_15
    if-eqz v14, :cond_16

    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1, v14}, Landroid/widget/TextView;->setHintTextColor(Landroid/content/res/ColorStateList;)V

    :cond_16
    if-eqz v13, :cond_17

    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1, v13}, Landroid/widget/TextView;->setLinkTextColor(Landroid/content/res/ColorStateList;)V

    :cond_17
    if-nez v8, :cond_18

    if-eqz v22, :cond_18

    .line 10
    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1, v11}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 11
    :cond_18
    iget-object v1, v0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    if-eqz v1, :cond_1a

    iget v4, v0, Lb/b/i/y;->k:I

    const/4 v7, -0x1

    if-ne v4, v7, :cond_19

    iget-object v4, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    iget v7, v0, Lb/b/i/y;->j:I

    invoke-virtual {v4, v1, v7}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    goto :goto_7

    :cond_19
    iget-object v4, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1a
    :goto_7
    if-eqz v12, :cond_1b

    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setFontVariationSettings(Ljava/lang/String;)Z

    :cond_1b
    if-eqz v15, :cond_1d

    const/16 v1, 0x18

    if-lt v5, v1, :cond_1c

    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-static {v15}, Landroid/os/LocaleList;->forLanguageTags(Ljava/lang/String;)Landroid/os/LocaleList;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setTextLocales(Landroid/os/LocaleList;)V

    goto :goto_8

    :cond_1c
    const/16 v1, 0x15

    if-lt v5, v1, :cond_1d

    const/16 v1, 0x2c

    invoke-virtual {v15, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    invoke-virtual {v15, v9, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    iget-object v4, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-static {v1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setTextLocale(Ljava/util/Locale;)V

    :cond_1d
    :goto_8
    iget-object v1, v0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 12
    iget-object v4, v1, Lb/b/i/a0;->j:Landroid/content/Context;

    move-object/from16 v7, p1

    invoke-virtual {v4, v7, v3, v2, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    const/4 v4, 0x5

    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v8

    if-eqz v8, :cond_1e

    invoke-virtual {v2, v4, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v4

    iput v4, v1, Lb/b/i/a0;->a:I

    :cond_1e
    const/4 v4, 0x4

    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v8

    const/high16 v10, -0x40800000    # -1.0f

    if-eqz v8, :cond_1f

    invoke-virtual {v2, v4, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v4

    goto :goto_9

    :cond_1f
    const/high16 v4, -0x40800000    # -1.0f

    :goto_9
    const/4 v8, 0x2

    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v11

    if-eqz v11, :cond_20

    invoke-virtual {v2, v8, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v11

    const/4 v8, 0x1

    goto :goto_a

    :cond_20
    const/4 v8, 0x1

    const/high16 v11, -0x40800000    # -1.0f

    :goto_a
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v12

    if-eqz v12, :cond_21

    invoke-virtual {v2, v8, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v12

    const/4 v8, 0x3

    goto :goto_b

    :cond_21
    const/4 v8, 0x3

    const/high16 v12, -0x40800000    # -1.0f

    :goto_b
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_24

    invoke-virtual {v2, v8, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    if-lez v13, :cond_24

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8, v13}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    move-result-object v8

    .line 13
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->length()I

    move-result v13

    new-array v14, v13, [I

    if-lez v13, :cond_23

    const/4 v15, 0x0

    :goto_c
    if-ge v15, v13, :cond_22

    const/4 v9, -0x1

    invoke-virtual {v8, v15, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v21

    aput v21, v14, v15

    add-int/lit8 v15, v15, 0x1

    const/4 v9, 0x0

    goto :goto_c

    :cond_22
    invoke-virtual {v1, v14}, Lb/b/i/a0;->b([I)[I

    move-result-object v9

    iput-object v9, v1, Lb/b/i/a0;->f:[I

    invoke-virtual {v1}, Lb/b/i/a0;->h()Z

    .line 14
    :cond_23
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    :cond_24
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {v1}, Lb/b/i/a0;->i()Z

    move-result v2

    if-eqz v2, :cond_29

    iget v2, v1, Lb/b/i/a0;->a:I

    const/4 v8, 0x1

    if-ne v2, v8, :cond_2a

    iget-boolean v2, v1, Lb/b/i/a0;->g:Z

    if-nez v2, :cond_28

    iget-object v2, v1, Lb/b/i/a0;->j:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    cmpl-float v8, v11, v10

    if-nez v8, :cond_25

    const/high16 v8, 0x41400000    # 12.0f

    const/4 v9, 0x2

    invoke-static {v9, v8, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v11

    goto :goto_d

    :cond_25
    const/4 v9, 0x2

    :goto_d
    cmpl-float v8, v12, v10

    if-nez v8, :cond_26

    const/high16 v8, 0x42e00000    # 112.0f

    invoke-static {v9, v8, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v12

    :cond_26
    cmpl-float v2, v4, v10

    if-nez v2, :cond_27

    const/high16 v4, 0x3f800000    # 1.0f

    :cond_27
    invoke-virtual {v1, v11, v12, v4}, Lb/b/i/a0;->j(FFF)V

    :cond_28
    invoke-virtual {v1}, Lb/b/i/a0;->g()Z

    goto :goto_e

    :cond_29
    const/4 v2, 0x0

    iput v2, v1, Lb/b/i/a0;->a:I

    .line 15
    :cond_2a
    :goto_e
    sget-boolean v1, Lb/h/k/b;->a:Z

    if-eqz v1, :cond_2c

    iget-object v1, v0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 16
    iget v2, v1, Lb/b/i/a0;->a:I

    if-eqz v2, :cond_2c

    .line 17
    iget-object v1, v1, Lb/b/i/a0;->f:[I

    .line 18
    array-length v2, v1

    if-lez v2, :cond_2c

    iget-object v2, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v2}, Landroid/widget/TextView;->getAutoSizeStepGranularity()I

    move-result v2

    int-to-float v2, v2

    cmpl-float v2, v2, v10

    if-eqz v2, :cond_2b

    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    iget-object v2, v0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 19
    iget v2, v2, Lb/b/i/a0;->d:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    .line 20
    iget-object v4, v0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 21
    iget v4, v4, Lb/b/i/a0;->e:F

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    .line 22
    iget-object v8, v0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 23
    iget v8, v8, Lb/b/i/a0;->c:F

    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    move-result v8

    const/4 v9, 0x0

    .line 24
    invoke-virtual {v1, v2, v4, v8, v9}, Landroid/widget/TextView;->setAutoSizeTextTypeUniformWithConfiguration(IIII)V

    goto :goto_f

    :cond_2b
    const/4 v9, 0x0

    iget-object v2, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v2, v1, v9}, Landroid/widget/TextView;->setAutoSizeTextTypeUniformWithPresetSizes([II)V

    .line 25
    :cond_2c
    :goto_f
    invoke-virtual {v6, v7, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v1

    const/16 v2, 0x8

    const/4 v3, -0x1

    .line 26
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    if-eq v2, v3, :cond_2d

    move-object/from16 v4, v24

    .line 27
    invoke-virtual {v4, v6, v2}, Lb/b/i/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    goto :goto_10

    :cond_2d
    move-object/from16 v4, v24

    const/4 v2, 0x0

    :goto_10
    const/16 v7, 0xd

    .line 28
    invoke-virtual {v1, v7, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v7

    if-eq v7, v3, :cond_2e

    .line 29
    invoke-virtual {v4, v6, v7}, Lb/b/i/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    goto :goto_11

    :cond_2e
    const/4 v7, 0x0

    :goto_11
    const/16 v8, 0x9

    .line 30
    invoke-virtual {v1, v8, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    if-eq v8, v3, :cond_2f

    .line 31
    invoke-virtual {v4, v6, v8}, Lb/b/i/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v8

    goto :goto_12

    :cond_2f
    const/4 v8, 0x0

    :goto_12
    const/4 v9, 0x6

    .line 32
    invoke-virtual {v1, v9, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    if-eq v9, v3, :cond_30

    .line 33
    invoke-virtual {v4, v6, v9}, Lb/b/i/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v9

    goto :goto_13

    :cond_30
    const/4 v9, 0x0

    :goto_13
    const/16 v10, 0xa

    .line 34
    invoke-virtual {v1, v10, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v10

    if-eq v10, v3, :cond_31

    .line 35
    invoke-virtual {v4, v6, v10}, Lb/b/i/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v10

    goto :goto_14

    :cond_31
    const/4 v10, 0x0

    :goto_14
    const/4 v11, 0x7

    .line 36
    invoke-virtual {v1, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    if-eq v11, v3, :cond_32

    .line 37
    invoke-virtual {v4, v6, v11}, Lb/b/i/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    goto :goto_15

    :cond_32
    const/4 v3, 0x0

    :goto_15
    if-nez v10, :cond_3d

    if-eqz v3, :cond_33

    goto :goto_1d

    :cond_33
    if-nez v2, :cond_34

    if-nez v7, :cond_34

    if-nez v8, :cond_34

    if-eqz v9, :cond_42

    .line 38
    :cond_34
    iget-object v3, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    move-result-object v3

    const/4 v4, 0x0

    aget-object v10, v3, v4

    if-nez v10, :cond_3a

    const/4 v10, 0x2

    aget-object v11, v3, v10

    if-eqz v11, :cond_35

    goto :goto_1a

    :cond_35
    iget-object v3, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iget-object v10, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    if-eqz v2, :cond_36

    goto :goto_16

    :cond_36
    aget-object v2, v3, v4

    :goto_16
    if-eqz v7, :cond_37

    goto :goto_17

    :cond_37
    const/4 v4, 0x1

    aget-object v7, v3, v4

    :goto_17
    if-eqz v8, :cond_38

    goto :goto_18

    :cond_38
    const/4 v4, 0x2

    aget-object v8, v3, v4

    :goto_18
    if-eqz v9, :cond_39

    goto :goto_19

    :cond_39
    const/4 v4, 0x3

    aget-object v9, v3, v4

    :goto_19
    invoke-virtual {v10, v2, v7, v8, v9}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    goto :goto_22

    :cond_3a
    :goto_1a
    iget-object v2, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    const/4 v4, 0x0

    aget-object v8, v3, v4

    if-eqz v7, :cond_3b

    goto :goto_1b

    :cond_3b
    const/4 v4, 0x1

    aget-object v7, v3, v4

    :goto_1b
    const/4 v4, 0x2

    aget-object v4, v3, v4

    if-eqz v9, :cond_3c

    goto :goto_1c

    :cond_3c
    const/4 v9, 0x3

    aget-object v9, v3, v9

    :goto_1c
    invoke-virtual {v2, v8, v7, v4, v9}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    goto :goto_22

    :cond_3d
    :goto_1d
    iget-object v2, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v2}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    move-result-object v2

    iget-object v4, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    if-eqz v10, :cond_3e

    goto :goto_1e

    :cond_3e
    const/4 v8, 0x0

    aget-object v10, v2, v8

    :goto_1e
    if-eqz v7, :cond_3f

    goto :goto_1f

    :cond_3f
    const/4 v7, 0x1

    aget-object v7, v2, v7

    :goto_1f
    if-eqz v3, :cond_40

    goto :goto_20

    :cond_40
    const/4 v3, 0x2

    aget-object v3, v2, v3

    :goto_20
    if-eqz v9, :cond_41

    goto :goto_21

    :cond_41
    const/4 v8, 0x3

    aget-object v9, v2, v8

    :goto_21
    invoke-virtual {v4, v10, v7, v3, v9}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    :cond_42
    :goto_22
    const/16 v2, 0xb

    .line 39
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_45

    .line 40
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_43

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-eqz v3, :cond_43

    invoke-static {v6, v3}, Lb/b/d/a/a;->a(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object v3

    if-eqz v3, :cond_43

    goto :goto_23

    :cond_43
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    .line 41
    :goto_23
    iget-object v2, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    .line 42
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v4, 0x17

    if-lt v5, v4, :cond_44

    .line 43
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setCompoundDrawableTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_24

    :cond_44
    instance-of v4, v2, Lb/h/k/f;

    if-eqz v4, :cond_45

    check-cast v2, Lb/h/k/f;

    invoke-interface {v2, v3}, Lb/h/k/f;->setSupportCompoundDrawablesTintList(Landroid/content/res/ColorStateList;)V

    :cond_45
    :goto_24
    const/16 v2, 0xc

    .line 44
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_47

    const/4 v3, -0x1

    .line 45
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v2

    const/4 v3, 0x0

    .line 46
    invoke-static {v2, v3}, Lb/b/i/e0;->d(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v2

    iget-object v3, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    .line 47
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v4, 0x17

    if-lt v5, v4, :cond_46

    .line 48
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setCompoundDrawableTintMode(Landroid/graphics/PorterDuff$Mode;)V

    goto :goto_25

    :cond_46
    instance-of v4, v3, Lb/h/k/f;

    if-eqz v4, :cond_47

    check-cast v3, Lb/h/k/f;

    invoke-interface {v3, v2}, Lb/h/k/f;->setSupportCompoundDrawablesTintMode(Landroid/graphics/PorterDuff$Mode;)V

    :cond_47
    :goto_25
    const/16 v2, 0xe

    const/4 v3, -0x1

    .line 49
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    const/16 v4, 0x11

    invoke-virtual {v1, v4, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    const/16 v5, 0x12

    invoke-virtual {v1, v5, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    .line 50
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    if-eq v2, v3, :cond_48

    .line 51
    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-static {v1, v2}, Lb/h/b/f;->O(Landroid/widget/TextView;I)V

    :cond_48
    if-eq v4, v3, :cond_49

    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-static {v1, v4}, Lb/h/b/f;->R(Landroid/widget/TextView;I)V

    :cond_49
    if-eq v5, v3, :cond_4a

    iget-object v1, v0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-static {v1, v5}, Lb/h/b/f;->T(Landroid/widget/TextView;I)V

    :cond_4a
    return-void
.end method

.method public f(Landroid/content/Context;I)V
    .locals 4

    sget-object v0, Lb/b/b;->x:[I

    .line 1
    new-instance v1, Lb/b/i/x0;

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p2

    invoke-direct {v1, p1, p2}, Lb/b/i/x0;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    const/16 p2, 0xe

    .line 2
    invoke-virtual {v1, p2}, Lb/b/i/x0;->o(I)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v1, p2, v2}, Lb/b/i/x0;->a(IZ)Z

    move-result p2

    .line 3
    iget-object v0, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 4
    :cond_0
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x17

    if-ge p2, v0, :cond_1

    const/4 v0, 0x3

    invoke-virtual {v1, v0}, Lb/b/i/x0;->o(I)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v1, v0}, Lb/b/i/x0;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v3, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_1
    invoke-virtual {v1, v2}, Lb/b/i/x0;->o(I)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, -0x1

    invoke-virtual {v1, v2, v0}, Lb/b/i/x0;->f(II)I

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroid/widget/TextView;->setTextSize(IF)V

    :cond_2
    invoke-virtual {p0, p1, v1}, Lb/b/i/y;->j(Landroid/content/Context;Lb/b/i/x0;)V

    const/16 p1, 0x1a

    if-lt p2, p1, :cond_3

    const/16 p1, 0xd

    invoke-virtual {v1, p1}, Lb/b/i/x0;->o(I)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {v1, p1}, Lb/b/i/x0;->m(I)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p2, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setFontVariationSettings(Ljava/lang/String;)Z

    .line 5
    :cond_3
    iget-object p1, v1, Lb/b/i/x0;->b:Landroid/content/res/TypedArray;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 6
    iget-object p1, p0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    if-eqz p1, :cond_4

    iget-object p2, p0, Lb/b/i/y;->a:Landroid/widget/TextView;

    iget v0, p0, Lb/b/i/y;->j:I

    invoke-virtual {p2, p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    :cond_4
    return-void
.end method

.method public g(IIII)V
    .locals 2

    iget-object v0, p0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 1
    invoke-virtual {v0}, Lb/b/i/a0;->i()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Lb/b/i/a0;->j:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    int-to-float p1, p1

    invoke-static {p4, p1, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    int-to-float p2, p2

    invoke-static {p4, p2, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p2

    int-to-float p3, p3

    invoke-static {p4, p3, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p3

    invoke-virtual {v0, p1, p2, p3}, Lb/b/i/a0;->j(FFF)V

    invoke-virtual {v0}, Lb/b/i/a0;->g()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Lb/b/i/a0;->a()V

    :cond_0
    return-void
.end method

.method public h([II)V
    .locals 6

    iget-object v0, p0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 1
    invoke-virtual {v0}, Lb/b/i/a0;->i()Z

    move-result v1

    if-eqz v1, :cond_4

    array-length v1, p1

    const/4 v2, 0x0

    if-lez v1, :cond_3

    new-array v3, v1, [I

    if-nez p2, :cond_0

    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    goto :goto_1

    :cond_0
    iget-object v4, v0, Lb/b/i/a0;->j:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    :goto_0
    if-ge v2, v1, :cond_1

    aget v5, p1, v2

    int-to-float v5, v5

    invoke-static {p2, v5, v4}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    aput v5, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    invoke-virtual {v0, v3}, Lb/b/i/a0;->b([I)[I

    move-result-object p2

    iput-object p2, v0, Lb/b/i/a0;->f:[I

    invoke-virtual {v0}, Lb/b/i/a0;->h()Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_2

    :cond_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string v0, "None of the preset sizes is valid: "

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_3
    iput-boolean v2, v0, Lb/b/i/a0;->g:Z

    :goto_2
    invoke-virtual {v0}, Lb/b/i/a0;->g()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {v0}, Lb/b/i/a0;->a()V

    :cond_4
    return-void
.end method

.method public i(I)V
    .locals 4

    iget-object v0, p0, Lb/b/i/y;->i:Lb/b/i/a0;

    .line 1
    invoke-virtual {v0}, Lb/b/i/a0;->i()Z

    move-result v1

    if-eqz v1, :cond_2

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    iget-object p1, v0, Lb/b/i/a0;->j:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    const/high16 v1, 0x41400000    # 12.0f

    const/4 v2, 0x2

    invoke-static {v2, v1, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    const/high16 v3, 0x42e00000    # 112.0f

    invoke-static {v2, v3, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1, p1, v2}, Lb/b/i/a0;->j(FFF)V

    invoke-virtual {v0}, Lb/b/i/a0;->g()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v0}, Lb/b/i/a0;->a()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unknown auto-size text type: "

    invoke-static {v1, p1}, Lc/a/a/a/a;->l(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const/4 p1, 0x0

    .line 2
    iput p1, v0, Lb/b/i/a0;->a:I

    const/high16 v1, -0x40800000    # -1.0f

    iput v1, v0, Lb/b/i/a0;->d:F

    iput v1, v0, Lb/b/i/a0;->e:F

    iput v1, v0, Lb/b/i/a0;->c:F

    new-array v1, p1, [I

    iput-object v1, v0, Lb/b/i/a0;->f:[I

    iput-boolean p1, v0, Lb/b/i/a0;->b:Z

    :cond_2
    :goto_0
    return-void
.end method

.method public final j(Landroid/content/Context;Lb/b/i/x0;)V
    .locals 9

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    iget v1, p0, Lb/b/i/y;->j:I

    const/4 v2, 0x2

    invoke-virtual {p2, v2, v1}, Lb/b/i/x0;->j(II)I

    move-result v1

    iput v1, p0, Lb/b/i/y;->j:I

    const/4 v1, 0x0

    const/16 v3, 0x1c

    const/4 v4, -0x1

    if-lt v0, v3, :cond_0

    const/16 v5, 0xb

    invoke-virtual {p2, v5, v4}, Lb/b/i/x0;->j(II)I

    move-result v5

    iput v5, p0, Lb/b/i/y;->k:I

    if-eq v5, v4, :cond_0

    iget v5, p0, Lb/b/i/y;->j:I

    and-int/2addr v5, v2

    or-int/2addr v5, v1

    iput v5, p0, Lb/b/i/y;->j:I

    :cond_0
    const/16 v5, 0xa

    invoke-virtual {p2, v5}, Lb/b/i/x0;->o(I)Z

    move-result v6

    const/16 v7, 0xc

    const/4 v8, 0x1

    if-nez v6, :cond_6

    invoke-virtual {p2, v7}, Lb/b/i/x0;->o(I)Z

    move-result v6

    if-eqz v6, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p2, v8}, Lb/b/i/x0;->o(I)Z

    move-result p1

    if-eqz p1, :cond_5

    iput-boolean v1, p0, Lb/b/i/y;->m:Z

    invoke-virtual {p2, v8, v8}, Lb/b/i/x0;->j(II)I

    move-result p1

    if-eq p1, v8, :cond_4

    if-eq p1, v2, :cond_3

    const/4 p2, 0x3

    if-eq p1, p2, :cond_2

    goto :goto_1

    :cond_2
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    goto :goto_0

    :cond_3
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    goto :goto_0

    :cond_4
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    :goto_0
    iput-object p1, p0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    :cond_5
    :goto_1
    return-void

    :cond_6
    :goto_2
    const/4 v6, 0x0

    iput-object v6, p0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    invoke-virtual {p2, v7}, Lb/b/i/x0;->o(I)Z

    move-result v6

    if-eqz v6, :cond_7

    const/16 v5, 0xc

    :cond_7
    iget v6, p0, Lb/b/i/y;->k:I

    iget v7, p0, Lb/b/i/y;->j:I

    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    move-result p1

    if-nez p1, :cond_c

    new-instance p1, Lb/b/i/y$a;

    invoke-direct {p1, p0, v6, v7}, Lb/b/i/y$a;-><init>(Lb/b/i/y;II)V

    :try_start_0
    iget v6, p0, Lb/b/i/y;->j:I

    invoke-virtual {p2, v5, v6, p1}, Lb/b/i/x0;->i(IILb/h/c/b/g$a;)Landroid/graphics/Typeface;

    move-result-object p1

    if-eqz p1, :cond_a

    if-lt v0, v3, :cond_9

    iget v6, p0, Lb/b/i/y;->k:I

    if-eq v6, v4, :cond_9

    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    iget v6, p0, Lb/b/i/y;->k:I

    iget v7, p0, Lb/b/i/y;->j:I

    and-int/2addr v7, v2

    if-eqz v7, :cond_8

    const/4 v7, 0x1

    goto :goto_3

    :cond_8
    const/4 v7, 0x0

    :goto_3
    invoke-static {p1, v6, v7}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p1

    :cond_9
    iput-object p1, p0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    :cond_a
    iget-object p1, p0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    if-nez p1, :cond_b

    const/4 p1, 0x1

    goto :goto_4

    :cond_b
    const/4 p1, 0x0

    :goto_4
    iput-boolean p1, p0, Lb/b/i/y;->m:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    nop

    :cond_c
    :goto_5
    iget-object p1, p0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    if-nez p1, :cond_f

    invoke-virtual {p2, v5}, Lb/b/i/x0;->m(I)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_f

    if-lt v0, v3, :cond_e

    iget p2, p0, Lb/b/i/y;->k:I

    if-eq p2, v4, :cond_e

    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p1

    iget p2, p0, Lb/b/i/y;->k:I

    iget v0, p0, Lb/b/i/y;->j:I

    and-int/2addr v0, v2

    if-eqz v0, :cond_d

    const/4 v1, 0x1

    :cond_d
    invoke-static {p1, p2, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p1

    goto :goto_6

    :cond_e
    iget p2, p0, Lb/b/i/y;->j:I

    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p1

    :goto_6
    iput-object p1, p0, Lb/b/i/y;->l:Landroid/graphics/Typeface;

    :cond_f
    return-void
.end method
