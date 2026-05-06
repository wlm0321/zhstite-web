
	var canSave = false;
	var succList = new Array(); 
	var erorList = new Array();
	var flag1 = false;
//	
//	function alc027Change(){
//		var alc027 = document.all.alc027.value;
//		if(alc027 == null || alc027 == ""){
//    		odin.alert("必须先选定比对方式！");
//    		return;
//    	}
//    	document.getElementById("aaa").style.display="";
//	}
//	
//	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}
	
	function excuteExcel(){
			var gridData=readExcel("11");
			var listData=new Array();
        	if(gridData!=null){
	  			for(var i=1;i<gridData.length;i++){
	  				listData[i-1]={}; 
                	listData[i-1].aac003=gridData[i][0];//姓名
	  				listData[i-1].aac004=gridData[i][1];//性别
	  				listData[i-1].aic335=gridData[i][2];//死亡日期
	  				listData[i-1].aae135=gridData[i][3];//公民身份证
	  				listData[i-1].aac031=gridData[i][4];//居委会
	  				listData[i-1].eac014=gridData[i][5];//户主姓名
	  				listData[i-1].aac032=gridData[i][6];//街路巷
	  				listData[i-1].aae006=gridData[i][7];//门楼祥址
	  				listData[i-1].aae005=gridData[i][8];//联系电话
	  				listData[i-1].aic340=gridData[i][9];//受理时间
	  				listData[i-1].aac030=gridData[i][10];//死亡年龄
	  				
	  			}  			  		
				var queryData = Ext.util.JSON.encode(listData);
				checkAccountInfoIsRight(queryData,MDParam.param1,checkAccountInfoSucc,checkAccountInfoFail);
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
	
	function doReset(){
    	odin.reset();
    }
	
	function save(){
		
    	if(!canSave){
	 		odin.alert("请先导入死亡人员名单！");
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
	  			saveData[j].eae003=benefitListStore.data.itemAt(i).get('eae003');
	  			saveData[j].eae007=benefitListStore.data.itemAt(i).get('eae007');
	  			saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
	  			saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
	  			saveData[j].eac040=benefitListStore.data.itemAt(i).get('eac040');
	  			saveData[j].aic340= benefitListStore.data.itemAt(i).get('aic340');
	  			saveData[j].eic024= benefitListStore.data.itemAt(i).get('eic024');
	  			saveData[j].aac004=benefitListStore.data.itemAt(i).get('aac004');
	  			saveData[j].aac030=benefitListStore.data.itemAt(i).get('aac030');
	  			saveData[j].aac031=benefitListStore.data.itemAt(i).get('aac031');
	  			saveData[j].aac032=benefitListStore.data.itemAt(i).get('aac032');
	  			saveData[j].aae006=benefitListStore.data.itemAt(i).get('aae006');
	  			saveData[j].eac014=benefitListStore.data.itemAt(i).get('eac014');
	  			saveData[j].aae005=benefitListStore.data.itemAt(i).get('aae005');
	  			saveData[j].aic336= benefitListStore.data.itemAt(i).get('aic336');
	  			saveData[j].aic335= benefitListStore.data.itemAt(i).get('aic335');
	  			saveData[j].aab004=benefitListStore.data.itemAt(i).get('aab004');
	  			j++;	
	  		}
 		}	
  		
        var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(deadBenefitBatchPauseForm,saveSucc,saveFail);
    }
      
    function saveSucc(response){
  		odin.alert("保存成功",dother);
  	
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
	
	function expExcelData2(){
		expExcel("list");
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
	


