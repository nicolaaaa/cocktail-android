.class Lcom/skydoves/colorpickerview/sliders/AbstractSlider$1;
.super Ljava/lang/Object;
.source "AbstractSlider.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->initializeSelector()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/skydoves/colorpickerview/sliders/AbstractSlider;


# direct methods
.method constructor <init>(Lcom/skydoves/colorpickerview/sliders/AbstractSlider;)V
    .locals 0
    .param p1, "this$0"    # Lcom/skydoves/colorpickerview/sliders/AbstractSlider;

    .line 234
    iput-object p1, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider$1;->this$0:Lcom/skydoves/colorpickerview/sliders/AbstractSlider;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 1

    .line 237
    nop

    .line 240
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider$1;->this$0:Lcom/skydoves/colorpickerview/sliders/AbstractSlider;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 242
    iget-object v0, p0, Lcom/skydoves/colorpickerview/sliders/AbstractSlider$1;->this$0:Lcom/skydoves/colorpickerview/sliders/AbstractSlider;

    invoke-virtual {v0}, Lcom/skydoves/colorpickerview/sliders/AbstractSlider;->onInflateFinished()V

    .line 243
    return-void
.end method
