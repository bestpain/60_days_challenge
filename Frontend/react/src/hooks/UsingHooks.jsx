import { useEffect, useState } from "react";
import { useDebounce } from "./useDebounce";

const UsingHooks = () => {
  const [searchTerm, setSearchTerm] = useState("");

  const debouncedValue = useDebounce(searchTerm);

  useEffect(() => {
    console.log("sdsd");
  }, [debouncedValue]);

  return (
    <div>
      <input
        value={searchTerm}
        onChange={(e) => setSearchTerm(e.target.value)}
      />
    </div>
  );
};

export default UsingHooks;
