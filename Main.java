public class Main {
	public static void main(String[] args) {
		var server = new HTTPServer(8080);
		server.register("GET", "/hello", (request) -> {
			Response response = Response.builder()
				.statusCode(200)
				.reason("SomeReason")
				.body("""
					<html>
						<head>
							<title>Hello</title>
						</head>
						<body>
							<h1>HelloWorld</h1>
						</body>
					</html>""")
				.build();
			return response;
		});
		server.start();
	}
}