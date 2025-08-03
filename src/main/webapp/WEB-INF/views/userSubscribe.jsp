<html>
	<head>
		<title>Push Notification App</title>
		
		<script src="${pageContext.request.contextPath}/scripts/sockjs.min.js"></script>
		<script src="${pageContext.request.contextPath}/scripts/stomp.min.js"></script>
	
		<script>
			function toSubscribe(event){
				event.preventDefault();
				let username = document.forms[0].username!==undefined?document.forms[0].username.value.trim():"";
				
				if(username !== ""){
					document.forms[0].action="${pageContext.request.contextPath}/pushNotificationApp/userToSubscribe";
					document.forms[0].submit();
				}else{
					document.getElementById("errorusername").innerHTML = "User Name is required."
					return false;
				}
			}
		</script>
		
		<style>
			.heading{
				color: #673AB7;
			}
			
			.errormsg{
				color: #ff0101;
			}
			
			label {
				color: #153d46;
			}
		</style>
	</head>
	<body>
		<h2 class="heading">User Subscribe</h2>
		<form enctype="application/x-www-form-urlencoded" method="POST">
			<label>User Name</label>:&nbsp;<input type="input" id="username" 
			name="username"/></br>
			<span id="errorusername" class="errormsg"></span>
			
			<button onClick="toSubscribe(event);">Subscribe</button>
		</form>
	</body>
</html>