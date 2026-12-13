type User = {
  id: number;
  name: string;
  email: string;
  age: number;
};

type CreateUserRequest = Omit<User, "id">;

type UpdateUserRequest = Partial<Pick<User, "age" | "email" | "name">>;

const updateUser = (user: UpdateUserRequest) => {};

updateUser({ age: 11 });
