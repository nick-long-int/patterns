package task2.abstractfactory;

public class Main {
    public static void main(String[] args) {
        CloudFactory factory = switch (
                args.length > 0 ? args[0] : "aws"
                ) {
            case "azure" -> new AzureFactory();
            default -> new AwsFactory();
        };

        DeploymentManager deploymentManager = new DeploymentManager(factory);
    }
}
