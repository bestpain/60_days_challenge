type ApiResponse<T> =
  | {
      success: true;
      data: T;
    }
  | {
      success: false;
      error: {
        code: string;
      };
    };

type User = {
  name: string;
  id: number;
};

function mockApi<T>(url: string): Promise<T> {
  if (url.startsWith("/user")) {
    return Promise.resolve({
      id: 10,
      name: "Rahul",
    } as T);
  }

  return Promise.resolve({
    id: 101,
    productName: "Laptop",
    amount: 50000,
  } as T);
}

async function fetchApi<T>(url: string): Promise<ApiResponse<T>> {
  const data = await mockApi<T>(url).then((res) => res);
  return {
    success: true,
    data,
  };
}

fetchApi<User>("/user/1").then((res) => console.log(res));
