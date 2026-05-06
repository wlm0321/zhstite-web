	var succList = new Array(); 
	var erorList = new Array();
	var canSave = false; 
	var flag1 = false;
	var aaz001;
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}
	function doSelect(response){ 
		aaz001= response.data.aaz001;
		findperson(aaz001,findSuccess,saveFail);
	
		
	}
	function findSuccess(response){
		
		
		var Store = Ext.getCmp('list2').store;	
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aac001 = response.data[i].aac001;
				addData[i].data.eac001 = response.data[i].eac001;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aae135 = response.data[i].aae135;
				addData[i].data.aae008 = response.data[i].aae008;
				addData[i].data.aae010 = response.data[i].aae010;
				addData[i].data.aae006 = response.data[i].aae006;
				addData[i].data.aae007 = response.data[i].aae007;
				addData[i].data.aae005 = response.data[i].aae005;
				addData[i].data.eab009 = response.data[i].eab009;
			}
			Store.removeAll();
			Store.add(addData);
		}else{
			Store.removeAll();
				}		
		 document.getElementById("aaaaa").style.display="";		
						
	} 
	


	function  excuteExcel(){	
		
		var gridData=readExcel("9");		
  		var listData=new Array();	
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	          // 	listData[i-1].eac001=gridData[i][0];//社保编码
                listData[i-1].aac003=gridData[i][0];//姓名
	  			listData[i-1].aae135=gridData[i][1];//身份证
	  			listData[i-1].aae008=gridData[i][2];//银行行号
	  			listData[i-1].aae010=gridData[i][3];//银行账号
	  			listData[i-1].aae006=gridData[i][4];//家庭地址
	  			listData[i-1].aae007=gridData[i][5];//邮编
	  			listData[i-1].aae005=gridData[i][6];//电话号码 
	  			listData[i-1].eab009=gridData[i][7];//电话号码  				
	  		}  		  		  		
			var queryData = Ext.util.JSON.encode(listData);
			checkInfoIsRight(queryData,aaz001,checkInfoSucc,checkInfoFail);
        		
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
	  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
	  			saveData[j].eac001=benefitListStore.data.itemAt(i).get('eac001');;
		  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
		  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');		  			  				  		
		  		saveData[j].aaz159=benefitListStore.data.itemAt(i).get('aaz159');
		  		saveData[j].aae008=benefitListStore.data.itemAt(i).get('aae008');
		  		saveData[j].aae010=benefitListStore.data.itemAt(i).get('aae010');
		  		saveData[j].aae006=benefitListStore.data.itemAt(i).get('aae006');
		  		saveData[j].aae007=benefitListStore.data.itemAt(i).get('aae007');
		  		saveData[j].aae005=benefitListStore.data.itemAt(i).get('aae005');
		  		saveData[j].eab009=benefitListStore.data.itemAt(i).get('eab009');		  		
	  			j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(EnterpriseImport,saveSucc,saveFail);
	
	}
		
	function saveSucc(response){
		odin.alert('保存成功',Other);
		
	}
	function Other(){
		odin.reset();
	}
	
	
	function saveFail(response){
		odin.showErrorMessage(response);
			odin.reset();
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
	  
	

