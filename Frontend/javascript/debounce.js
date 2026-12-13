const debounce = (fn, delay) => {
  let timeout = null;
  return (...args) => {
    if (timeout) clearTimeout(timeout);
    timeout = setTimeout(() => fn(...args), delay);
  };
};

const search = (term) => {
  console.log("Api call: ", term);
};

const debouncedSearch = debounce(search, 3000);

debouncedSearch("aaa");
debouncedSearch("bbb");
debouncedSearch("ccc");
