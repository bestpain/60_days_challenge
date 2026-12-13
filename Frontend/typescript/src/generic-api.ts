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

type Order = {
  productName: string;
  id: number;
};

function handleResponse(response: ApiResponse<User>) {
  if (response.success) {
    console.log("User: ", response.data.id + " " + response.data.name);
  } else {
    console.log("Error", response.error.code);
  }
}

function orderResponse(response: ApiResponse<Order>) {
  if (response.success) {
    console.log("User: ", response.data.id + " " + response.data.productName);
  } else {
    console.log("Error", response.error.code);
  }
}

function userResponse(response: ApiResponse<User[]>) {
  if (response.success) {
    response.data.forEach((user: User) =>
      console.log("User: ", user.id + " " + user.name),
    );
  } else {
    console.log("Error", response.error.code);
  }
}

const successResponse: ApiResponse<User> = {
  success: true,
  data: {
    id: 10,
    name: "Rahul",
  },
};

const errorResponse: ApiResponse<User> = {
  success: false,
  error: {
    code: "USER_NOT_FOUND",
  },
};

handleResponse(successResponse);
handleResponse(errorResponse);
