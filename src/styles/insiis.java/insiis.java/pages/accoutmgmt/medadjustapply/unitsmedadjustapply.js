    function query(){}
	function compute(){}
	function clear(){
		odin.reset();
	}
	

	
	 	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 	//	odin.reset();
	 }
	 
	
	
	       //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("5");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	  			ac01Data[i].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i].data.aae135=gridData[i][2];//身份证
	  			ac01Data[i].data.ezd001=gridData[i][3];//特殊标志
	  			ac01Data[i].data.aae023=gridData[i][4];//调整个人账户金额
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        checkPersonBatchInsure(ac01Json,checkPersonBatchInsureSuccess,checkfail);  
	 }
	 
	 function checkfail(response){
	 	odin.showErrorMessage(response);
		odin.reset();
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=Ext.getCmp("ac01").store.data.itemAt(i).get('num');//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
     		ac01Data[i].data.eac001=response.data[i].eac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.ezd001=response.data[i].ezd001;//特殊标志
	  		ac01Data[i].data.aae023=response.data[i].aae023;//调整个人账户金额
	  		ac01Data[i].data.text=response.data[i].text;//备注
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 
	 	function save(){
	 		 var list1Store=Ext.getCmp("ac01").store;
	  		if(list1Store.data.length==0){
	  			alert("没有人员，请先选择再点击保存");
	  			return false;
	  		}
	  		
	  		var cc=false;
			for(i=0;i<list1Store.data.length; i++){
				if(list1Store.data.itemAt(i).get("check")!=null && list1Store.data.itemAt(i).get("check")!=false && list1Store.data.itemAt(i).get("check")!="0"){
						cc=true;
						break;
					}
			}
			if(cc==false){
				alert("人员没有勾选，请不要点击保存");
	  			return false;
			}
			odin.ext.getCmp('ac01').stopEditing(); 
     	 	odin.getGridJsonData("ac01"); 
     	 	odin.submit(document.unitsMedadjustApply_wanghForm,saveSuccess,failfun);
	 	}
	 	
	 	
	 	     ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		var addStore = Ext.getCmp('ac01').store;	
		var listData = new Array();  
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == false){
				listData[j]={};		
				listData[j].num=addStore.data.itemAt(i).get('num');	
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].ezd001=addStore.data.itemAt(i).get('ezd001');
				listData[j].aae023=addStore.data.itemAt(i).get('aae023');
				listData[j].error=addStore.data.itemAt(i).get('error');
				
				j++;
			   }	
		}
     	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}	
    	addStore.removeAll();
  		addStore.add(addData);
  		
  		var ac01Store = Ext.getCmp('ac01').store;	
  		if(ac01Store.data.length==0){
  			odin.reset();	
  		}
	}

