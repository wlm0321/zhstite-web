
   function checkPersonInfo(response){//判断人员的状态
			  aac001=response.aac001; 
			  aae136=response.aae135;
			  document.all.aac001.value=response.aac001; 
			  document.all.eac001.value=response.eac001;
			  document.all.aac003.value=response.aac003; 
			  document.all.aae135.value=response.aae135;
			checkdy(aac001,checkdySucc,checkdyFail);
			getdy(aac001,getdySucc,getdyFail);
	}
	
	function checkdySucc(){
	return;
	}
	function checkdyFail(){
	return;
	}
	function getdySucc(response){
	if(response.data.aab301!=''&&response.data.aab301!=null){
		odin.setSelectValue('aab301',response.data.aab301);
	}
	if(response.data.eab030!=''&&response.data.eab030!=null){
		odin.setSelectValue('eab030',response.data.eab030);
	}
	if(response.data.eab009!=''&&response.data.eab009!=null){
		odin.setSelectValue('eab009',response.data.eab009);
	}
	if(response.data.enc140!=''&&response.data.enc140!=null){
		odin.setSelectValue('enc140',response.data.enc140);
	}
	if(response.data.eac060!=''&&response.data.eac060!=null){
		document.eac060.all.valus=response.data.eac060;
	}
	if(response.data.eac061!=''&&response.data.eac061!=null){
		document.eac061.all.valus=response.data.eac061;
	}
	if(response.data.aae013!=''&&response.data.aae013!=null){
		document.aae013.all.valus=response.data.aae013;
	}
	
	return;
	}
	function getdyFail(){
	alert("个人信息获取失败");
	return;
	}
	function save(){  //-----------------------保存
	   
 		odin.submit(document.RelativeNursingSuspendForm,doSuccess,null);
	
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
	

