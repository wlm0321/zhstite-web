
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
		document.all.eac060.value=response.data.eac060;
	}
	if(response.data.eac061!=''&&response.data.eac061!=null){
		document.all.eac061.value=response.data.eac061;
	}
	if(response.data.aae013!=''&&response.data.aae013!=null){
		document.all.aae013.value=response.data.aae013;
	}
	
	return;
	}
	function getdyFail(){
	alert("个人信息获取失败");
	return;
	}
	
	function checkdySucc(){
	return;
	}
	function checkdyFail(){
	alert("该人员近亲属护理待遇不正常");
	return;
	}
	function save(){  //-----------------------保存
	   
 		odin.submit(document.RelativeNursingStopForm,doSuccess,null);
	
	}
	function doSuccess(response){
		var aaz002 = response.data;
		alert("操作完成");
		odin.billPrint("JX03020203",''," aaz002 " + aaz002,true);
		odin.reset();
		
	}
	function getJcxx(){
		var aaf135=document.getElementById("aaf135").value;
		getXx(aaf135,getXxSucc,getXxFail);
	}
	function getXxSucc(response){
	if(response.data[0].aac003!=''&&response.data[0].aac003!=null){
		document.all.aaf003.value=response.data[0].aac003;
	}
	if(response.data[0].aae135!=''&&response.data[0].aae135!=null){
		document.all.aaf135.value=response.data[0].aae135;
	}
	if(response.data[0].aae008!=''&&response.data[0].aae008!=null){
		odin.setSelectValue('aaf008',response.data[0].aae008);
	}
	if(response.data[0].aae010!=''&&response.data[0].aae010!=null){
		document.all.aaf010.value=response.data[0].aae010;
	}
	return;
	}
	function getXxFail(){
	alert("个人信息获取失败");
	return;
	}
	

