          //////////////////校验单位的参保状态////////////////
          var aaz001;
	function checkUnitsInsuresState(response)
	{	
		aaz001=response.data.aaz001;
		             document.all.aab001_.value=response.data.aab001;
                document.all.aab004_.value=response.data.aab004;
		document.all.aaz001_1.value=aaz001;

	}
	
	
	   function query(){}
      function compute(){}
      
	
	    //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
	 
	 
	        	////////////控制日期格式////////////
 function time(){
	document.all.aae035.value=201006;
	document.all.aae036.value=SysParam.opym;
}


 function checkaae035(){
 	var aae035=document.all.aae035.value;
 	if(aae035>201006){
 		alert("单位到账目前只允许到201006之前");
 		document.all.aae035.value=201006;
 		return;
 	}
 }
 
 function checkaae036(){
 	var aae036=document.all.aae036.value;
 	aae036=aae036.replace(/\s|\-/g, "");//去掉所有空格及"-"
 	if(aae036>SysParam.opym){
 		alert("到账日期不能大于业务期");
 		document.all.aae036.value="";
 		return;
 	}
 }
 
 function save(){
 	  odin.submit(document.unitsAccount_wanghForm,saveSuccess,null);
 }
 
 function saveSuccess(response){
 	alert("保存成功");
 	clear();
 }

