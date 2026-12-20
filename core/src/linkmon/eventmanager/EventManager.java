package com.linkmon.eventmanager;

import com.linkmon.eventmanager.controller.ControllerEvent;
import com.linkmon.eventmanager.controller.ControllerListener;
import com.linkmon.eventmanager.input.InputEvent;
import com.linkmon.eventmanager.input.InputListener;
import com.linkmon.eventmanager.messages.MessageEvent;
import com.linkmon.eventmanager.messages.MessageListener;
import com.linkmon.eventmanager.model.ModelEvent;
import com.linkmon.eventmanager.model.ModelListener;
import com.linkmon.eventmanager.network.NetworkEvent;
import com.linkmon.eventmanager.network.NetworkListener;
import com.linkmon.eventmanager.screen.ScreenEvent;
import com.linkmon.eventmanager.screen.ScreenListener;
import com.linkmon.eventmanager.view.ViewEvent;
import com.linkmon.eventmanager.view.ViewListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class EventManager {
    private List<ViewListener> viewListeners = new ArrayList();
    private List<ScreenListener> screenListeners = new ArrayList();
    private List<ScreenListener> screenListenersQueue = new ArrayList();
    private List<MessageListener> messageListeners = new ArrayList();
    private List<ControllerListener> controllerListeners = new ArrayList();
    private List<NetworkListener> networkListeners = new ArrayList();
    private List<ModelListener> modelListeners = new ArrayList();
    private Stack<InputListener> inputListeners = new Stack<>();

    public synchronized void addModelListener(ModelListener listener) {
        if (!this.modelListeners.contains(listener)) {
            this.modelListeners.add(listener);
        }
    }

    public synchronized void addScreenListener(ScreenListener listener) {
        if (!this.screenListeners.contains(listener)) {
            this.screenListenersQueue.add(listener);
        }
    }

    public synchronized void addControllerListener(ControllerListener listener) {
        if (!this.controllerListeners.contains(listener)) {
            this.controllerListeners.add(listener);
        }
    }

    public synchronized void addInputListener(InputListener listener) {
        if (!this.inputListeners.contains(listener)) {
            this.inputListeners.add(listener);
        }
    }

    public synchronized void addMessageListener(MessageListener listener) {
        if (!this.messageListeners.contains(listener)) {
            this.messageListeners.add(listener);
        }
    }

    public synchronized void addViewListener(ViewListener listener) {
        if (!this.viewListeners.contains(listener)) {
            this.viewListeners.add(listener);
        }
    }

    public synchronized void addNetworkListener(NetworkListener listener) {
        if (!this.networkListeners.contains(listener)) {
            this.networkListeners.add(listener);
        }
    }

    public synchronized void notify(GameEvent event) {
        if (event.getClass() == MessageEvent.class) {
            for (MessageListener listener : this.messageListeners) {
                listener.onNotify((MessageEvent) event);
            }
        } else if (event.getClass() == InputEvent.class) {
            for (int i = 0; i < this.inputListeners.size(); i++) {
                InputListener listener2 = this.inputListeners.get((this.inputListeners.size() - 1) - i);
                if (listener2.onNotify((InputEvent) event)) {
                    break;
                }
            }
        } else if (event.getClass() == ModelEvent.class) {
            for (ModelListener listener3 : this.modelListeners) {
                listener3.onNotify((ModelEvent) event);
            }
        } else if (event.getClass() == ScreenEvent.class) {
            for (ScreenListener listener4 : this.screenListenersQueue) {
                this.screenListeners.add(listener4);
            }
            this.screenListenersQueue.clear();
            for (ScreenListener listener5 : this.screenListeners) {
                listener5.onNotify((ScreenEvent) event);
            }
        } else if (event.getClass() == ViewEvent.class) {
            for (ViewListener listener6 : this.viewListeners) {
                listener6.onNotify((ViewEvent) event);
            }
        } else if (event.getClass() == ControllerEvent.class) {
            for (ControllerListener listener7 : this.controllerListeners) {
                if (listener7.onNotify((ControllerEvent) event)) {
                    break;
                }
            }
        } else if (event.getClass() == NetworkEvent.class) {
            for (NetworkListener listener8 : this.networkListeners) {
                if (listener8.onNotify((NetworkEvent) event)) {
                    break;
                }
            }
        }
    }

    public synchronized void removeNetworkListener(NetworkListener listener) {
        this.networkListeners.remove(listener);
    }

    public synchronized void removeViewListener(ViewListener listener) {
        this.viewListeners.remove(listener);
    }

    public synchronized void removeInputListener(InputListener listener) {
        this.inputListeners.remove(listener);
    }

    public synchronized void removeModelListener(ModelListener listener) {
        this.modelListeners.remove(listener);
    }

    public void unregisterAllListeners() {
        this.networkListeners.clear();
        this.inputListeners.clear();
        this.modelListeners.clear();
        this.viewListeners.clear();
        this.screenListeners.clear();
        this.screenListenersQueue.clear();
        this.messageListeners.clear();
        this.controllerListeners.clear();
    }
}
