
   function checkPersonInfo(response){//判断人员的状态
			  aac001=response.aac001; 
			  aae136=response.aae135;
			  document.all.aac001.value=response.aac001; 
			  document.all.eac001.value=response.eac001;
			  document.all.aac003.value=response.aac003; 
			  document.all.aae135.value=response.aae135;
			  getBankAcc(aae136,getBankAccSucc,null);
			checkSame(aac001,checkSameSucc,checkSameFail);
			getPersonById(aac001,getPersonByIdSucc,getPersonByIdFail);
	}
	function getBankAccSucc(response)
	{
		if(response.data.aae008==''||response.data.aae010==null)
		{
			alert("无绑定账号!");
		}
		else
		{
			odin.setSelectValue('aae008',response.data.aae008);
			document.all.aae010.value=response.data.aae010;
			document.all.aae005.value=response.data.aae005;
		}
	}
	function checkSameSucc(){
	return;
	}
	function getPersonByIdSucc(response){
	if(response.data.corps[0].aaz001!=''&&response.data.corps[0].aaz001!=null){
		odin.setSelectValue('aab301',response.data.corps[0].aaz001);
	}
	if(response.data.corps[0].aab004!=''&&response.data.corps[0].aab004!=null){
		odin.setSelectValue('eab030',response.data.corps[0].aab004);
	}
	if(response.data.corps[0].aab001!=''&&response.data.corps[0].aab001!=null){
		odin.setSelectValue('eab009',response.data.corps[0].aab001);
	}
	if(response.data.list[0].aae140='20'){
		odin.setSelectValue('enc140','1');
	}else if(response.data.list[0].aae140='25'){
		odin.setSelectValue('enc140','2');
	}
	
	return;
	}
	function getPersonByIdFail(){
	return;
	}
	function checkSameFail(){
		alert("该人员已做过近亲属支付管理核定");
	}
	
	function save(){  //-----------------------保存
	   
 		odin.submit(document.RelativeNursingForm,doSuccess,null);
	
	}
	function doSuccess(){
		alert("操作完成");
		odin.reset();
	}
	
	function getEab009(){
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

	function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
	}

