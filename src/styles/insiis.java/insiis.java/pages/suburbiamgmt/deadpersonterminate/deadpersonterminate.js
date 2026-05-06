	
	var canSave = false; 
	var succList = new Array(); 
	var erorList = new Array();
	var flag1 = false;
	var eaz998 = null;
 
	function doCount(){
		eaz998 = document.all.eaz998.value;		
		if(eaz998 == null || eaz998 == ""){
    		alert("必须先选定人员类型！");
    		return;
    	}


	 var querySQL="select  a.eac001,a.aac003,a.aae135,t.eaz998,b.aaz001,t.aac001,b.aac013,b.aaz159,t.szf   from ACDB t ,ac01 a,ac20 b,ac60 c where a.aac001=t.aac001 and  a.aac001=c.aac001 and c.eae003='12' and c.aae116='0'  and  a.aac001=b.aac001 and  b.aae140='12' and t.eaz998="+eaz998;							
	 var params = {};
     params.querySQL = querySQL;
     params.sqlType = "SQL";
     odin.loadPageGridWithQueryParams('list', params);



	}
	 

	 function save(){
	 
	 	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};
	  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');	
	  			saveData[j].eaz998=benefitListStore.data.itemAt(i).get('eaz998');
	  			saveData[j].aaz001=benefitListStore.data.itemAt(i).get('aaz001');
	  			saveData[j].aac013=benefitListStore.data.itemAt(i).get('aac013');	
	  			saveData[j].aaz159=benefitListStore.data.itemAt(i).get('aaz159'); 
	  			saveData[j].szf=benefitListStore.data.itemAt(i).get('szf');  	
	  			j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(DeadpersonTerminateForm,saveSucc,saveFail);

	 } 
	 
	function saveSucc(response){
		odin.alert('保存成功',dother);

	}
	function dother(){
		odin.reset();
	}
	
	function saveFail(response){
		odin.showErrorMessage(response);
	}
	
	function expExcelData1(){
		expExcel("list1");
	} 
	
	function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//历史发放明细
        	if(flag1){
        		var benefitListStore1 = Ext.getCmp("list1").store;
	 			benefitListStore1.removeAll();
  				benefitListStore1.add(erorList);	
    		}	
        }
	}   
	
	function checkperson(){
		  document.getElementById("aaaaa").style.display="";
	}
	
	function otpExcel(){
		downloadURL.location.href="template.xls";
	} 
	function expExcelData2(){
		expExcel("list");
	}
	

