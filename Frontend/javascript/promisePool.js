async function promisePool(tasks, concurrency) {
  const responses = [];
  let nextTask = 0;

  async function worker() {
    while (nextTask < tasks.length) {
      const currentTask = nextTask++;

      responses[currentTask] = await tasks[currentTask]();
    }
  }

  const workers = [];

  for (let i = 0; i < Math.min(concurrency, tasks.length); i++) {
    workers.push(worker());
  }

  await Promise.all(workers);

  return responses;
}

async function promisePoolOld(tasks, concurrency) {
  let responses = [];
  for (let i = 0; i < tasks.length; i++) {
    for (let j = i; j < concurrency; j++) {
      new Promise((resolve) => resolve(tasks[j]())).then(
        (result) => (responses[j] = result),
      );
      i = i + concurrency;
    }
  }
  return responses;
}

const createTask = (id, delay) => {
  return () =>
    new Promise((resolve) => {
      setTimeout(() => {
        console.log(`Task ${id} completed`);
        resolve(id);
      }, delay);
    });
};

const tasks = [
  createTask(1, 1000),
  createTask(2, 500),
  createTask(3, 300),
  createTask(4, 400),
  createTask(5, 200),
];

promisePool(tasks, 3);
console.log("ADsfgda");
