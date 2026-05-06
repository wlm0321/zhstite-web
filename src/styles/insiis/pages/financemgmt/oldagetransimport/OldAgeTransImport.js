	
	var canSave = false; 
	var flag1 = false;
	

	function getCommunityBulwarkAccountSuccess(response){
		odin.reSetSelectData('ead014',response.data);
		if(MDParam.param2=='10,11'){
			odin.setSelectValue('ead014',response.data[0].key);
			//alert(response.data[1].key+"response.data[1].key");
		}else{
			odin.setSelectValue('ead014',response.data[0].key);
			//alert(response.data[0].key+"response.data[0].key");
		}
	}
	
	function getDataDictionarySuccess(response){
		odin.reSetSelectData('ead134',response.data);
	
		odin.setSelectValue('ead134',response.data[0].key);
		var ead134 = document.all.ead134.value;
		if(ead134 == 1001 || ead134 == 1002 || ead134 == 1003){
			//企业
			document.all.aaa121.value = 'D10004';
		}
		else if(ead134 == 1101 || ead134 == 1102 || ead134 == 1103){
			//机关
			document.all.aaa121.value = 'D10033';
		}else if(ead134== 1004){
			document.all.aaa121.value = 'D10010';//居保
			}else{
				
			document.all.aaa121.value = MDParam.param1;
		}
	}

	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}

	function changed(){
		var ead134 = document.all.ead134.value;
		if(ead134 == 1001 || ead134 == 1002 || ead134 == 1003){
			document.all.aaa121.value = 'D10004';
		}
		else if(ead134 == 1101 || ead134 == 1102 || ead134 == 1103){
			document.all.aaa121.value = 'D10033';
		}else if(ead134== 1004){
			document.all.aaa121.value = 'D10010';
			}else{
			document.all.aaa121.value = MDParam.param1;
		}
		
	}

	function clear(){
	  odin.reset();
	}
	
	function excuteExcel(){
		
		var gridData=readExcel("4");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
                listData[i-1].ead131=gridData[i][0];//收支日期
	  			listData[i-1].ead138=gridData[i][1];//转出机构
	  			listData[i-1].aae013=gridData[i][2];//摘要	
	  			listData[i-1].ead041=gridData[i][3];//转移基金金额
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
    	
    	//alert(response.data.length);
  		for(i=0;i<response.data.length;i++){
  			if(response.data[i].flag=='1'){
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = true;//选择
  				j++;
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}
    	}
    	//alert(j+":"+k);
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		
  		erorList = rs1;
  		flag1 = true;
  		
  		//benefitListStore1.removeAll();
  		//benefitListStore1.add(rs1);	
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	canSave = true;	
	 }
	 
	 
	  function doSave(){
	 	if(!canSave){
	 		odin.alert("请先导入银行帐号！");
	 		return;
	 	}

	 	var ead014=document.all.ead014.value;
	 	if(document.all.ead014.value == null || document.all.ead014.value == ''){
				odin.alert("请先选择财政专户") 
				canSave= false;
				return;     	  			  	
    	}
	 	
	 	var ead134=document.all.ead134.value;
	 	if(document.all.ead134.value == null || document.all.ead134.value == ''){
    			odin.alert("请先选择转入类型") 
    			canSave= false;
    			return;     	  			  	
    	}
	 	
	 	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};
	  			saveData[j].aaa121=document.all.aaa121.value;
	  			saveData[j].ead134=document.all.ead134.value;
	  			saveData[j].ead014=document.all.ead014.value;
	  			saveData[j].ead131=benefitListStore.data.itemAt(i).get('ead131');
		  		saveData[j].ead138=benefitListStore.data.itemAt(i).get('ead138');
		  		saveData[j].aae013=benefitListStore.data.itemAt(i).get('aae013');
		  		saveData[j].ead041=benefitListStore.data.itemAt(i).get('ead041');
	  			j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(OldAgeTransImportForm,saveSucc,saveFail);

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
	
	
	function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//历史发放明细
        	if(flag1){
        		var benefitListStore1 = Ext.getCmp("list1").store;
	 			benefitListStore1.removeAll();
  				benefitListStore1.add(erorList);	
    		}	
        }
	}   
	
	function otpExcel(){
		downloadURL.location.href="OldAgeTransImport.xls";
	} 
	
	function expExcelData1(){
		expExcel("list1");
	} 
		
	

