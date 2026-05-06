function getMedInfo(){
		var eac001=document.all.eac001.value;
  		var aa={};
  		aa=eac001;
  		if(eac001!=""){
			getBasicInfo(aa,getMedInfoSuccess,null);
			//odin.Ajax.request(contextPath+"/pages/medicalmgmt/medinfoquery/MedInfoAction.do?method=getMedInfo",{eac001:eac001},getMedInfoSuccess,null);
  		}	
  	}
  	function getMedInfoSuccess(response){
  		document.all.aac002.value=response.data.aae135;
  		document.all.aac003.value=response.data.aac003;
  		document.all.aac004.value=response.data.aac004;
  		document.all.aab004.value=response.data.aab004;
  		document.all.aac006.value=response.data.aac006;
  		document.all.aab050.value=response.data.aab050;
  		document.all.aaa154.value=response.data.aaa154;
  		document.all.akc087.value=response.data.akc087;
  		document.all.ekc001.value=response.data.ekc001;
  		document.all.akc021.value=response.data.akc021;
  		document.all.ekc006.value=response.data.aaz216;
  		document.all.ekc012.value=response.data.aaz217;
  		document.all.ekc013.value=response.data.aaa027;
  		document.all.ekc143.value=response.data.aaz308;
  		document.all.eke012.value=response.data.eke012;
  		document.all.akc291.value=response.data.akc291;
  		document.all.akc228.value=response.data.akc228;
  		odin.setSelectValue("aac004",response.data.aac004);
  		document.all.aac006.value=odin.Ajax.formatDate(response.data.aac006);
  
  	}
	function doSave(){
		if(document.medInfoForm.eac001.value=="") 
			return;
		odin.getGridJsonData("list001");
		odin.submit(document.medInfoForm,doSuccess,null);     
	}


