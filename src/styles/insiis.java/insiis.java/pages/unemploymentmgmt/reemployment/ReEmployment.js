		var canSave= false;
	
	function retrivePersonInfo(){
		if(document.all.aaz002.value==null){
			odin.alert("请先输入业务期");
		}	
		retrivePerson(document.all.aaz002.value,retrivePersonSucc,doFail);

	}
	
	function retrivePersonSucc(response){
			var personInfoLst=response.data;
		var gridItemStore=Ext.getCmp("gridItem").store;
		var itemData = new Array(personInfoLst.length);	
		var count=0;
		var femail=0;
		for(var i=0;i<personInfoLst.length;i++){	
					itemData[i] = new Ext.data.Record({});
					itemData[i].data.flag = false;
					itemData[i].data.aac001 = personInfoLst[i].aac001;
					itemData[i].data.eac001 = personInfoLst[i].eac001;
					itemData[i].data.aac003 = personInfoLst[i].aac003;
					itemData[i].data.aac004 = personInfoLst[i].aac004;
					itemData[i].data.ejc004 = personInfoLst[i].ejc004;
					itemData[i].data.ejc016 = 01;
					itemData[i].data.ejc001 = personInfoLst[i].ejc001;
					itemData[i].data.eae007 = personInfoLst[i].eae007;
					itemData[i].data.eae008 = personInfoLst[i].eae008;
					itemData[i].data.ejc007 = SysParam.sysdate.format('Y-m-d');
					itemData[i].data.eab036=personInfoLst[i].eab036;
					itemData[i].data.ajc097_1  =personInfoLst[i].ajc097_1;
					itemData[i].data.ajc097 =personInfoLst[i].ajc097;
					itemData[i].data.ajc059  =personInfoLst[i].ajc059;
					itemData[i].data.aaz001  =personInfoLst[i].aaz001;
					itemData[i].data.aaz159  =personInfoLst[i].aaz159;					
//					if(personInfoLst[i].aac004==2){
//						femail=femail+1;
//					}
//					count=count+1;
	}
		gridItemStore.removeAll();
		gridItemStore.add(itemData);
	
	
	canSave=true;
	}
	
	
	
//保存
function save(){
	
		if(!canSave){
			odin.alert("请先查询");
			return;
		}	
    	
		var addStore = Ext.getCmp('gridItem').store;	
		var listData = new Array();  
		var j=0;
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
		
			if(check ){
				listData[j]={};				
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
		
				listData[j].aaz159=addStore.data.itemAt(i).get('aaz159');
				listData[j].check=addStore.data.itemAt(i).get('check');				
				listData[j].aaz001=addStore.data.itemAt(i).get('aaz001');	
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');	
				listData[j].ejc004=addStore.data.itemAt(i).get('ejc004');
				listData[j].eae007=addStore.data.itemAt(i).get('eae007');
				listData[j].eae008=addStore.data.itemAt(i).get('eae008');
				listData[j].ejc007=addStore.data.itemAt(i).get('ejc007');
				listData[j].eab036=addStore.data.itemAt(i).get('eab036');
				listData[j].ajc097=addStore.data.itemAt(i).get('ajc097');
				listData[j].ajc059=addStore.data.itemAt(i).get('ajc059');
				listData[j].ejc016=addStore.data.itemAt(i).get('ejc016');
				listData[j].ejc001=addStore.data.itemAt(i).get('ejc001');
				listData[j].eab036=addStore.data.itemAt(i).get('eab036');
				listData[j].ajc097_1=addStore.data.itemAt(i).get('ajc097_1');
				listData[j].ajc097=addStore.data.itemAt(i).get('ajc097');
				listData[j].ajc059=addStore.data.itemAt(i).get('ajc059');
			   }	
		}

	    var addData = Array(j);
		for (var i = 0; i < listData.length; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		
		}
	    addStore.removeAll();
  		addStore.add(addData);
        odin.getGridJsonData("gridItem");
		odin.submit(document.ReEmploymentForm,doSuccess,doFail);	



}


	//提交数据并保存
function doSuccess(response){
	
	var aaz002 = response.data;
	alert("保存成功");	
		if(confirm("是否打印“失业保险金中断证明书”")){
				odin.billPrint("JX02010028",""," YWRZID "+aaz002,true);
			
		}
	odin.reset();
}
//校验失败
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
function query(){
	retrivePersonInfo();
}
function clear(){}
function compute(){}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		

