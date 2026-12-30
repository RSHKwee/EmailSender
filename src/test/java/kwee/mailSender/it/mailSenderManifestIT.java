package kwee.mailSender.it;

import kwee.testutils.it.AbstractJarManifestIT;

public class mailSenderManifestIT extends AbstractJarManifestIT {
  private String c_MainClass = "kwee.mailSender.main.Main";
  private String c_MainClassPath = "kwee/mailSender/main/Main.class";

  @Override
  protected String mainClassName() {
    return c_MainClass;
  }

  @Override
  protected String mainClassPath() {
    return c_MainClassPath;
  }
}
