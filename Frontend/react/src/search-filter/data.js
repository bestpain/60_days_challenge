const firstNames = [
  "Rahul",
  "Amit",
  "Priya",
  "Neha",
  "Rohit",
  "Ankit",
  "Sneha",
  "Vikas",
  "Pooja",
  "Karan",
];

const lastNames = [
  "Sharma",
  "Kumar",
  "Singh",
  "Patel",
  "Verma",
  "Gupta",
  "Sinha",
  "Mishra",
  "Das",
  "Mehta",
];

export const userDummyData = Array.from({ length: 5000 }, (_, index) => {
  const firstName = firstNames[index % firstNames.length];
  const lastName =
    lastNames[Math.floor(index / firstNames.length) % lastNames.length];

  return {
    id: index + 1,
    name: `${firstName} ${lastName}`,
    email: `${firstName.toLowerCase()}.${lastName.toLowerCase()}${index + 1}@example.com`,
  };
});
