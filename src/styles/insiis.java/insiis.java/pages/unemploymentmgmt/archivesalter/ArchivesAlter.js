
function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}
function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/ 
	
	var aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
}
function retrieveArchiveInfo(response){
	var aac001=response.aac001;	   
	odin.formClear(document.ArchivesAlterForm);
	document.all.aac001.value=aac001;
	if(aac001!=""){ 
		retrieveArchive(aac001,retrieveArchiveSuccess,doFail);
	}
} 	


function retrieveArchiveSuccess(response){
	
	
	document.all.eae008t.value=response.data.eae008;
	
	
	
	document.all.aae010.value=response.data.aae010;	
	//document.all.eac014.value=response.data.eac014;	
	//document.all.eac015.value=response.data.eac015;  
	//document.all.eac016.value=response.data.eac016;
	document.all.aae013.value=response.data.aae013;
	document.all.aaz001.value=response.data.aaz001;
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	document.all.aae005.value=response.data.aae005; 	
	//document.all.eac101.value=response.data.eac101;
	document.all.aae007.value=response.data.aae007;
	document.all.aae006.value=response.data.aae006;
	odin.setSelectValue("aae008",response.data.aae008); 
	odin.setSelectValue("aae145",response.data.aae145); 
	odin.setSelectValue("eab036",response.data.eab036); 
	odin.setSelectValue("eab037",response.data.eab037); 
	
}
    
   

function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function eae008Change(){
	var aac001=document.all.aac001.value;
	var eae008=document.all.eae008.value;
	if(eae008){
		checkTermTime(aac001,eae008,checkTermTimeSuccess,doFail);
	}
}

function checkTermTimeSuccess(response){
	if(!response.data){
		alert("领取终止年月超出可领取范围！");
		document.all.eae008.value="";
		document.all.eae008.focus();
		//document.all.eae008.select();
	}
}

function save(){
 	odin.submit(document.ArchivesAlterForm,doSuccess,null);
}

function doSuccess(){
	alert("修改成功");
	odin.reset();
}
function eab036Change(){
		var eab036 = document.all.eab036.value;
		if(eab036 == null || eab036 == ""){
    		return; 
    	}
		filter="aaa105='"+eab036+"'";
		odin.loadDataForSelectStore('eab037','EAB037',null,filter);
		odin.setSelectValue("eab037","");
	}

function refresh(){
	odin.reset();
}
function query(){}
function clear(){}
function compute(){}

