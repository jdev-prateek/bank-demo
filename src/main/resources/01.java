package practice;

abstract class Handler {
	Handler nextHandler;

	public abstract void doProcess();

	Handler setNextHandler(Handler nextHandler) {
		this.nextHandler = nextHandler;
		return this;
	}

	public void next() {
		if (nextHandler == null) {
			return;
		}
		nextHandler.doProcess();
	}


}

class UserDto {
	String name;
	String password;
	String Email;

	public UserDto(String name, String password, String email) {
		this.name = name;
		this.password = password;
		Email = email;
	}

	public String getName() {
		return name;
	}

	public String getPassword() {
		return password;
	}

	public String getEmail() {
		return Email;
	}
}

class UserNameHandler extends Handler {
	UserDto userDto;

	public UserNameHandler(UserDto userDto) {
		this.userDto = userDto;
	}

	public void doProcess() {
		if (userDto.getName().isEmpty()) {
			throw new IllegalArgumentException("username can't be empty");
		}

		next();
	}
}

class PassHandler extends Handler {
	UserDto userDto;

	public PassHandler(UserDto userDto) {
		this.userDto = userDto;
	}

	public void doProcess() {
		if (userDto.getPassword().isEmpty()) {
			throw new IllegalArgumentException("password can't be empty");
		}

		next();
	}
}

public class Pattern {


	public static void main(String[] args) {
		/**
		 * handler = new UserNameHandler(data)
		 * handler.setNextHandler(new PasswordHandler(data))
		 * handler.setNextHandler(new EmailHandler(data))
		 */

		UserDto userDto = new UserDto("aa", "pass", "aa@mail.com");
		UserNameHandler userNameHandler = new UserNameHandler(userDto);
		userNameHandler.setNextHandler(new PassHandler(userDto));
		userNameHandler.doProcess();
	}
}


is this correct now?
