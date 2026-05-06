function initPage(){
  getAae002Info(getAae002InfoSuccess,null);
}
function getAae002InfoSuccess(response){
     document.all.aae002.value = response.data;
}
function clear(){
		odin.reset();
	}
	function save(){
		odin.submit(document.blacklistProduceForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	
	function compute(){}
	
	function query(){}

