	var succList = new Array(); 
	var erorList = new Array();
	var canSave = false; 
		var flag1 = false;
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}

	function  excuteExcel(){		
		var gridData=readExcel("4");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	           	listData[i-1].eac001=gridData[i][0];//社保编码
                listData[i-1].aac003=gridData[i][1];//姓名
	  			listData[i-1].aae135=gridData[i][2];//身份证
	  		//	listData[i-1].eab009=gridData[i][3];//街道
	  				
	  		}  			  		
			var queryData = Ext.util.JSON.encode(listData);
			checkInfoIsRight(queryData,checkInfoSucc,checkInfoFail);
        		
        } 
	}
	function checkInfoFail(response){
		odin.alert("导入数据失败")
		odin.showErrorMessage(response);
	}
	
	function checkInfoSucc(response){
		var benefitListStore = Ext.getCmp("list").store;
	 	var benefitListStore1 = Ext.getCmp("list1").store;
	 	
    	var rs = new Array();
    	var rs1 = new Array();
    	
    	var j=0;
    	var k=0;
    	
  		for(i=0;i<response.data.length;i++){
  			if(response.data[i].flag=='1'){
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = false;//选择
  				j++;
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}
    	}
    	
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);	
  		erorList = rs1;
  			flag1 = true;
  		
  		
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	canSave = true;	
	}
	
	
	function save(){


		if(!canSave){
	 		odin.alert("请先导入街道人员信息！");
	 		return;
	 	}	
	
	
	
	
	 	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};
	  			saveData[j].eac001=benefitListStore.data.itemAt(i).get('eac001');
		  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
		  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');		  			  				  		
		  		saveData[j].aaz159=benefitListStore.data.itemAt(i).get('aaz159');
		  		saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
		  		saveData[j].aaz001=benefitListStore.data.itemAt(i).get('aaz001');
	  			j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(StreetImportForm,saveSucc,saveFail);
    	 	
	}
	
	
	function saveSucc(response){
		odin.alert('保存成功',Other);
		
	}
	function Other(){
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
	
	
	function otpExcel(){
		downloadURL.location.href="template.xls";
	} 
	  
	

