const users = [
  { name: "John", department: "Engineering" },
  { name: "Alice", department: "HR" },
  { name: "Bob", department: "Engineering" },
  { name: "David", department: "Finance" },
  { name: "Sarah", department: "HR" },
];

function groupBy(array, key) {
  let output = {};
  array.forEach((arr) => {
    let extractKey = arr[key];
    if (Object.hasOwn(output, extractKey)) {
      output[extractKey] = [...output[extractKey], arr];
    } else {
      output[extractKey] = [arr];
    }
  });
  return output;
}

console.log(groupBy(users, "department"));
