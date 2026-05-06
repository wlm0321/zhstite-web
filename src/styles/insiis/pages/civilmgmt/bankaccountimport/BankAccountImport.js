	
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
		
		var gridData=readExcel("3");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
                listData[i-1].aac003=gridData[i][0];//姓名
	  			listData[i-1].aae135=gridData[i][1];//身份证
	  			listData[i-1].aae010=gridData[i][2];//银行帐号		
	  		}  			  		
			var queryData = Ext.util.JSON.encode(listData);
			var eac158=document.all.eac158.value;
			var aae008=document.all.aae008.value;
			checkAccountInfoIsRight(queryData,MDParam.param1,eac158,aae008,checkAccountInfoSucc,checkAccountInfoFail);
        		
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
	
	 
	 function save(){
	 	if(!canSave){
	 		odin.alert("请先导入银行帐号！");
	 		return;
	 	}

	 	var aae008=document.all.aae008.value;
	 	if(document.all.aae008.value == null || document.all.aae008.value == ''){
    			odin.alert("请先选择银行") 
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
	  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
		  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
		  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
		  		saveData[j].aae010=benefitListStore.data.itemAt(i).get('aae010');
	  			j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(CivilBankAccountImportForm,saveSucc,saveFail);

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
	

