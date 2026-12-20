package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup;
import com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

/* JADX INFO: loaded from: classes.dex */
public class MyScrollPane extends WidgetGroup {
    float amountX;
    float amountY;
    float areaHeight;
    float areaWidth;
    boolean cancelTouchFocus;
    private boolean clamp;
    private boolean disableX;
    private boolean disableY;
    int draggingPointer;
    float fadeAlpha;
    float fadeAlphaSeconds;
    float fadeDelay;
    float fadeDelaySeconds;
    private boolean fadeScrollBars;
    boolean flickScroll;
    private ActorGestureListener flickScrollListener;
    float flingTime;
    float flingTimer;
    private boolean forceScrollX;
    private boolean forceScrollY;
    final Rectangle hKnobBounds;
    final Rectangle hScrollBounds;
    boolean hScrollOnBottom;
    final Vector2 lastPoint;
    float maxX;
    float maxY;
    private float overscrollDistance;
    private float overscrollSpeedMax;
    private float overscrollSpeedMin;
    private boolean overscrollX;
    private boolean overscrollY;
    private final Rectangle scissorBounds;
    boolean scrollX;
    boolean scrollY;
    private boolean scrollbarsOnTop;
    private boolean smoothScrolling;
    private ScrollPane.ScrollPaneStyle style;
    boolean touchScrollH;
    boolean touchScrollV;
    final Rectangle vKnobBounds;
    final Rectangle vScrollBounds;
    boolean vScrollOnRight;
    private boolean variableSizeKnobs;
    float velocityX;
    float velocityY;
    float visualAmountX;
    float visualAmountY;
    private Actor widget;
    private final Rectangle widgetAreaBounds;
    private final Rectangle widgetCullingArea;

    public MyScrollPane(Actor widget) {
        this(widget, new ScrollPane.ScrollPaneStyle());
    }

    public MyScrollPane(Actor widget, Skin skin) {
        this(widget, (ScrollPane.ScrollPaneStyle) skin.get(ScrollPane.ScrollPaneStyle.class));
    }

    public MyScrollPane(Actor widget, Skin skin, String styleName) {
        this(widget, (ScrollPane.ScrollPaneStyle) skin.get(styleName, ScrollPane.ScrollPaneStyle.class));
    }

