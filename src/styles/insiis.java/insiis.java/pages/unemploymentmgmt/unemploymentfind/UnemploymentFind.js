var aac001=0;

function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,Search_personfail);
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
	aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
	     
	 var aae002 =  document.all.aae002.value.substr(0,4)+document.all.aae002.value.substr(5,2);
	 var eab036 =  document.all.eab036.value;
	 if(document.all.eae007.value!=null && document.all.eae007.value!=''){
	 	 var eae007 =  document.all.eae007.value.substr(0,4)+document.all.eae007.value.substr(5,2);
	 }else{
	 	var eae007=0;
	 }
	 if(document.all.eae008.value!=null && document.all.eae008.value!=''){
	 	 var eae008 =  document.all.eae008.value.substr(0,4)+document.all.eae008.value.substr(5,2);
	 }else{
	 	var eae008=0;
	 }
	Search_person(aae002,eab036,aac001,eae007,eae008,Search_personSucc,Search_personfail);         
      
	                            
}
function query(){
	var aae002 =  document.all.aae002.value.substr(0,4)+document.all.aae002.value.substr(5,2);
	var eab036 =  document.all.eab036.value;
	 if(document.all.eae007.value!=null && document.all.eae007.value!=''){
	 	 var eae007 =  document.all.eae007.value.substr(0,4)+document.all.eae007.value.substr(5,2);
	 }else{
	 	var eae007=0;
	 }
	 if(document.all.eae008.value!=null && document.all.eae008.value!=''){
	 	 var eae008 =  document.all.eae008.value.substr(0,4)+document.all.eae008.value.substr(5,2);
	 }else{
	 	var eae008=0;
	 }
	Search_person(aae002,eab036,aac001,eae007,eae008,Search_personSucc,Search_personfail);
	
}
function count1(){
	var aae002 =  document.all.aae002.value.substr(0,4)+document.all.aae002.value.substr(5,2);
	var eab036 =  document.all.eab036.value;
	 if(document.all.eae007.value!=null && document.all.eae007.value!=''){
	 	 var eae007 =  document.all.eae007.value.substr(0,4)+document.all.eae007.value.substr(5,2);
	 }else{
	 	var eae007=0;
	 }
	 if(document.all.eae008.value!=null && document.all.eae008.value!=''){
	 	 var eae008 =  document.all.eae008.value.substr(0,4)+document.all.eae008.value.substr(5,2);
	 }else{
	 	var eae008=0;
	 }
	CountQuery(aae002,eab036,aac001,eae007,eae008,CountSuccess,Search_personfail);
	
}
function CountSuccess(response){
	document.all.count_1.value=response.data;

}
function doChangeDate(obj){
	var date=obj.value;
	if(date!=null && date!=""){
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);
	}
}
function Search_personfail(response){
		odin.showErrorMessage(response);
		odin.reset();
	
}

function Search_personSucc(response){		
	var payFeeLst=response.data;
	var aa=0;
	   	var addStore = Ext.getCmp('list').store;		
			if (response.data != null && response.data !='') {
			var addData = Array(payFeeLst.length);
			for (var i = 0; i < payFeeLst.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aac003 = payFeeLst[i].aac003;
				addData[i].data.aae135 = payFeeLst[i].aae135;
				addData[i].data.ejc001 =payFeeLst[i].ejc001;
				addData[i].data.aab004 = payFeeLst[i].aab004;
				addData[i].data.aab001 = payFeeLst[i].aab001;
				addData[i].data.aab004_1 = payFeeLst[i].aab004_1;
				addData[i].data.aab001_1 = payFeeLst[i].aab001_1;
				addData[i].data.aae013 = payFeeLst[i].aae013;			
				addData[i].data.eae007 = new String(parseInt(new String(payFeeLst[i].eae007).substr(0,4)))+"-"+(new String(payFeeLst[i].eae007)).substr(4,2);		
				addData[i].data.eae008 = new String(parseInt(new String(payFeeLst[i].eae008).substr(0,4)))+"-"+(new String(payFeeLst[i].eae008)).substr(4,2);
//				if(payFeeLst[i].aab004==payFeeLst[i].aab004_1){
//					addData[i].data.aae013='招工入用';
//				}
				
				
				
				
				
				
				aa=aa+1;				
			}
			document.all.count_1.value=aa;
			addStore.removeAll();
			addStore.add(addData);  
		}else{
			addStore.removeAll();
		}
}
	function expExcelData1(){
		expExcel("list");
	} 	
	  

