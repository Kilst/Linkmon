package com.linkmon.eventmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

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
import com.linkmon.eventmanager.viewmodel.ViewModelEvent;
import com.linkmon.eventmanager.viewmodel.ViewModelListener;
import com.linkmon.model.minigames.coinroll.CoinRoll;
import com.linkmon.view.screens.Shop;

public class EventManager {
	
	private List<ViewListener> viewListeners;
	private List<ScreenListener> screenListeners;
	private List<ScreenListener> screenListenersQueue;
	private List<MessageListener> messageListeners;
	private List<ControllerListener> controllerListeners;
	private List<NetworkListener> networkListeners;
	private List<ModelListener> modelListeners;
	private List<ViewModelListener> viewModelListeners;
	
	private Stack<InputListener> inputListeners;
	
	public EventManager() {
		viewListeners = new ArrayList<ViewListener>();
		screenListeners = new ArrayList<ScreenListener>();
		screenListenersQueue = new ArrayList<ScreenListener>();
		messageListeners = new ArrayList<MessageListener>();
		controllerListeners = new ArrayList<ControllerListener>();
		networkListeners = new ArrayList<NetworkListener>();
		modelListeners = new ArrayList<ModelListener>();
		viewModelListeners = new ArrayList<ViewModelListener>();
		inputListeners = new Stack<InputListener>();
	}
	
	public synchronized void addModelListener(ModelListener listener) {
		// TODO Auto-generated method stub
		if (!modelListeners.contains(listener))
			modelListeners.add(listener);
	}
	
	public synchronized void addScreenListener(ScreenListener listener) {
		if (!screenListeners.contains(listener))
			screenListenersQueue.add(listener);
	}
	
	public synchronized void addControllerListener(ControllerListener listener) {
		if (!controllerListeners.contains(listener))
			controllerListeners.add(listener);
	}
	
	public synchronized void addInputListener(InputListener listener) {
		if (!inputListeners.contains(listener))
			inputListeners.add(listener);
	}
	
	public synchronized void addMessageListener(MessageListener listener) {
		if (!messageListeners.contains(listener))
			messageListeners.add(listener);
	}
	
	public synchronized void addViewListener(ViewListener listener) {
		if (!viewListeners.contains(listener))
			viewListeners.add(listener);
	}
	
	public synchronized void addNetworkListener(NetworkListener listener) {
		if (!networkListeners.contains(listener))
			networkListeners.add(listener);
	}
	
	public synchronized void notify(GameEvent event) {
		
		if (event.getClass() == MessageEvent.class) {
			for (MessageListener listener : messageListeners) {
				
				listener.onNotify((MessageEvent)event);
				
			}
		}
		
		else if (event.getClass() == InputEvent.class) {
			
			// Seemed the easiest way to get FILO
			
			for (int i = 0; i < inputListeners.size(); i++) {
				
				InputListener listener = inputListeners.get(inputListeners.size()-1 - i);
				if(listener.onNotify((InputEvent)event) == true)
					break;
			}
		}
		
		else if (event.getClass() == ModelEvent.class) {
			for (ModelListener listener : modelListeners) {
				
				listener.onNotify((ModelEvent)event);
				
			}
		}
		
		else if (event.getClass() == ScreenEvent.class) {
			for (ScreenListener listener : screenListenersQueue) {
				screenListeners.add(listener);
			}
			
			screenListenersQueue.clear();
			for (ScreenListener listener : screenListeners) {
				
				listener.onNotify((ScreenEvent)event);
				
			}
		}
		
		else if (event.getClass() == ViewEvent.class) {
			for (ViewListener listener : viewListeners) {
				
				listener.onNotify((ViewEvent)event);
				
			}
		}
		
		else if (event.getClass() == ControllerEvent.class) {
			for (ControllerListener listener : controllerListeners) {
				
				if(listener.onNotify((ControllerEvent)event) == true)
					break;
				
			}
		}
		
		else if (event.getClass() == NetworkEvent.class) {
			for (NetworkListener listener : networkListeners) {
				
				if(listener.onNotify((NetworkEvent)event) == true)
					break;
				
			}
		}
		
		else if (event.getClass() == ViewModelEvent.class) {
			for (ViewModelListener listener : viewModelListeners) {
				
				listener.onNotify((ViewModelEvent<?>)event);
			}
		}
	}

	public synchronized void removeNetworkListener(NetworkListener listener) {
		// TODO Auto-generated method stub
		networkListeners.remove(listener);
	}

	public synchronized void removeViewListener(ViewListener listener) {
		// TODO Auto-generated method stub
		viewListeners.remove(listener);
	}

	public synchronized void removeInputListener(InputListener listener) {
		// TODO Auto-generated method stub
		inputListeners.remove(listener);
	}

	public synchronized void removeModelListener(ModelListener listener) {
		// TODO Auto-generated method stub
		modelListeners.remove(listener);
	}

	public void removeScreenListener(ScreenListener listener) {
		// TODO Auto-generated method stub
		screenListeners.remove(listener);
	}

	public void addViewModelListener(ViewModelListener listener) {
		// TODO Auto-generated method stub
		viewModelListeners.add(listener);
	}
	
	public void removeViewModelListener(ViewModelListener listener) {
		// TODO Auto-generated method stub
		viewModelListeners.remove(listener);
	}
}