    public MyScrollPane(Actor widget, ScrollPane.ScrollPaneStyle style) {
        this.hScrollBounds = new Rectangle();
        this.vScrollBounds = new Rectangle();
        this.hKnobBounds = new Rectangle();
        this.vKnobBounds = new Rectangle();
        this.widgetAreaBounds = new Rectangle();
        this.widgetCullingArea = new Rectangle();
        this.scissorBounds = new Rectangle();
        this.vScrollOnRight = true;
        this.hScrollOnBottom = true;
        this.lastPoint = new Vector2();
        this.fadeScrollBars = true;
        this.smoothScrolling = true;
        this.fadeAlphaSeconds = 1.0f;
        this.fadeDelaySeconds = 1.0f;
        this.cancelTouchFocus = true;
        this.flickScroll = true;
        this.overscrollX = true;
        this.overscrollY = true;
        this.flingTime = 1.0f;
        this.overscrollDistance = 50.0f;
        this.overscrollSpeedMin = 30.0f;
        this.overscrollSpeedMax = 200.0f;
        this.clamp = true;
        this.variableSizeKnobs = true;
        this.draggingPointer = -1;
        if (style == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = style;
        setWidget(widget);
        setSize(150.0f, 150.0f);
        addCaptureListener(new InputListener() { // from class: com.linkmon.view.screens.widgets.MyScrollPane.1
            private float handlePosition;

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (MyScrollPane.this.draggingPointer != -1) {
                    return false;
                }
                if (pointer == 0 && button != 0) {
                    return false;
                }
                MyScrollPane.this.getStage().setScrollFocus(MyScrollPane.this);
                if (!MyScrollPane.this.flickScroll) {
                    MyScrollPane.this.resetFade();
                }
                if (MyScrollPane.this.fadeAlpha == 0.0f) {
                    return true;
                }
                if (MyScrollPane.this.scrollX && MyScrollPane.this.hScrollBounds.contains(x, y)) {
                    event.stop();
                    MyScrollPane.this.resetFade();
                    if (MyScrollPane.this.hKnobBounds.contains(x, y)) {
                        MyScrollPane.this.lastPoint.set(x, y);
                        this.handlePosition = MyScrollPane.this.hKnobBounds.x;
                        MyScrollPane.this.touchScrollH = true;
                        MyScrollPane.this.draggingPointer = pointer;
                        return true;
                    }
                    MyScrollPane.this.setScrollX(((x >= MyScrollPane.this.hKnobBounds.x ? 1 : -1) * MyScrollPane.this.areaWidth) + MyScrollPane.this.amountX);
                    return true;
                }
                if (!MyScrollPane.this.scrollY || !MyScrollPane.this.vScrollBounds.contains(x, y)) {
                    return true;
                }
                event.stop();
                MyScrollPane.this.resetFade();
                if (MyScrollPane.this.vKnobBounds.contains(x, y)) {
                    MyScrollPane.this.lastPoint.set(x, y);
                    this.handlePosition = MyScrollPane.this.vKnobBounds.y;
                    MyScrollPane.this.touchScrollV = true;
                    MyScrollPane.this.draggingPointer = pointer;
                    return true;
                }
                MyScrollPane.this.setScrollY(((y < MyScrollPane.this.vKnobBounds.y ? 1 : -1) * MyScrollPane.this.areaHeight) + MyScrollPane.this.amountY);
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void touchDragged(InputEvent event, float x, float y, int pointer) {
                if (pointer == MyScrollPane.this.draggingPointer) {
                    if (MyScrollPane.this.touchScrollH) {
                        float delta = x - MyScrollPane.this.lastPoint.x;
                        float scrollH = this.handlePosition + delta;
                        this.handlePosition = scrollH;
                        float scrollH2 = Math.min((MyScrollPane.this.hScrollBounds.x + MyScrollPane.this.hScrollBounds.width) - MyScrollPane.this.hKnobBounds.width, Math.max(MyScrollPane.this.hScrollBounds.x, scrollH));
                        float total = MyScrollPane.this.hScrollBounds.width - MyScrollPane.this.hKnobBounds.width;
                        if (total != 0.0f) {
                            MyScrollPane.this.setScrollPercentX((scrollH2 - MyScrollPane.this.hScrollBounds.x) / total);
                        }
                        MyScrollPane.this.lastPoint.set(x, y);
                        return;
                    }
                    if (MyScrollPane.this.touchScrollV) {
                        float delta2 = y - MyScrollPane.this.lastPoint.y;
                        float scrollV = this.handlePosition + delta2;
                        this.handlePosition = scrollV;
                        float scrollV2 = Math.min((MyScrollPane.this.vScrollBounds.y + MyScrollPane.this.vScrollBounds.height) - MyScrollPane.this.vKnobBounds.height, Math.max(MyScrollPane.this.vScrollBounds.y, scrollV));
                        float total2 = MyScrollPane.this.vScrollBounds.height - MyScrollPane.this.vKnobBounds.height;
                        if (total2 != 0.0f) {
                            MyScrollPane.this.setScrollPercentY(1.0f - ((scrollV2 - MyScrollPane.this.vScrollBounds.y) / total2));
                        }
                        MyScrollPane.this.lastPoint.set(x, y);
                    }
                }
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean mouseMoved(InputEvent event, float x, float y) {
                if (!MyScrollPane.this.flickScroll) {
                    MyScrollPane.this.resetFade();
                    return false;
                }
                return false;
            }
        });
        this.flickScrollListener = new ActorGestureListener() { // from class: com.linkmon.view.screens.widgets.MyScrollPane.2
            @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener
            public void pan(InputEvent event, float x, float y, float deltaX, float deltaY) {
                MyScrollPane.this.resetFade();
                MyScrollPane.this.amountX -= deltaX;
                MyScrollPane.this.amountY += deltaY;
                MyScrollPane.this.clamp();
                if (MyScrollPane.this.cancelTouchFocus) {
                    MyScrollPane.this.cancelTouchFocus();
                }
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                Gdx.app.log("MyScrollPane fling", "TouchUp heard!");
                MyScrollPane.this.velocityX = 1.0f;
                if (MyScrollPane.this.amountX < 550.0f) {
                    MyScrollPane.this.scrollTo(0.0f, MyScrollPane.this.getY(), 1020.0f, 0.0f);
                } else if (MyScrollPane.this.amountX <= 1428.0d && MyScrollPane.this.amountX >= 550.0f) {
                    MyScrollPane.this.scrollTo(1020.0f, MyScrollPane.this.getY(), 1020.0f, 0.0f);
                } else {
                    MyScrollPane.this.scrollTo(2040.0f, MyScrollPane.this.getY(), 1020.0f, 0.0f);
                }
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener
            public void fling(InputEvent event, float x, float y, int button) {
                if (Math.abs(x) > 150.0f) {
                    MyScrollPane.this.flingTimer = 0.0f;
                    MyScrollPane.this.velocityX = x;
                    if (MyScrollPane.this.cancelTouchFocus) {
                        MyScrollPane.this.cancelTouchFocus();
                    }
                }
                if (Math.abs(y) > 150.0f) {
                    MyScrollPane.this.flingTimer = 0.0f;
                    MyScrollPane.this.velocityY = -y;
                    if (MyScrollPane.this.cancelTouchFocus) {
                        MyScrollPane.this.cancelTouchFocus();
                    }
                }
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener, com.badlogic.gdx.scenes.scene2d.EventListener
            public boolean handle(Event event) {
                if (!super.handle(event)) {
                    return false;
                }
                if (((InputEvent) event).getType() == InputEvent.Type.touchDown) {
                    MyScrollPane.this.flingTimer = 0.0f;
                }
                return true;
            }
        };
        addListener(this.flickScrollListener);
        addListener(new InputListener() { // from class: com.linkmon.view.screens.widgets.MyScrollPane.3
            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean scrolled(InputEvent event, float x, float y, int amount) {
                MyScrollPane.this.resetFade();
                if (MyScrollPane.this.scrollY) {
                    MyScrollPane.this.setScrollY(MyScrollPane.this.amountY + (MyScrollPane.this.getMouseWheelY() * amount));
                } else if (MyScrollPane.this.scrollX) {
                    MyScrollPane.this.setScrollX(MyScrollPane.this.amountX + (MyScrollPane.this.getMouseWheelX() * amount));
                } else {
                    return false;
                }
                return true;
            }
        });
    }

    void resetFade() {
        this.fadeAlpha = this.fadeAlphaSeconds;
        this.fadeDelay = this.fadeDelaySeconds;
    }

    public void cancelTouchFocus() {
        Stage stage = getStage();
        if (stage != null) {
            stage.cancelTouchFocusExcept(this.flickScrollListener, this);
        }
    }

    public void cancel() {
        this.draggingPointer = -1;
        this.touchScrollH = false;
        this.touchScrollV = false;
        this.flickScrollListener.getGestureDetector().cancel();
    }

    void clamp() {
        if (this.clamp) {
            scrollX(this.overscrollX ? MathUtils.clamp(this.amountX, -this.overscrollDistance, this.maxX + this.overscrollDistance) : MathUtils.clamp(this.amountX, 0.0f, this.maxX));
            scrollY(this.overscrollY ? MathUtils.clamp(this.amountY, -this.overscrollDistance, this.maxY + this.overscrollDistance) : MathUtils.clamp(this.amountY, 0.0f, this.maxY));
        }
    }

    public void setStyle(ScrollPane.ScrollPaneStyle style) {
        if (style == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = style;
        invalidateHierarchy();
    }

    public ScrollPane.ScrollPaneStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        Stage stage;
        super.act(delta);
        boolean panning = this.flickScrollListener.getGestureDetector().isPanning();
        boolean animating = false;
        if (this.fadeAlpha > 0.0f && this.fadeScrollBars && !panning && !this.touchScrollH && !this.touchScrollV) {
            this.fadeDelay -= delta;
            if (this.fadeDelay <= 0.0f) {
                this.fadeAlpha = Math.max(0.0f, this.fadeAlpha - delta);
            }
            animating = true;
        }
        if (this.flingTimer > 0.0f) {
            resetFade();
            float alpha = this.flingTimer / this.flingTime;
            this.amountX -= (this.velocityX * alpha) * delta;
            this.amountY -= (this.velocityY * alpha) * delta;
            clamp();
            if (this.amountX == (-this.overscrollDistance)) {
                this.velocityX = 0.0f;
            }
            if (this.amountX >= this.maxX + this.overscrollDistance) {
                this.velocityX = 0.0f;
            }
            if (this.amountY == (-this.overscrollDistance)) {
                this.velocityY = 0.0f;
            }
            if (this.amountY >= this.maxY + this.overscrollDistance) {
                this.velocityY = 0.0f;
            }
            this.flingTimer -= delta;
            if (this.flingTimer <= 0.0f) {
                this.velocityX = 0.0f;
                this.velocityY = 0.0f;
            }
            animating = true;
        }
        if (!this.smoothScrolling || this.flingTimer > 0.0f || panning || ((this.touchScrollH && (!this.scrollX || this.maxX / (this.hScrollBounds.width - this.hKnobBounds.width) <= this.areaWidth * 0.1f)) || (this.touchScrollV && (!this.scrollY || this.maxY / (this.vScrollBounds.height - this.vKnobBounds.height) <= this.areaHeight * 0.1f)))) {
            if (this.visualAmountX != this.amountX) {
                visualScrollX(this.amountX);
            }
            if (this.visualAmountY != this.amountY) {
                visualScrollY(this.amountY);
            }
        } else {
            if (this.visualAmountX != this.amountX) {
                if (this.visualAmountX < this.amountX) {
                    visualScrollX(Math.min(this.amountX, this.visualAmountX + Math.max(200.0f * delta, (this.amountX - this.visualAmountX) * 7.0f * delta)));
                } else {
                    visualScrollX(Math.max(this.amountX, this.visualAmountX - Math.max(200.0f * delta, ((this.visualAmountX - this.amountX) * 7.0f) * delta)));
                }
                animating = true;
            }
            if (this.visualAmountY != this.amountY) {
                if (this.visualAmountY < this.amountY) {
                    visualScrollY(Math.min(this.amountY, this.visualAmountY + Math.max(200.0f * delta, (this.amountY - this.visualAmountY) * 7.0f * delta)));
                } else {
                    visualScrollY(Math.max(this.amountY, this.visualAmountY - Math.max(200.0f * delta, ((this.visualAmountY - this.amountY) * 7.0f) * delta)));
                }
                animating = true;
            }
        }
        if (!panning) {
            if (this.overscrollX && this.scrollX) {
                if (this.amountX < 0.0f) {
                    resetFade();
                    this.amountX += (this.overscrollSpeedMin + (((this.overscrollSpeedMax - this.overscrollSpeedMin) * (-this.amountX)) / this.overscrollDistance)) * delta;
                    if (this.amountX > 0.0f) {
                        scrollX(0.0f);
                    }
                    animating = true;
                } else if (this.amountX > this.maxX) {
                    resetFade();
                    this.amountX -= (this.overscrollSpeedMin + (((this.overscrollSpeedMax - this.overscrollSpeedMin) * (-(this.maxX - this.amountX))) / this.overscrollDistance)) * delta;
                    if (this.amountX < this.maxX) {
                        scrollX(this.maxX);
                    }
                    animating = true;
                }
            }
            if (this.overscrollY && this.scrollY) {
                if (this.amountY < 0.0f) {
                    resetFade();
                    this.amountY += (this.overscrollSpeedMin + (((this.overscrollSpeedMax - this.overscrollSpeedMin) * (-this.amountY)) / this.overscrollDistance)) * delta;
                    if (this.amountY > 0.0f) {
                        scrollY(0.0f);
                    }
                    animating = true;
                } else if (this.amountY > this.maxY) {
                    resetFade();
                    this.amountY -= (this.overscrollSpeedMin + (((this.overscrollSpeedMax - this.overscrollSpeedMin) * (-(this.maxY - this.amountY))) / this.overscrollDistance)) * delta;
                    if (this.amountY < this.maxY) {
                        scrollY(this.maxY);
                    }
                    animating = true;
                }
            }
        }
        if (!animating || (stage = getStage()) == null || !stage.getActionsRequestRendering()) {
            return;
        }
        Gdx.graphics.requestRendering();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float widgetWidth;
        float widgetHeight;
        float boundsY;
        float boundsX;
        Drawable bg = this.style.background;
        Drawable hScrollKnob = this.style.hScrollKnob;
        Drawable vScrollKnob = this.style.vScrollKnob;
        float bgLeftWidth = 0.0f;
        float bgRightWidth = 0.0f;
        float bgTopHeight = 0.0f;
        float bgBottomHeight = 0.0f;
        if (bg != null) {
            bgLeftWidth = bg.getLeftWidth();
            bgRightWidth = bg.getRightWidth();
            bgTopHeight = bg.getTopHeight();
            bgBottomHeight = bg.getBottomHeight();
        }
        float width = getWidth();
        float height = getHeight();
        float scrollbarHeight = hScrollKnob != null ? hScrollKnob.getMinHeight() : 0.0f;
        if (this.style.hScroll != null) {
            scrollbarHeight = Math.max(scrollbarHeight, this.style.hScroll.getMinHeight());
        }
        float scrollbarWidth = vScrollKnob != null ? vScrollKnob.getMinWidth() : 0.0f;
        if (this.style.vScroll != null) {
            scrollbarWidth = Math.max(scrollbarWidth, this.style.vScroll.getMinWidth());
        }
        this.areaWidth = (width - bgLeftWidth) - bgRightWidth;
        this.areaHeight = (height - bgTopHeight) - bgBottomHeight;
        if (this.widget != null) {
            if (this.widget instanceof Layout) {
                Layout layout = (Layout) this.widget;
                widgetWidth = layout.getPrefWidth();
                widgetHeight = layout.getPrefHeight();
            } else {
                widgetWidth = this.widget.getWidth();
                widgetHeight = this.widget.getHeight();
            }
            this.scrollX = this.forceScrollX || (widgetWidth > this.areaWidth && !this.disableX);
            this.scrollY = this.forceScrollY || (widgetHeight > this.areaHeight && !this.disableY);
            boolean fade = this.fadeScrollBars;
            if (!fade) {
                if (this.scrollY) {
                    this.areaWidth -= scrollbarWidth;
                    if (!this.scrollX && widgetWidth > this.areaWidth && !this.disableX) {
                        this.scrollX = true;
                    }
                }
                if (this.scrollX) {
                    this.areaHeight -= scrollbarHeight;
                    if (!this.scrollY && widgetHeight > this.areaHeight && !this.disableY) {
                        this.scrollY = true;
                        this.areaWidth -= scrollbarWidth;
                    }
                }
            }
            this.widgetAreaBounds.set(bgLeftWidth, bgBottomHeight, this.areaWidth, this.areaHeight);
            if (fade) {
                if (this.scrollX && this.scrollY) {
                    this.areaHeight -= scrollbarHeight;
                    this.areaWidth -= scrollbarWidth;
                }
            } else if (this.scrollbarsOnTop) {
                if (this.scrollX) {
                    this.widgetAreaBounds.height += scrollbarHeight;
                }
                if (this.scrollY) {
                    this.widgetAreaBounds.width += scrollbarWidth;
                }
            } else {
                if (this.scrollX && this.hScrollOnBottom) {
                    this.widgetAreaBounds.y += scrollbarHeight;
                }
                if (this.scrollY && !this.vScrollOnRight) {
                    this.widgetAreaBounds.x += scrollbarWidth;
                }
            }
            float widgetWidth2 = this.disableX ? this.areaWidth : Math.max(this.areaWidth, widgetWidth);
            float widgetHeight2 = this.disableY ? this.areaHeight : Math.max(this.areaHeight, widgetHeight);
            this.maxX = widgetWidth2 - this.areaWidth;
            this.maxY = widgetHeight2 - this.areaHeight;
            if (fade && this.scrollX && this.scrollY) {
                this.maxY -= scrollbarHeight;
                this.maxX -= scrollbarWidth;
            }
            scrollX(MathUtils.clamp(this.amountX, 0.0f, this.maxX));
            scrollY(MathUtils.clamp(this.amountY, 0.0f, this.maxY));
            if (this.scrollX) {
                if (hScrollKnob != null) {
                    float hScrollHeight = this.style.hScroll != null ? this.style.hScroll.getMinHeight() : hScrollKnob.getMinHeight();
                    float boundsX2 = this.vScrollOnRight ? bgLeftWidth : bgLeftWidth + scrollbarWidth;
                    float boundsY2 = this.hScrollOnBottom ? bgBottomHeight : (height - bgTopHeight) - hScrollHeight;
                    this.hScrollBounds.set(boundsX2, boundsY2, this.areaWidth, hScrollHeight);
                    if (this.variableSizeKnobs) {
                        this.hKnobBounds.width = Math.max(hScrollKnob.getMinWidth(), (int) ((this.hScrollBounds.width * this.areaWidth) / widgetWidth2));
                    } else {
                        this.hKnobBounds.width = hScrollKnob.getMinWidth();
                    }
                    this.hKnobBounds.height = hScrollKnob.getMinHeight();
                    this.hKnobBounds.x = this.hScrollBounds.x + ((int) ((this.hScrollBounds.width - this.hKnobBounds.width) * getScrollPercentX()));
                    this.hKnobBounds.y = this.hScrollBounds.y;
                } else {
                    this.hScrollBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.hKnobBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            if (this.scrollY) {
                if (vScrollKnob != null) {
                    float vScrollWidth = this.style.vScroll != null ? this.style.vScroll.getMinWidth() : vScrollKnob.getMinWidth();
                    if (this.hScrollOnBottom) {
                        boundsY = (height - bgTopHeight) - this.areaHeight;
                    } else {
                        boundsY = bgBottomHeight;
                    }
                    if (this.vScrollOnRight) {
                        boundsX = (width - bgRightWidth) - vScrollWidth;
                    } else {
                        boundsX = bgLeftWidth;
                    }
                    this.vScrollBounds.set(boundsX, boundsY, vScrollWidth, this.areaHeight);
                    this.vKnobBounds.width = vScrollKnob.getMinWidth();
                    if (this.variableSizeKnobs) {
                        this.vKnobBounds.height = Math.max(vScrollKnob.getMinHeight(), (int) ((this.vScrollBounds.height * this.areaHeight) / widgetHeight2));
                    } else {
                        this.vKnobBounds.height = vScrollKnob.getMinHeight();
                    }
                    if (this.vScrollOnRight) {
                        this.vKnobBounds.x = (width - bgRightWidth) - vScrollKnob.getMinWidth();
                    } else {
                        this.vKnobBounds.x = bgLeftWidth;
                    }
                    this.vKnobBounds.y = this.vScrollBounds.y + ((int) ((this.vScrollBounds.height - this.vKnobBounds.height) * (1.0f - getScrollPercentY())));
                } else {
                    this.vScrollBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.vKnobBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            this.widget.setSize(widgetWidth2, widgetHeight2);
            if (this.widget instanceof Layout) {
                ((Layout) this.widget).validate();
            }
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float parentAlpha) {
        float y;
        if (this.widget != null) {
            validate();
            applyTransform(batch, computeTransform());
            if (this.scrollX) {
                this.hKnobBounds.x = this.hScrollBounds.x + ((int) ((this.hScrollBounds.width - this.hKnobBounds.width) * getVisualScrollPercentX()));
            }
            if (this.scrollY) {
                this.vKnobBounds.y = this.vScrollBounds.y + ((int) ((this.vScrollBounds.height - this.vKnobBounds.height) * (1.0f - getVisualScrollPercentY())));
            }
            float y2 = this.widgetAreaBounds.y;
            if (!this.scrollY) {
                y = y2 - ((int) this.maxY);
            } else {
                y = y2 - ((int) (this.maxY - this.visualAmountY));
            }
            float x = this.widgetAreaBounds.x;
            if (this.scrollX) {
                x -= (int) this.visualAmountX;
            }
            if (!this.fadeScrollBars && this.scrollbarsOnTop) {
                if (this.scrollX && this.hScrollOnBottom) {
                    float scrollbarHeight = this.style.hScrollKnob != null ? this.style.hScrollKnob.getMinHeight() : 0.0f;
                    if (this.style.hScroll != null) {
                        scrollbarHeight = Math.max(scrollbarHeight, this.style.hScroll.getMinHeight());
                    }
                    y += scrollbarHeight;
                }
                if (this.scrollY && !this.vScrollOnRight) {
                    float scrollbarWidth = this.style.hScrollKnob != null ? this.style.hScrollKnob.getMinWidth() : 0.0f;
                    if (this.style.hScroll != null) {
                        scrollbarWidth = Math.max(scrollbarWidth, this.style.hScroll.getMinWidth());
                    }
                    x += scrollbarWidth;
                }
            }
            this.widget.setPosition(x, y);
            if (this.widget instanceof Cullable) {
                this.widgetCullingArea.x = (-this.widget.getX()) + this.widgetAreaBounds.x;
                this.widgetCullingArea.y = (-this.widget.getY()) + this.widgetAreaBounds.y;
                this.widgetCullingArea.width = this.widgetAreaBounds.width;
                this.widgetCullingArea.height = this.widgetAreaBounds.height;
                ((Cullable) this.widget).setCullingArea(this.widgetCullingArea);
            }
            Color color = getColor();
            batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
            if (this.style.background != null) {
                this.style.background.draw(batch, 0.0f, 0.0f, getWidth(), getHeight());
                batch.flush();
            }
            getStage().calculateScissors(this.widgetAreaBounds, this.scissorBounds);
            if (ScissorStack.pushScissors(this.scissorBounds)) {
                drawChildren(batch, parentAlpha);
                batch.flush();
                ScissorStack.popScissors();
            }
            batch.setColor(color.r, color.g, color.b, color.a * parentAlpha * Interpolation.fade.apply(this.fadeAlpha / this.fadeAlphaSeconds));
            if (this.scrollX && this.scrollY && this.style.corner != null) {
                this.style.corner.draw(batch, this.hScrollBounds.width + this.hScrollBounds.x, this.hScrollBounds.y, this.vScrollBounds.width, this.vScrollBounds.y);
            }
            if (this.scrollX) {
                if (this.style.hScroll != null) {
                    this.style.hScroll.draw(batch, this.hScrollBounds.x, this.hScrollBounds.y, this.hScrollBounds.width, this.hScrollBounds.height);
                }
                if (this.style.hScrollKnob != null) {
                    this.style.hScrollKnob.draw(batch, this.hKnobBounds.x, this.hKnobBounds.y, this.hKnobBounds.width, this.hKnobBounds.height);
                }
            }
            if (this.scrollY) {
                if (this.style.vScroll != null) {
                    this.style.vScroll.draw(batch, this.vScrollBounds.x, this.vScrollBounds.y, this.vScrollBounds.width, this.vScrollBounds.height);
                }
                if (this.style.vScrollKnob != null) {
                    this.style.vScrollKnob.draw(batch, this.vKnobBounds.x, this.vKnobBounds.y, this.vKnobBounds.width, this.vKnobBounds.height);
                }
            }
            resetTransform(batch);
        }
    }

    public void fling(float flingTime, float velocityX, float velocityY) {
        this.flingTimer = flingTime;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (!(this.widget instanceof Layout)) {
            return 150.0f;
        }
        float width = ((Layout) this.widget).getPrefWidth();
        if (this.style.background != null) {
            width += this.style.background.getLeftWidth() + this.style.background.getRightWidth();
        }
        if (this.forceScrollY) {
            float scrollbarWidth = this.style.vScrollKnob != null ? this.style.vScrollKnob.getMinWidth() : 0.0f;
            if (this.style.vScroll != null) {
                scrollbarWidth = Math.max(scrollbarWidth, this.style.vScroll.getMinWidth());
            }
            return width + scrollbarWidth;
        }
        return width;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (!(this.widget instanceof Layout)) {
            return 150.0f;
        }
        float height = ((Layout) this.widget).getPrefHeight();
        if (this.style.background != null) {
            height += this.style.background.getTopHeight() + this.style.background.getBottomHeight();
        }
        if (this.forceScrollX) {
            float scrollbarHeight = this.style.hScrollKnob != null ? this.style.hScrollKnob.getMinHeight() : 0.0f;
            if (this.style.hScroll != null) {
                scrollbarHeight = Math.max(scrollbarHeight, this.style.hScroll.getMinHeight());
            }
            return height + scrollbarHeight;
        }
        return height;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        return 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        return 0.0f;
    }

    public void setWidget(Actor widget) {
        if (widget == this) {
            throw new IllegalArgumentException("widget cannot be the ScrollPane.");
        }
        if (this.widget != null) {
            super.removeActor(this.widget);
        }
        this.widget = widget;
        if (widget != null) {
            super.addActor(widget);
        }
    }

    public Actor getWidget() {
        return this.widget;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActor(Actor actor) {
        throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActorAt(int index, Actor actor) {
        throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActorBefore(Actor actorBefore, Actor actor) {
        throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActorAfter(Actor actorAfter, Actor actor) {
        throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        if (actor != this.widget) {
            return false;
        }
        setWidget(null);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float x, float y, boolean touchable) {
        if (x < 0.0f || x >= getWidth() || y < 0.0f || y >= getHeight()) {
            return null;
        }
        if (this.scrollX && this.hScrollBounds.contains(x, y)) {
            return this;
        }
        return (this.scrollY && this.vScrollBounds.contains(x, y)) ? this : super.hit(x, y, touchable);
    }

    protected void scrollX(float pixelsX) {
        this.amountX = pixelsX;
    }

    protected void scrollY(float pixelsY) {
        this.amountY = pixelsY;
    }

    protected void visualScrollX(float pixelsX) {
        this.visualAmountX = pixelsX;
    }

    protected void visualScrollY(float pixelsY) {
        this.visualAmountY = pixelsY;
    }

    protected float getMouseWheelX() {
        return Math.max(this.areaWidth * 0.9f, this.maxX * 0.1f) / 4.0f;
    }

    protected float getMouseWheelY() {
        return Math.max(this.areaHeight * 0.9f, this.maxY * 0.1f) / 4.0f;
    }

    public void setScrollX(float pixels) {
        scrollX(MathUtils.clamp(pixels, 0.0f, this.maxX));
    }

    public float getScrollX() {
        return this.amountX;
    }

    public void setScrollY(float pixels) {
        scrollY(MathUtils.clamp(pixels, 0.0f, this.maxY));
    }

    public float getScrollY() {
        return this.amountY;
    }

    public void updateVisualScroll() {
        this.visualAmountX = this.amountX;
        this.visualAmountY = this.amountY;
    }

    public float getVisualScrollX() {
        if (this.scrollX) {
            return this.visualAmountX;
        }
        return 0.0f;
    }

    public float getVisualScrollY() {
        if (this.scrollY) {
            return this.visualAmountY;
        }
        return 0.0f;
    }

    public float getVisualScrollPercentX() {
        return MathUtils.clamp(this.visualAmountX / this.maxX, 0.0f, 1.0f);
    }

    public float getVisualScrollPercentY() {
        return MathUtils.clamp(this.visualAmountY / this.maxY, 0.0f, 1.0f);
    }

    public float getScrollPercentX() {
        return MathUtils.clamp(this.amountX / this.maxX, 0.0f, 1.0f);
    }

    public void setScrollPercentX(float percentX) {
        scrollX(this.maxX * MathUtils.clamp(percentX, 0.0f, 1.0f));
    }

    public float getScrollPercentY() {
        return MathUtils.clamp(this.amountY / this.maxY, 0.0f, 1.0f);
    }

    public void setScrollPercentY(float percentY) {
        scrollY(this.maxY * MathUtils.clamp(percentY, 0.0f, 1.0f));
    }

    public void setFlickScroll(boolean flickScroll) {
        if (this.flickScroll != flickScroll) {
            this.flickScroll = flickScroll;
            if (flickScroll) {
                addListener(this.flickScrollListener);
            } else {
                removeListener(this.flickScrollListener);
            }
            invalidate();
        }
    }

    public void setFlickScrollTapSquareSize(float halfTapSquareSize) {
        this.flickScrollListener.getGestureDetector().setTapSquareSize(halfTapSquareSize);
    }

    public void scrollTo(float x, float y, float width, float height) {
        scrollTo(x, y, width, height, false, false);
    }

    public void scrollTo(float x, float y, float width, float height, boolean centerHorizontal, boolean centerVertical) {
        float amountX = this.amountX;
        if (centerHorizontal) {
            amountX = (x - (this.areaWidth / 2.0f)) + (width / 2.0f);
        } else {
            if (x + width > this.areaWidth + amountX) {
                amountX = (x + width) - this.areaWidth;
            }
            if (x < amountX) {
                amountX = x;
            }
        }
        scrollX(MathUtils.clamp(amountX, 0.0f, this.maxX));
        float amountY = this.amountY;
        if (centerVertical) {
            amountY = ((this.maxY - y) + (this.areaHeight / 2.0f)) - (height / 2.0f);
        } else {
            if (amountY > ((this.maxY - y) - height) + this.areaHeight) {
                amountY = ((this.maxY - y) - height) + this.areaHeight;
            }
            if (amountY < this.maxY - y) {
                amountY = this.maxY - y;
            }
        }
        scrollY(MathUtils.clamp(amountY, 0.0f, this.maxY));
    }

    public float getMaxX() {
        return this.maxX;
    }

    public float getMaxY() {
        return this.maxY;
    }

    public float getScrollBarHeight() {
        if (!this.scrollX) {
            return 0.0f;
        }
        float height = this.style.hScrollKnob != null ? this.style.hScrollKnob.getMinHeight() : 0.0f;
        return this.style.hScroll != null ? Math.max(height, this.style.hScroll.getMinHeight()) : height;
    }

    public float getScrollBarWidth() {
        if (!this.scrollY) {
            return 0.0f;
        }
        float width = this.style.vScrollKnob != null ? this.style.vScrollKnob.getMinWidth() : 0.0f;
        return this.style.vScroll != null ? Math.max(width, this.style.vScroll.getMinWidth()) : width;
    }

    public float getScrollWidth() {
        return this.areaWidth;
    }

    public float getScrollHeight() {
        return this.areaHeight;
    }

    public boolean isScrollX() {
        return this.scrollX;
    }

    public boolean isScrollY() {
        return this.scrollY;
    }

    public void setScrollingDisabled(boolean x, boolean y) {
        this.disableX = x;
        this.disableY = y;
    }

    public boolean isScrollingDisabledX() {
        return this.disableX;
    }

    public boolean isScrollingDisabledY() {
        return this.disableY;
    }

    public boolean isLeftEdge() {
        return !this.scrollX || this.amountX <= 0.0f;
    }

    public boolean isRightEdge() {
        return !this.scrollX || this.amountX >= this.maxX;
    }

    public boolean isTopEdge() {
        return !this.scrollY || this.amountY <= 0.0f;
    }

    public boolean isBottomEdge() {
        return !this.scrollY || this.amountY >= this.maxY;
    }

    public boolean isDragging() {
        return this.draggingPointer != -1;
    }

    public boolean isPanning() {
        return this.flickScrollListener.getGestureDetector().isPanning();
    }

    public boolean isFlinging() {
        return this.flingTimer > 0.0f;
    }

    public void setVelocityX(float velocityX) {
        this.velocityX = velocityX;
    }

    public float getVelocityX() {
        return this.velocityX;
    }

    public void setVelocityY(float velocityY) {
        this.velocityY = velocityY;
    }

    public float getVelocityY() {
        return this.velocityY;
    }

    public void setOverscroll(boolean overscrollX, boolean overscrollY) {
        this.overscrollX = overscrollX;
        this.overscrollY = overscrollY;
    }

    public void setupOverscroll(float distance, float speedMin, float speedMax) {
        this.overscrollDistance = distance;
        this.overscrollSpeedMin = speedMin;
        this.overscrollSpeedMax = speedMax;
    }

    public void setForceScroll(boolean x, boolean y) {
        this.forceScrollX = x;
        this.forceScrollY = y;
    }

    public boolean isForceScrollX() {
        return this.forceScrollX;
    }

    public boolean isForceScrollY() {
        return this.forceScrollY;
    }

    public void setFlingTime(float flingTime) {
        this.flingTime = flingTime;
    }

    public void setClamp(boolean clamp) {
        this.clamp = clamp;
    }

    public void setScrollBarPositions(boolean bottom, boolean right) {
        this.hScrollOnBottom = bottom;
        this.vScrollOnRight = right;
    }

    public void setFadeScrollBars(boolean fadeScrollBars) {
        if (this.fadeScrollBars != fadeScrollBars) {
            this.fadeScrollBars = fadeScrollBars;
            if (!fadeScrollBars) {
                this.fadeAlpha = this.fadeAlphaSeconds;
            }
            invalidate();
        }
    }

    public void setupFadeScrollBars(float fadeAlphaSeconds, float fadeDelaySeconds) {
        this.fadeAlphaSeconds = fadeAlphaSeconds;
        this.fadeDelaySeconds = fadeDelaySeconds;
    }

    public void setSmoothScrolling(boolean smoothScrolling) {
        this.smoothScrolling = smoothScrolling;
    }

    public void setScrollbarsOnTop(boolean scrollbarsOnTop) {
        this.scrollbarsOnTop = scrollbarsOnTop;
        invalidate();
    }

    public boolean getVariableSizeKnobs() {
        return this.variableSizeKnobs;
    }

    public void setVariableSizeKnobs(boolean variableSizeKnobs) {
        this.variableSizeKnobs = variableSizeKnobs;
    }

    public void setCancelTouchFocus(boolean cancelTouchFocus) {
        this.cancelTouchFocus = cancelTouchFocus;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapes) {
        shapes.flush();
        applyTransform(shapes, computeTransform());
        if (ScissorStack.pushScissors(this.scissorBounds)) {
            drawDebugChildren(shapes);
            ScissorStack.popScissors();
        }
        resetTransform(shapes);
    }

    public static class MyScrollPaneStyle {
        public Drawable background;
        public Drawable corner;
        public Drawable hScroll;
        public Drawable hScrollKnob;
        public Drawable vScroll;
        public Drawable vScrollKnob;

        public MyScrollPaneStyle() {
        }

        public MyScrollPaneStyle(Drawable background, Drawable hScroll, Drawable hScrollKnob, Drawable vScroll, Drawable vScrollKnob) {
            this.background = background;
            this.hScroll = hScroll;
            this.hScrollKnob = hScrollKnob;
            this.vScroll = vScroll;
            this.vScrollKnob = vScrollKnob;
        }

        public MyScrollPaneStyle(ScrollPane.ScrollPaneStyle style) {
            this.background = style.background;
            this.hScroll = style.hScroll;
            this.hScrollKnob = style.hScrollKnob;
            this.vScroll = style.vScroll;
            this.vScrollKnob = style.vScrollKnob;
        }
    }
}
