	
var aac001;
var aac003;
var aac004;
var ejc001;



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
	document.all.aac001_1.value=aac001;
	findaac003Succ(aac001,findAac003,doFail);
	
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);  
                          
	 findperson(aac001,findpersonSuccess,doFail);
	
}

function findAac003(response){
		aac003=	response.data.aac003;
		aac004=	response.data.aac004;		
	} 

	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	} 
	
	function retrieveArchiveInfo(response){
	    aac001=response.aac001;
	    aac003=response.aac003;
	    aac004=response.aac004;	
	    document.all.aac001_1.value=aac001;
	
		if(aac001!=""){ 
		findperson(aac001,findpersonSuccess,doFail);
		}
	} 
	
	function findpersonSuccess(response){

		document.all.eae007.value =  new String(parseInt(new String(response.data.eae007).substr(0,4)))+"-"+(new String(response.data.eae007)).substr(4,2);	
		document.all.eae008.value =  new String(parseInt(new String(response.data.eae008).substr(0,4)))+"-"+(new String(response.data.eae008)).substr(4,2);
		document.all.aaa222.value = response.data.aaa222;
		document.all.ajc059.value = response.data.ajc059;
		document.all.ajc097.value = response.data.ajc097;
		document.all.aab004.value = response.data.aab004;
		odin.setSelectValue("eab036",response.data.eab036);
		document.all.ejc001.value=response.data.ejc001;
	
		
	}
	
	function println(){
		
	  if(aac001==null || aac001==''){
      	 alert("请选择失业人员信息");
       return false;
      } 
	
		document.all.eae007.value=new String(parseInt(new String(document.all.eae007.value).substr(0,4)))+(new String(document.all.eae007.value)).substr(5,2);
		document.all.eae008.value=new String(parseInt(new String(document.all.eae008.value).substr(0,4)))+(new String(document.all.eae008.value)).substr(5,2);
		odin.submit(document.PrintCertificateForm,doSuccess,doFail);
	
	
	}
	
	function doSuccess(response){
		var aaz002 = response.data;
		alert("保存成功");	
		if(confirm("是否打印“失业保险金中断证明书”")){
			odin.billPrint("JX02010060",""," YWRZID "+aaz002,true);
		}
		odin.reset();
	}
	
	
	function doChangeDate(obj){
	var date=obj.value;
	if(date!=null && date!=""){
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);
	}
}
	

