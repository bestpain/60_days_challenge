import { useEffect, useRef, useState } from "react";

export const useDebounce = (val, delay = 3000) => {
  let timeout = useRef(null);
  const [value, setValue] = useState();

  useEffect(() => {
    timeout.current = setTimeout(() => setValue(val), delay);

    return () => {
      if (timeout.current) clearTimeout(timeout.current);
    };
  }, [val]);

  return value;
};
