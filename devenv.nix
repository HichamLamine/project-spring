{ pkgs, ... }:

let
  lombokJar = "${pkgs.lombok}/share/java/lombok.jar";
in
{
  languages.java = {
    enable = true;
    jdk.package = pkgs.jdk25;
    maven.enable = true;
  };

  packages = [ pkgs.mariadb ];

  services.mysql = {
    enable = true;
    package = pkgs.mariadb;
    settings.mysqld = {
      port = 3307;
      bind-address = "127.0.0.1";
    };
    initialDatabases = [ { name = "agile"; } ];
    ensureUsers = [
      {
        name = "agile";
        password = "agile";
        ensurePermissions = { "agile.*" = "ALL PRIVILEGES"; };
      }
    ];
  };

  env = {
    JDTLS_JVM_ARGS = "-javaagent:${lombokJar}";
    SPRING_OUTPUT_ANSI_ENABLED = "ALWAYS";
  };

  scripts = {
    run.exec = ''
      cd "$DEVENV_ROOT" && mvn spring-boot:run "$@"
    '';

    build.exec = ''
      cd "$DEVENV_ROOT" && mvn -q clean package -DskipTests "$@"
    '';

    tests.exec = ''
      cd "$DEVENV_ROOT" && mvn test "$@"
    '';

    deps.exec = ''
      cd "$DEVENV_ROOT" && mvn dependency:tree "$@"
    '';

    db.exec = ''
      mysql -h 127.0.0.1 -P 3307 -u agile -pagile agile "$@"
    '';
  };

  enterShell = ''
    echo "java:  $(java -version 2>&1 | head -1)"
    echo "maven: $(mvn -v | head -1)"
    echo "scripts: run | build | tests | deps | db"
  '';
}
