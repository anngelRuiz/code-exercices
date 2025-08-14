package javaVersions.java15;

public class TextBlocks {

    public static void main(String[] args) {


        basicFeatures();
        usingForJson();
        usingForHtmlTemplates();
        usingForSQLQuery();

    }

    private static void basicFeatures() {
        String name = "Angel";

        String textBlock = """
                Hello, my name is %s,
                this is a textblock ,
                feautres:
                Identation
                Use variables
                Use espcape sequences
                        ----> identation
                        \t\t using\\t          
                """.formatted(name);

        System.out.println(textBlock);
    }

    public static void usingForJson() {
        String json = """
            {
                "name": "Alice",
                "age": 30,
                "city": "New York"
            }
        """;
        System.out.println(json);
    }

    private static void usingForHtmlTemplates(){
        String html = """
            <html>
                <head>
                    <title>Sample Page</title>
                </head>
                <body>
                    <h1>Welcome to My Page</h1>
                    <p>This is a sample HTML page using text blocks.</p>
                </body>
            </html>
        """;
        System.out.println(html);
    }

    private static void usingForSQLQuery(){
        String sqlQuery = """
            SELECT name, age FROM users
            WHERE age > 18
            ORDER BY age DESC;
        """;
        System.out.println(sqlQuery);
    }

    private static void testing(){
        String html = """
                {
                    "name":"angel,
                }
                """;
    }
}
