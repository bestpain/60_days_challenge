const User = ({ userData }) => {
  return (
    <div className="user">
      <p>{userData.firstName + " " + userData.lastName}</p>
      <p>{userData.email}</p>
    </div>
  );
};

export default User;
