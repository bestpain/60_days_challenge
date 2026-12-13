const relations = [
  { id: "1", name: "one", parentId: null },

  { id: "2", name: "two", parentId: 1 },

  { id: "3", name: "three", parentId: 2 },

  { id: "4", name: "four", parentId: 3 },

  { id: "5", name: "five", parentId: 1 },
];

const output = {
  id: 1,
  name: "one",
  children: [
    {
      id: "2",
      name: "two",
      children: [{ id: "3", name: "three", parentId: 2 }],
    },
  ],
};

// 1 -> [{"2" -> [ {"3" -> [{4}]}]}, {5}

function findParent(node, parentId) {
  if (node.id === parentId) {
    return node;
  }

  for (const child of node.children) {
    const result = findParent(child, parentId);

    if (result) {
      return result;
    }
  }

  return null;
}

function groupBy(array) {
  let output = [];

  array.forEach((element) => {
    if (element.parentId === null) {
      output.push({ ...element, children: [] });
    } else {
      let parentId = element.parentId.toString();
      let parent = findParent(output[0], parentId);
      parent.children.push({
        ...element,
        children: [],
      });
    }
  });

  return output;
}

console.log(groupBy(relations));

const _relations = [
  { id: "1", name: "one", parentId: null },
  { id: "2", name: "two", parentId: "1" },
  { id: "3", name: "three", parentId: "2" },
  { id: "4", name: "four", parentId: "3" },
  { id: "5", name: "five", parentId: "1" },
];

function _groupBy(array) {
  const map = new Map();
  const output = [];

  // 1. Create every node first
  array.forEach((element) => {
    map.set(element.id, {
      ...element,
      children: [],
    });
  });

  // 2. Connect children to parents
  array.forEach((element) => {
    const currentNode = map.get(element.id);

    if (element.parentId === null) {
      output.push(currentNode);
    } else {
      const parent = map.get(element.parentId);

      if (parent) {
        parent.children.push(currentNode);
      }
    }
  });

  return output;
}

// console.log(JSON.stringify(groupBy(relations), null, 2));
