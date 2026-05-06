function clear(){
	odin.reset()
}

function query(){}

function compute(){}

function save(){
	odin.submit(document.ruralmedaccountform, saveSucc, null);
}

function saveSucc(){
	alert("划账成功!");
	odin.reset();
}


