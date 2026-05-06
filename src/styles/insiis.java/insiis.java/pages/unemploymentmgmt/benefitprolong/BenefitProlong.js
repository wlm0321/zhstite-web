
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
	function doSelect(record){

		document.all.aac001.value = record.aac001;
		var aac001 = record.aac001;
		canChange(aac001,canChangeSuccess,doFail);
			     
    }
	
	function canChangeSuccess(response){

     
		 document.all.ajc151.value= response.data.ajc151;//本次核定失业金
		 document.all.ajc076.value= response.data.ajc076;//本次核定医疗补助金
		 document.all.ajc097.value= response.data.ajc097;//本次核定享受月数
		 document.all.eae007.value=response.data.eae007;
		 document.all.eae007t.value=new String(parseInt(new String(response.data.eae007).substr(0,4)))+"-"+(new String(response.data.eae007)).substr(4,2);
		 
	     document.all.eae008.value=response.data.eae008;
	     document.all.eae008t.value=new String(parseInt(new String(response.data.eae008).substr(0,4)))+"-"+(new String(response.data.eae008)).substr(4,2);
	     
	     document.all.eae009.value=0;
	     document.all.aac001.value=response.data.aac001;
	     document.all.aaz001.value=response.data.aaz001;
	     document.all.aaz159.value=response.data.aaz159;
	     
	     
	     
	     	var addStore = Ext.getCmp('list').store;		
			if (response.data != null && response.data !='') {
			var addData = Array(response.data.oldLst.length);
			for (var i = 0; i < response.data.oldLst.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aac003 = response.data.oldLst[i].aac003;
				addData[i].data.ejc001 =  response.data.oldLst[i].ejc001;
				addData[i].data.aae135 = response.data.oldLst[i].aae135;
				addData[i].data.eae007 =  new String(parseInt(new String(	response.data.oldLst[i].eae007	).substr(0,4)))+"-"+(new String(	response.data.oldLst[i].eae007	)).substr(4,2);
				
				
				addData[i].data.eae008 = new String(parseInt(new String(	response.data.oldLst[i].eae008).substr(0,4)))+"-"+(new String(	response.data.oldLst[i].eae008)).substr(4,2);
				addData[i].data.month =	 new String(parseInt(new String(	response.data.oldLst[i].aae002	).substr(0,4)))+"-"+(new String(	response.data.oldLst[i].aae002	)).substr(4,2);
				
				
				addData[i].data.flag =	 response.data.oldLst[i].flag;				
			}
				addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
		}	     
	}
	
	
	function save(){
		
		if(document.all.eae009.value=='0'){
			odin.alert("失业顺延月数不能为0");
			return;
		}
		var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 		
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};
	  			saveData[j].month=parseInt(new String(benefitListStore.data.itemAt(i).get('month')).substr(0,4)+new String(benefitListStore.data.itemAt(i).get('month')).substr(5,2));
  				j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;	
	 	odin.submit(document.BenefitProlongForm,doSuccess,doFail);
	}
	
	
	function doSuccess(){
		odin.alert("失业顺延成功",refresh);
	
	}
	/*
	刷新
	*/
	function refresh()
	{
		odin.reset();
	}
    function doReset(){
    	odin.reset();
    }	
	
	
	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}  
	
	 	
  function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
 	var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
	
 	if(Ext.getCmp(grid).store.data.itemAt(rowIndex).get("flag")=="已顺延" || Ext.getCmp(grid).store.data.itemAt(rowIndex).get("flag")=="已领取") {		
 		Ext.getCmp(grid).store.data.itemAt(rowIndex).set("check",false);
 	}else{
 	 	if(check){  	
			 document.all.eae009.value= parseFloat(document.all.eae009.value)+1;	    
 	 	 }	else{
  			 document.all.eae009.value= parseFloat(document.all.eae009.value)-1; 	  	
 	  }
 	}
 }

 
 function query(){}
function clear(){}
function compute(){}


