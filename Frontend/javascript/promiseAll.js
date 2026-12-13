async function myPromiseAll(promises) {
  let responses = [];
  for (let i = 0; i < promises.length; i++) {
    responses[i] = await promises[i];
  }
  return responses;
}

let p1 = new Promise((resolve) => resolve(10));
let p2 = Promise.resolve(100);
let p3 = new Promise((resolve) => setTimeout(() => resolve(1000), 1000));
let p4 = new Promise((resolve) =>
  fetch("https://dummyjson.com/users").then((response) => resolve(response)),
);

myPromiseAll([p1, p2, p3, p4]).then((result) => console.log(result));
