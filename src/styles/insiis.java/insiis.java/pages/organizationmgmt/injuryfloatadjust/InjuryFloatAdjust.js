function initPage(){
  var today;
  today=new Date();
  document.all.aae001.value=today.getYear();
}
function clear(){
		odin.reset();
	}
	function save(){
		odin.submit(document.injuryFloatForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	
	function compute(){}
	
	function query(){}

