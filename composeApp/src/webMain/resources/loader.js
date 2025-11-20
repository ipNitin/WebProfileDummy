
/**
 * Generic JSON fetcher / resource resolver for index.html
 *
 * - __resourcePromises[url] => Promise resolving to parsed JSON for that url
 * - __resourceCache[url]    => cached parsed JSON (available synchronously after fetch resolves)
 * - __resourceErrors[url]   => any error encountered for that url
 *
 * Exposed helpers:
 *   __fetchResource(url, { forceReload: boolean }) -> Promise(JSON)
 *   __getResourceSync(url) -> JSON | undefined
 *   __onResource(url, callback) -> register callback(data) when resource available (can be called multiple times)
 *
 * The caller (Kotlin) should perform validation / shape-checking of the returned object.
 */
(function () {
  if (typeof window === "undefined") return;

  window.__resourcePromises = window.__resourcePromises || {};
  window.__resourceCache = window.__resourceCache || {};
  window.__resourceErrors = window.__resourceErrors || {};
  window.__resourceCallbacks = window.__resourceCallbacks || {}; // map url -> [callbacks]

  window.__fetchResource = function (url, opts) {
    opts = opts || {};
    var forceReload = !!opts.forceReload;

    // return cache synchronously if already loaded and no forced reload requested
    if (!forceReload && window.__resourceCache[url] !== undefined) {
      return Promise.resolve(window.__resourceCache[url]);
    }

    // if a promise already in-flight and not forced -> return it
    if (!forceReload && window.__resourcePromises[url]) {
      return window.__resourcePromises[url];
    }

    // create a new promise for this url
    var p = fetch(url, { method: "GET", cache: opts.cache || "default", credentials: opts.credentials || "same-origin" })
      .then(function (resp) {
        if (!resp.ok) throw new Error("Failed to fetch " + url + ": " + resp.status);
        return resp.json();
      })
      .then(function (data) {
        // store cache & clear any previous error
        window.__resourceCache[url] = data;
        window.__resourceErrors[url] = undefined;

        // call any callbacks registered for this url
        try {
          var cbs = window.__resourceCallbacks[url];
          if (Array.isArray(cbs)) {
            cbs.forEach(function (cb) {
              try { cb(data); } catch (e) { console.warn("resource callback threw", e); }
            });
          }
        } catch (e) {
          console.warn("Error running resource callbacks", e);
        }

        return data;
      })
      .catch(function (err) {
        // store the error for introspection
        window.__resourceErrors[url] = String(err);
        // don't leave a stale promise around
        window.__resourcePromises[url] = undefined;
        throw err;
      });

    // store the in-flight promise
    window.__resourcePromises[url] = p;
    return p;
  };

  // synchronous accessor (undefined if not yet loaded)
  window.__getResourceSync = function (url) {
    return window.__resourceCache[url];
  };

  // register an on-available callback for url (will be called immediately if already loaded)
  window.__onResource = function (url, cb) {
    if (typeof cb !== "function") return;
    window.__resourceCallbacks[url] = window.__resourceCallbacks[url] || [];
    window.__resourceCallbacks[url].push(cb);
    // if already loaded, call immediately (async)
    var data = window.__resourceCache[url];
    if (data !== undefined) {
      try { setTimeout(function () { cb(data); }, 0); } catch (e) { /* ignore */ }
    }
  };

  // optional helper to clear cache for a url (used by admin or after an update)
  window.__clearResourceCache = function (url) {
    delete window.__resourceCache[url];
    delete window.__resourcePromises[url];
    delete window.__resourceErrors[url];
  };

  // convenience: expose a small list of currently known urls (for debugging)
  window.__listCachedResourceUrls = function () {
    return Object.keys(window.__resourceCache || {});
  };
})();
