type ApiResponse =
  | {
      success: true;
      data: {
        id: number;
        name: string;
      };
    }
  | {
      success: false;
      error: {
        code: string;
        message: string;
      };
    };

function handleResponse(response: ApiResponse) {
  if (response.success) {
    console.log("User: ", response.data.id + " " + response.data.name);
  } else {
    console.log("Error", response.error.code);
  }
}

const successResponse: ApiResponse = {
  success: true,
  data: {
    id: 10,
    name: "Rahul",
  },
};

const errorResponse: ApiResponse = {
  success: false,
  error: {
    code: "USER_NOT_FOUND",
    message: "User does not exist",
  },
};

handleResponse(successResponse);
handleResponse(errorResponse);
