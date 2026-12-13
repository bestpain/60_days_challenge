const orders = [
  { id: 1, customer: "A", amount: 100, status: "PAID" },
  { id: 2, customer: "B", amount: 200, status: "FAILED" },
  { id: 3, customer: "A", amount: 300, status: "PAID" },
  { id: 4, customer: "B", amount: 400, status: "PAID" },
];

function groupByCustomer(orders) {
  let customerGroups = {};

  orders.forEach((order) => {
    if (order.status === "FAILED") return;
    let customerName = order.customer;
    if (Object.hasOwn(customerGroups, customerName)) {
      let orderSummary = customerGroups[customerName];
      orderSummary.totalAmount += order.amount;
      orderSummary.successfulOrders += 1;
    } else {
      customerGroups[customerName] = {
        customer: customerName,
        totalAmount: order.amount,
        successfulOrders: 1,
      };
    }
  });

  return Object.values(customerGroups).sort(
    (a, b) => b.totalAmount - a.totalAmount,
  );
}

console.log(groupByCustomer(orders));
