const debounce = (fn, delay, immediate) => {
  let timeout = null;

  return (...args) => {
    if (immediate) {
      if (!timeout) {
        fn(...args);
        timeout = setTimeout(() => {
          timeout = null;
        }, delay);
      }
    } else {
      if (timeout) clearTimeout(timeout);
      timeout = setTimeout(() => fn(...args), delay);
    }
  };
};

const search = (term) => {
  console.log("Api call: ", term);
};

const debouncedSearch = debounce(search, 3000, true);

debouncedSearch("aaa");
debouncedSearch("bbb");
debouncedSearch("ccc");

setTimeout(() => debouncedSearch("ddd"), 3500);
