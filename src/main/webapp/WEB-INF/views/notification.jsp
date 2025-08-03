<html>
	<head>
		<title>Push Notification App</title>
		
		<script src="${pageContext.request.contextPath}/scripts/sockjs.min.js"></script>
		<script src="${pageContext.request.contextPath}/scripts/stomp.min.js"></script>
	
		<script>
			let search = window.location.search;
			let username = search.replaceAll("?username=", "");
			
			const sockJS = new SockJS("${pageContext.request.contextPath}/ws");
			const stomp = Stomp.over(sockJS);
			stomp.debug = null;
		
			stomp.connect({}, (frame)=>{
				stomp.subscribe("/topic/specificUser/"+username, (notification)=>{
					console.log("notification", notification.body);
				
					const body = notification.body;
					const bodyJSON = JSON.parse(body);
				
					document.getElementById("from").innerHTML = bodyJSON.from!==undefined?bodyJSON.from:"";
					document.getElementById("to").innerHTML = bodyJSON.to!==undefined?bodyJSON.to:"";
					document.getElementById("timeStamp").innerHTML = bodyJSON.timeStamp!==undefined?bodyJSON.timeStamp:"";
					document.getElementById("title").innerHTML = bodyJSON.title!==undefined?bodyJSON.title:"";
					document.getElementById("content").innerHTML = bodyJSON.content!==undefined?bodyJSON.content:"";
				});
			});
		</script>
		
		<style>
			.heading{
				color: #673AB7;
			}
			
			label {
				color: #153d46;
			}
			
			span {
				color: #8f5fa7;
			}
		</style>
	</head>
	<body>
		<h2 class="heading">Notification</h2>
		<label>From</label>:&nbsp;<span id="from"></span></br>
		<label>To</label>:&nbsp;<span id="to"></span></br>
		<label>Time</label>:&nbsp;<span id="timeStamp"></span></br>
		<label>Title</label>:&nbsp;<span id="title"></span></br>
		<label>Notification Message</label>:&nbsp;<span id="content"><span></br>
	</body>
</html>