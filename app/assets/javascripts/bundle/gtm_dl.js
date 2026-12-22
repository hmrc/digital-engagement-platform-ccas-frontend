"use strict";

function _typeof(o) { "@babel/helpers - typeof"; return _typeof = "function" == typeof Symbol && "symbol" == typeof Symbol.iterator ? function (o) { return typeof o; } : function (o) { return o && "function" == typeof Symbol && o.constructor === Symbol && o !== Symbol.prototype ? "symbol" : typeof o; }, _typeof(o); }
function _defineProperty(e, r, t) { return (r = _toPropertyKey(r)) in e ? Object.defineProperty(e, r, { value: t, enumerable: !0, configurable: !0, writable: !0 }) : e[r] = t, e; }
function _toPropertyKey(t) { var i = _toPrimitive(t, "string"); return "symbol" == _typeof(i) ? i : i + ""; }
function _toPrimitive(t, e) { if ("object" != _typeof(t) && "function" != typeof t || !t) return t; for (var i, o, r = _toPrimitive.call, n = "undefined" != typeof Symbol && null != (i = t[Symbol.toPrimitive]), f = n ? 1 : 2; f--;) if ((n || "function" == typeof (i = "string" === e == !f ? t.valueOf : t.toString)) && ("object" != _typeof(o = n ? r.call(i, t, e || "default") : r.call(i, t)) && "function" != typeof o || !o)) return o; throw new TypeError(n ? "@@toPrimitive must return a primitive value." : "Cannot convert object to primitive value"); }
(function (_chatListener$, _chatListener) {
  'use strict';

  function waitForEl(element, successCallback, timeoutCallback) {
    _waitForEl(element, successCallback, timeoutCallback, 0);
  }
  function _waitForEl(selector, successCallback, timeoutCallback, timesCheckedForElement) {
    var timeout = 1000;
    var maxNumberOfAttempts = 9;
    if (document.querySelector(selector) !== null) {
      successCallback();
    } else {
      setTimeout(function () {
        if (timesCheckedForElement == maxNumberOfAttempts) {
          timeoutCallback();
        } else {
          _waitForEl(selector, successCallback, timeoutCallback, timesCheckedForElement + 1);
        }
      }, timeout);
    }
  }
  function getAvailability(nuanceAvailabilityMessage) {
    switch (nuanceAvailabilityMessage) {
      case availabilityMessages.Ready:
        return availabilities.Ready;
      case availabilityMessages.Busy:
        return availabilities.Busy;
      case availabilityMessages.InProgress:
        return availabilities.InProgress;
      case availabilityMessages.Offline:
        return availabilities.Offline;
      case availabilityMessages.InChat:
        return availabilities.InChat;
      default:
        return availabilities.NotResponding;
    }
  }
  var availabilityMessages = Object.freeze({
    Ready: "Advisers are available to chat.",
    Busy: "All of our advisers are busy at the moment. Keep checking this page until the 'speak to an adviser' link becomes available.",
    InProgress: "You are in a webchat.",
    Offline: "Webchat is now closed.",
    InChat: "You are in a webchat. If you cannot access it, you may have another chat window open."
  });
  var availabilities = Object.freeze({
    Ready: "Ready",
    Busy: "Busy",
    InProgress: "In Progress",
    Offline: "Offline",
    InChat: "In Chat",
    NotResponding: "Not Responding",
    NuanceUnavailable: "Nuance Unavailable"
  });
  function parseData(string) {
    var properties = string.split(', ');
    var parsedObject = {};
    Array.prototype.forEach.call(properties, function (property, i) {
      var tup = property.split(':');
      parsedObject[tup[0]] = tup[1];
    });
    return parsedObject;
  }
  function addToDataLayer(status, el, w, d) {
    w.dataLayer = w.dataLayer || [];
    var localData = d.querySelectorAll('[data-gtag]');
    var dataLayerElement = createDataLayerElement(status, el);
    Array.prototype.forEach.call(localData, function (elToAdd, i) {
      dataLayerElement = Object.assign(dataLayerElement, parseData(elToAdd.getAttribute('data-gtag')));
    });
    reportEvent(w, dataLayerElement);
  }
  function createDataLayerElement(status, el) {
    return {
      'event': 'DOMContentLoaded',
      'Status': status,
      'ID': el,
      'Session ID': new Date().getTime() + '.' + Math.random().toString(36).substring(5),
      'Hit TimeStamp': new Date().toUTCString()
    };
  }
  function reportEvent(w, itemToSave) {
    w.dataLayer = w.dataLayer || [];
    w.dataLayer.push(itemToSave);
  }
  function updateDataLayer(el, w, d) {
    var nuanceElement = d.querySelector(el + ' div span');
    if (nuanceElement === null) nuanceElement = d.querySelector(el + ' div div');
    if (nuanceElement === null) return;
    var nuanceText = nuanceElement.innerText;
    addToDataLayer(getAvailability(nuanceText), el, w, d);
  }
  function observeStatus(el, w, d) {
    var elementToObserve = document.querySelector(el);
    var observer = new MutationObserver(function () {
      updateDataLayer(el, w, d);
    });
    observer.observe(elementToObserve, {
      subtree: true,
      childList: true
    });
  }
  function waitForChanges(w, d) {
    w.addEventListener("load", function () {
      waitForNuanceElement$1('#HMRC_Fixed_1', w, d);
    });
  }
  function waitForNuanceElement$1(el, w, d) {
    waitForEl(el + ' div', function () {
      updateDataLayer(el, w, d);
      observeStatus(el, w, d);
    }, function () {
      var the_element = d.querySelector(el);
      if (the_element !== null) {
        the_element.textContent = "Sorry, there’s a problem with this service. Refresh the page to try again.";
      }
      reportEvent(w, createDataLayerElement(availabilities.NuanceUnavailable, el));
      var elements_to_hide = d.querySelectorAll(".hide-text-on-error");
      for (var i = 0; i < elements_to_hide.length; i++) {
        elements_to_hide[i].style.display = 'none';
      }
    });
  }
  function waitForCIAPIFixedChanges(w, d) {
    w.addEventListener("load", function () {
      waitForNuanceElement('#HMRC_CIAPI_Fixed_1', w, d);
    });
  }
  function waitForNuanceElement(el, w, d) {
    waitForEl(el + ' div', function () {
      updateDataLayer(el, w, d);
      observeStatus(el, w, d);
    }, function () {
      var the_element = d.querySelector(el);
      var errorHeading = document.createElement('h2');
      errorHeading.classList.add('govuk-heading-s');
      the_element.textContent = '';
      errorHeading.textContent = "Sorry, there’s a problem with this service. Refresh the page to try again.";
      the_element.appendChild(errorHeading);
      var businessAreaTitle = document.title;
      document.title = errorHeading.textContent;
      var displayingBusinessAreaName = false;
      setInterval(function () {
        document.title = displayingBusinessAreaName ? errorHeading.textContent : businessAreaTitle;
        displayingBusinessAreaName = !displayingBusinessAreaName;
      }, 2000);
      reportEvent(w, createDataLayerElement(availabilities.NuanceUnavailable, el));
      var elements_to_hide = d.querySelectorAll(".hide-text-on-error");
      for (var i = 0; i < elements_to_hide.length; i++) {
        elements_to_hide[i].style.display = 'none';
      }
    });
  }
  var chatListener$1 = (_chatListener$ = {
    downTimeoutDuration: 10000,
    engagementTimeoutDuration: 6000,
    loadingAnimationSelector: '#cui-loading-animation',
    messagingContainerSelector: '#cui-messaging-container',
    nuanceDownTimeout: null,
    engageTimeout: null,
    engaged: false,
    onPageLanding: function onPageLanding(evt) {
      console.log("On Page Landing: data=", evt.data, "page=", evt.page, "reinitialized=", evt.reinitialized);
    },
    onRuleSatisfied: function onRuleSatisfied(evt) {
      console.log("On Rule Satisfied:", evt);
    },
    onExposureQualified: function onExposureQualified(evt) {
      console.log("On Exposure Qualified:", evt);
    },
    chatRequestQ: function chatRequestQ(evt) {
      console.log("chatRequestQ:", evt);
    },
    onServiceInvitation: function onServiceInvitation(evt) {
      console.log("onServiceInvitation:", evt);
    },
    onServiceMissed: function onServiceMissed(evt) {
      console.log("onServiceMissed:", evt);
    },
    onChatLaunched: function onChatLaunched(evt) {
      console.log("Chat Launched: chatID=" + evt.chatID + ",customerID=" + evt.customerID + " Chat Type: " + evt.chatType + " Biz Rule Name: " + evt.bizRuleName + " Event Type: " + evt.evtType);

      // Wait for Nuance div to settle. We should get a "shown" event,
      // but if not, then show anyway but later.
      var self = this;
      setTimeout(function () {
        self.chatHasEngaged();
      }, 2000);
    },
    onChatShown: function onChatShown(evt) {
      console.log("Chat shown:", evt);
      this.chatHasEngaged();
    },
    onChatEvent: function onChatEvent(evt) {
      console.log("Chat event:", evt);
    },
    onBeforeChatClosed: function onBeforeChatClosed(evt) {
      console.log("onBeforeChatClosed:", evt);
    },
    onAgentMsg: function onAgentMsg(evt) {
      console.log("onAgentMsg:", evt);
    },
    onCustomerMsg: function onCustomerMsg(evt) {
      console.log("onCustomerMsg:", evt);
    },
    onChatClosed: function onChatClosed(evt) {
      console.log("Chat Closed: chatID=" + evt.chatID + ", chatType=" + evt.chatType + ", evtType=" + evt.evtType + " Biz Rule Name: " + evt.bizRuleName + ",customerID=" + evt.customerID);
    },
    onC2CStateChanged: function onC2CStateChanged(evt) {
      console.log("C2C State Changed - rule= " + evt.bizRuleName + ", oldstate: " + evt.oldState + ", newstate: " + evt.newState + ",customerID=" + evt.customerID);
    },
    onC2CDisplayed: function onC2CDisplayed(evt) {
      console.log("C2C Displayed - rule= ", evt);
    }
  }, _defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_chatListener$, "onC2CDisplayed", function onC2CDisplayed(evt) {
    console.log("C2C Displayed: Business Rule Name: " + evt.bizRuleName + " Customer ID: " + evt.customerID);
  }), "onC2CClicked", function onC2CClicked(evt) {
    console.log("C2C Clicked: Business Rule Name: " + evt.bizRuleName + " Customer ID: " + evt.customerID);
  }), "onChatEngagedEvent", function onChatEngagedEvent(evt) {
    console.log("Chat Engaged: chatID=" + evt.chatID + ", chatType=" + evt.chatType + ", evtType=" + evt.evtType + " Biz Rule Name: " + evt.bizRuleName + ",customerID=" + evt.customerID);
  }), "onAnyEvent", function onAnyEvent(evt) {
    console.log("Chat any event:", evt);
    if (this.nuanceDownTimeout) {
      console.log("Clear down timeout.");
      clearTimeout(this.nuanceDownTimeout);
      this.nuanceDownTimeout = null;
      this.waitForEngagement();
    }
  }), "waitForEngagement", function waitForEngagement() {
    if (this.engaged) {
      return;
    }
    var self = this;
    this.engageTimeout = setTimeout(function () {
      console.log("Chat did not start...");
      self.technicalError();
    }, this.engagementTimeoutDuration);
  }), "chatHasEngaged", function chatHasEngaged() {
    if (this.engageTimeout) {
      clearTimeout(this.engageTimeout);
      this.engageTimeout = null;
    }
    this.engaged = true;
    if (document.getElementById("cui-technical-error")) {
      document.getElementById("cui-technical-error").style.display = 'none';
    }
    this.showNuanceDiv();
  }), "showNuanceDiv", function showNuanceDiv() {
    console.log("showNuanceDiv");
    if (document.getElementById("cui-loading-animation")) {
      document.getElementById("cui-loading-animation").style.display = 'none';
    }
    if (document.getElementById("cui-messaging-container")) {
      document.getElementById("cui-messaging-container").style.display = 'block';
    }
    if (document.getElementById("#ciapiSkin")) {
      document.getElementById("cui-technical-error").style.display = 'none';
    }
  }), "showLoadingAnimation", function showLoadingAnimation() {
    if (document.getElementById("cui-loading-animation")) {
      document.getElementById("cui-loading-animation").style.display = 'block';
    }
    if (document.getElementById("cui-messaging-container")) {
      document.getElementById("cui-messaging-container").style.display = 'block';
    }
  }), "technicalError", function technicalError() {
    var errorEle = document.getElementById("error-message");
    if (errorEle) {
      if (errorEle.classList.contains("chat-in-progress")) {
        errorEle.innerHTML = "<p class='cui-technical-error error-message'> You've already started a chat in another tab or window. Return to the chat to continue your conversation. </p>";
      } else {
        errorEle.innerHTML = '<p class="cui-technical-error error-message">Sorry, there’s a problem with this service. Refresh the page to try again.</p>';
      }
    }
    this.showNuanceDiv();
  }), "waitForSignsOfLife", function waitForSignsOfLife() {
    var self = this;
    this.nuanceDownTimeout = setTimeout(function () {
      self.technicalError();
    }, this.downTimeoutDuration);
  }), _defineProperty(_defineProperty(_defineProperty(_chatListener$, "loadFunction", null), "startup", function startup(w) {
    var self = this;
    this.loadFunction = function () {
      self.showLoadingAnimation();
      self.waitForSignsOfLife();
    };
    w.addEventListener("load", this.loadFunction);
  }), "shutdown", function shutdown(w) {
    w.removeEventListener("load", this.loadFunction);
  }));
  function initChatListener$1(w) {
    w.InqRegistry = {
      listeners: [chatListener$1]
    };
    chatListener$1.startup(w);
  }
  var chatListener = (_chatListener = {
    downTimeoutDuration: 9000,
    loadingTextSelector: '.webchat-loading-text',
    messagingContainerSelector: '.webchat-messaging-container',
    nuanceDownTimeout: null,
    onPageLanding: function onPageLanding(evt) {
      console.log("On Page Landing: data=", evt.data, "page=", evt.page, "reinitialized=", evt.reinitialized);
    },
    onRuleSatisfied: function onRuleSatisfied(evt) {
      console.log("On Rule Satisfied:", evt);
    },
    onExposureQualified: function onExposureQualified(evt) {
      console.log("On Exposure Qualified:", evt);
    },
    chatRequestQ: function chatRequestQ(evt) {
      console.log("chatRequestQ:", evt);
    },
    onServiceInvitation: function onServiceInvitation(evt) {
      console.log("onServiceInvitation:", evt);
    },
    onServiceMissed: function onServiceMissed(evt) {
      console.log("onServiceMissed:", evt);
    },
    onChatLaunched: function onChatLaunched(evt) {
      console.log("Chat Launched: chatID=" + evt.chatID + ",customerID=" + evt.customerID + " Chat Type: " + evt.chatType + " Biz Rule Name: " + evt.bizRuleName + " Event Type: " + evt.evtType);
    },
    onChatShown: function onChatShown(evt) {
      console.log("Chat shown:", evt);
    },
    onChatEvent: function onChatEvent(evt) {
      console.log("Chat event:", evt);
    },
    onBeforeChatClosed: function onBeforeChatClosed(evt) {
      console.log("onBeforeChatClosed:", evt);
    },
    onAgentMsg: function onAgentMsg(evt) {
      console.log("onAgentMsg:", evt);
    },
    onCustomerMsg: function onCustomerMsg(evt) {
      console.log("onCustomerMsg:", evt);
    },
    onChatClosed: function onChatClosed(evt) {
      console.log("Chat Closed: chatID=" + evt.chatID + ", chatType=" + evt.chatType + ", evtType=" + evt.evtType + " Biz Rule Name: " + evt.bizRuleName + ",customerID=" + evt.customerID);
    },
    onC2CStateChanged: function onC2CStateChanged(evt) {
      console.log("C2C State Changed = ", evt);
      this.chatHasEngaged();
    },
    onC2CDisplayed: function onC2CDisplayed(evt) {
      console.log("C2C Displayed - rule= ", evt);
    }
  }, _defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_defineProperty(_chatListener, "onC2CDisplayed", function onC2CDisplayed(evt) {
    console.log("C2C Displayed: Business Rule Name: " + evt.bizRuleName + " Customer ID: " + evt.customerID);
  }), "onC2CClicked", function onC2CClicked(evt) {
    console.log("C2C Clicked: Business Rule Name: " + evt.bizRuleName + " Customer ID: " + evt.customerID);
  }), "onChatEngagedEvent", function onChatEngagedEvent(evt) {
    console.log("Chat Engaged: chatID=" + evt.chatID + ", chatType=" + evt.chatType + ", evtType=" + evt.evtType + " Biz Rule Name: " + evt.bizRuleName + ",customerID=" + evt.customerID);
  }), "onAnyEvent", function onAnyEvent(evt) {
    console.log("Chat any event:", evt);
  }), "chatHasEngaged", function chatHasEngaged() {
    if (this.nuanceDownTimeout) {
      clearTimeout(this.nuanceDownTimeout);
      this.nuanceDownTimeout = null;
    }
    this.showNuanceDiv();
  }), "showElements", function showElements(selector, displayState) {
    var elements = document.querySelectorAll(selector);
    for (var i = 0; i < elements.length; ++i) {
      elements[i].style.display = displayState ? "block" : "none";
    }
  }), "showNuanceDiv", function showNuanceDiv() {
    console.log("show Nuance Div text...");
    this.showElements(this.loadingTextSelector, false);
    this.showElements(this.messagingContainerSelector, true);
  }), "showLoadingText", function showLoadingText() {
    this.showElements(this.messagingContainerSelector, false);
    this.showElements(this.loadingTextSelector, true);
  }), "technicalError", function technicalError() {
    this.showNuanceDiv();
  }), "waitForSignsOfLife", function waitForSignsOfLife() {
    var self = this;
    this.nuanceDownTimeout = setTimeout(function () {
      self.showNuanceDiv();
    }, this.downTimeoutDuration);
  }), _defineProperty(_defineProperty(_defineProperty(_chatListener, "loadFunction", null), "startup", function startup(w) {
    var self = this;
    this.loadFunction = function () {
      self.showLoadingText();
      self.waitForSignsOfLife();
    };
    w.addEventListener("load", this.loadFunction);
  }), "shutdown", function shutdown(w) {
    w.removeEventListener("load", this.loadFunction);
  }));
  function initChatListener(w) {
    w.InqRegistry = {
      listeners: [chatListener]
    };
    chatListener.startup(w);
  }
  if (!window.isCUI) {
    waitForChanges(window, document);
    if (!window.location.pathname.includes("virtual-assistant")) {
      initChatListener(window);
    }
  } else {
    if (document.getElementById("HMRC_CIAPI_Fixed_1")) {
      waitForCIAPIFixedChanges(window, document);
    }
    initChatListener$1(window);
  }
})();