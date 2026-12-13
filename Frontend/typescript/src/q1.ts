type User = {
  id: number;
  name: string;
  email: string;
  role: "ADMIN" | "USER";
  createdAt: string;
  isActive: boolean;
};

const users: User[] = [
  {
    id: 1,
    name: "Rahul",
    email: "rahul@example.com",
    role: "ADMIN",
    createdAt: "2026-09-01",
    isActive: true,
  },
  {
    id: 2,
    name: "Priya",
    email: "priya@example.com",
    role: "USER",
    createdAt: "2026-09-05",
    isActive: true,
  },
];

type CreateUser = Omit<User, "id" | "createdAt">;

const newUser: CreateUser = {
  name: "Amit",
  email: "amit@example.com",
  role: "USER",
  isActive: true,
};

type UserTableRow = Omit<User, "email" | "createdAt">;

const row: UserTableRow = {
  id: 1,
  name: "Rahul",
  role: "ADMIN",
  isActive: true,
};

type STATUS = "loading" | "success" | "error";

type ApiState<T> =
  | { status: "loading" }
  | { status: "success"; data: T }
  | { status: "error"; message: string };

function render(state: ApiState<User[]>) {
  if (state.status === "loading") {
    // What properties should TypeScript allow here?
    console.log(state.status);
  }

  if (state.status === "success") {
    // What is state.data?
    console.log(state.data);
  }

  if (state.status === "error") {
    // What is state.message?
    console.log(state.error.message);
  }
}

// ----------------------------------------

type _User = {
  id: number;
  name: string;
  role: "ADMIN" | "USER";
};

type UserUpdate = Omit<_User, "name" | "role"> &
  Partial<Pick<_User, "name" | "role">>;

const update1: UserUpdate = {
  id: 1,
};

const update2: UserUpdate = {
  id: 1,
  name: "Rahul",
};

const update3: UserUpdate = {
  id: 1,
  role: "ADMIN",
};

const update4: UserUpdate = {
  id: 1,
  name: "Rahul",
  role: "ADMIN",
};

// const invalid: UserUpdate = {
//   name: "Rahul",
// };
