import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;


@Suite
@SelectClasses({
    Testing.class,DeathTest.class
})

public class TestingSuite {



}
