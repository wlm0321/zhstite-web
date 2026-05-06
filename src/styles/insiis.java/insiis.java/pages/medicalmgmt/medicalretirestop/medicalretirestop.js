function canBenefitPause(response){
	
		var aac001=response.aac001;	  
	
		//  alert( document.all.aac003.value); 
		odin.formClear(document.MedicalRetireStopForm);
			  document.all.aac003.value=response.aac003;	
			    document.all.eac001.value=response.eac001;	
		 document.all.aac001.value=aac001;
	 
		if(aac001!=""){
			var dto={};
		//	alert(aac001);
			dto.aac001=aac001;
			canChange(dto,canChangeSuccess,doFail);
		}
} 	
function canChangeSuccess(response){
	 
	//document.all.aac001.value=response.aac001;
}
function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function save(){
		odin.submit(document.MedicalRetireStopForm,doSuccess,null);
	
}
function doSuccess(response)
{
sele(response.data,seleSucc,null);
	 alert("操作成功" );
	odin.reset();
}
function seleSucc(response){
	if(response.data!=null&&response.data!='')
		var tip=new Array();
		var msg=response.data
		tip=msg.split(",");
		for(i=0;i<tip.length;i++){
			if(tip[i]!='交易成功'&&!tip[i].match('全民参保【交易成功】持卡库*')&&tip[i]!=''&&tip!='此字段变更不发起交易')
			alert(tip[i]);
	}}

