import User from "./User";

const UserList = ({ users, status }) => {
  const renderUsers = (usersList) => {
    return usersList.map((user) => <User userData={user} key={user.id} />);
  };
  return (
    <div className="users-list">
      <div>
        {status === "No users found" ? (
          <p>No users found.</p>
        ) : (
          renderUsers(users)
        )}
      </div>
    </div>
  );
};

export default UserList;
