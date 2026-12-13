async function fetchUser() {
  // simulate API
  return new Promise((res) =>
    setTimeout(() => res({ name: "pd", id: 555 }), 1000),
  );
}

async function fetchOrders(userId) {
  // simulate API
  return new Promise((res) =>
    setTimeout(() => res({ productname: "latpop", userId }), 1000),
  );
}

async function fetchRecommendations(userId) {
  // simulate API
  return new Promise((res) =>
    setTimeout(() => res({ newItems: "iphone", userId }), 1000),
  );
}

const fetchUserData = async () => {
  const start = performance.now();

  const user = await fetchUser();
  const orders = await fetchOrders(user.id);
  const recommendations = await fetchRecommendations(user.id);

  console.log({
    user,
    orders,
    recommendations,
    time: performance.now() - start,
  });
};

// fetchUserData();

const executeConcurrently = async () => {
  const start = performance.now();
  const user = await fetchUser();

  const result = await Promise.all([
    fetchOrders(user.id),
    fetchRecommendations(user.id),
  ]);
  console.log(performance.now() - start);
  result.forEach((data) => console.log(data));
};

// executeConcurrently();

const executeConcurrentlyV2 = async () => {
  const start = performance.now();
  try {
    const user = await fetchUser();
    const result = await Promise.allSettled([
      fetchOrders(user.id),
      fetchRecommendations(user.id),
    ]);
    result.forEach((data) => console.log(data));

    console.log(performance.now() - start);
  } catch {
    console.log("errro");
  }
};

executeConcurrentlyV2();
