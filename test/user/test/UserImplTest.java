package user.test;

import org.junit.Assert;
import org.junit.Test;
import user.UserImpl;

public class UserImplTest {
    @Test
    public void testIsValidUsernameNormal(){
        Assert.assertTrue(UserImpl.isValidUsername("ValidUser123"));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidUsernameTooShort(){
        UserImpl.isValidUsername("Abc3");
    }
    @Test(expected = IllegalAccessError.class)
    public void testIsValidUsernameTooLong(){
        UserImpl.isValidUsername("IAmTooLong577777");
    }
    @Test(expected = IllegalAccessError.class)
    public void testIsValidUsernameNoUpperCase(){
        UserImpl.isValidUsername("iaminvalid3");
    }
    @Test(expected = IllegalAccessError.class)
    public void testIsValidUsernameNoLowerCase(){
        UserImpl.isValidUsername("IAMINVALID4");
    }
    @Test(expected = IllegalAccessError.class)
    public void testIsValidUsernameNoNum(){
        UserImpl.isValidUsername("IAmInvalid");
    }
}
