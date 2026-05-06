
	var canSave = false;
	
	function doSelect(record){
		document.all.aac001.value = record.aac001;
		document.getElementById("aaa").style.display="none";
		canSave = false;
	}
	
	 function doReset(){
    	odin.reset();
    }
	
	function save(){
		
    	if(!canSave){
			odin.alert("请先“查询调整人员”！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("list").store;
    	
		var j=0;
		var total = 0;
		var listData = new Array();
		for(i=0;i<benefitListStore.data.length;i++){  
  			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
  				var aae019 = benefitListStore.data.itemAt(i).get('aae019');
  				if(aae019==null||aae019==""){
  					odin.alert("表格中存在“调整金额”为空或“0”的人员,不能保存！");
  					return;
  				}
  				if(Math.round(parseFloat(aae019)*100)/100 == 0){
  					odin.alert("表格中存在“调整金额”为空或“0”的人员,不能保存！");
  					return;
  				}
  				listData[j]={};
  				listData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
  				listData[j].aaz001=benefitListStore.data.itemAt(i).get('aaz001');
  				listData[j].aaz159=benefitListStore.data.itemAt(i).get('aaz159');
  				listData[j].aae019=benefitListStore.data.itemAt(i).get('aae019');
  				j++;
  			}
  		}  	
  		
  		if(j==0){
  			odin.alert("表格中不存在数据,不能保存！");
  			return;
  		}
		
        var gridJsonStr = Ext.util.JSON.encode(listData);
        document.all.itemsData.value = gridJsonStr;	
    	odin.submit(medicalAdjustForm,doSuccess,null);	
		
    }
    
    function doFilterCheck(record,id){
    	var check = record.get('check');
    	return check;
    }
    
    function doSuccess(response){
  		odin.alert("保存成功");
  		odin.reset();
    }	
    
	function doQuery(){
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == null || aaz001 == ""){
			aaz001="";
		}
		
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
			aac001="";
		}
		
		if(aac001=="" && aaz001==""){
			odin.alert("请先选择“人员”或“单位”！");
			return;
		}
		
		searchPersonInfo(aac001,aaz001,searchPersonInfoSucc,searchPersonInfoFail);
		
	}
	
	function searchPersonInfoSucc(response){
		
		//var aaz001 = document.all.aaz001.value;
		
		var arrayStore=Ext.getCmp("list").store;
    	var listData=new Array();
  		for(i=0;i<response.data.length;i++){
  			listData[i]=new Ext.data.Record({});
  			listData[i].data.check = true;
		  	listData[i].data.eac001=response.data[i].eac001;
		  	listData[i].data.aac003=response.data[i].aac003;
		  	listData[i].data.aac004=response.data[i].aac004;
		  	listData[i].data.aae135=response.data[i].aae135;
		  	listData[i].data.aac007=response.data[i].aac007;
		  	listData[i].data.aac001=response.data[i].aac001;
		  	listData[i].data.aae019=response.data[i].aae019;
		  	listData[i].data.aaz001=response.data[i].aaz001;
		  	listData[i].data.eae007=response.data[i].eae007;
		  	listData[i].data.aaz159=response.data[i].aaz159;
  		}  	
		arrayStore.removeAll();
  		arrayStore.add(listData);	
		
		canSave = true;
	}
	
	function searchPersonInfoFail(response){
		odin.showErrorMessage(response);
	}
	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}
	
    function doFilter(){
  		odin.doFilterGridCueData(Ext.getCmp('list'),doFilterCheck);
    }
    
    function doUnFilter(){
    	 odin.doClearFilter(Ext.getCmp('list'));
    }		
    
    function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;	
    	document.getElementById("aaa").style.display="none";
    	canSave = false;
    }
    
    function  excuteExcel(){
		var gridData=readExcel("3");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
                listData[i-1].aac003=gridData[i][0];//姓名
	  			listData[i-1].aae135=gridData[i][1];//身份证
	  			listData[i-1].aae019=gridData[i][2];//医保基数		
	  		}  			  		
			var queryData = Ext.util.JSON.encode(listData);
			checkAccountInfoIsRight(queryData,checkAccountInfoSucc,checkAccountInfoFail);
        }     
	}
	
	function checkAccountInfoFail(response){
		odin.showErrorMessage(response);
	}
	 
	function checkAccountInfoSucc(response){
	 	
	 	document.getElementById("aaa").style.display="";
	 	
	 	var benefitListStore = Ext.getCmp("list").store;
	 	var benefitListStore1 = Ext.getCmp("list1").store;
	 	
    	var rs = new Array();
    	var rs1 = new Array();
    	
    	var j=0;
    	var k=0;
    	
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
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);	
	 
	 	canSave = true;	
	}
	
	function expExcelData1(){
		expExcel("list1");
	} 
	
	
	


