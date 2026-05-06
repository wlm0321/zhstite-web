	
	var canSave = false; 
	var succList = new Array(); 
	var erorList = new Array();
	var flag1 = false;
	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		    e.cancel = true;
       	}
	}

	function excuteExcel(){
		
		var gridData=readExcel("6");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={};           	
                listData[i-1].AAC003=gridData[i][0];//姓名
	  			listData[i-1].AAE135=gridData[i][1];//身份证	  			
	  			listData[i-1].AAE135S=gridData[i][2];//低保证号码
	  			listData[i-1].AAE002S=gridData[i][3];//认定年份
	  			listData[i-1].AAB301S=gridData[i][4];//	//认定行政区
	  		}  			  		
			var queryData = Ext.util.JSON.encode(listData);
			checkAccountInfoIsRight(queryData,checkAccountInfoSucc,checkAccountInfoFail);
        		
        }     
	}
	 
	function checkAccountInfoFail(response){
		odin.showErrorMessage(response);
	}
	 
	function checkAccountInfoSucc(response){
	 	
	 	var benefitListStore = Ext.getCmp("list").store;
	 	var benefitListStore1 = Ext.getCmp("list1").store;
	 	
    	var rs = new Array();
    	var rs1 = new Array();
    	
    	var j=0;
    	var k=0;
  		for(i=0;i<response.data.length;i++){
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = true;//选择
  				j++;		
    	}
    	
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		
  		erorList = rs1;
  		flag1 = true;

	// 	odin.alert("导入成功："+j+"条;错误："+k+"条");
		odin.alert("导入成功："+j+"条");
	 	canSave = true;	
	 }
	
	 
	 function save(){
 	
	 	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};
		  		saveData[j].AAC003=benefitListStore.data.itemAt(i).get('AAC003');
		  		saveData[j].AAE135=benefitListStore.data.itemAt(i).get('AAE135');
		  		saveData[j].AAE135S=benefitListStore.data.itemAt(i).get('AAE135S');
		  		saveData[j].AAE002S=benefitListStore.data.itemAt(i).get('AAE002S');
		  		saveData[j].AAB301S=benefitListStore.data.itemAt(i).get('AAB301S');
		  		
		  		
		  		
	  			j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(DbAccountForm,saveSucc,saveFail);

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
        if(newTab.getId()=="tab2"){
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
	

