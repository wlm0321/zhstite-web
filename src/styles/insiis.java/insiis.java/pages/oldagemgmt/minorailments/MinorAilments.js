	//var param1=MDParam.param1;
	
	function doQuery(){	
		
			var aaa111=document.all.aaa111.value;
			var aaa036=document.all.aaa036.value;
			searchPersonInfo(aaa111,MDParam.param1,aaa036,succfun,failfun);
		
	}
	function succfun(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
	}


	function failfun(response){
		odin.showErrorMessage(response);
	}
	
	
	
	function save(){	
		document.all.params.value=MDParam.param1;
		var addStore = Ext.getCmp('list').store;	
		var listData = new Array(); 
		var aac001=0;
		var aaz159=0;  
		var j=0; 
		var total = 0;
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				if(addStore.data.itemAt(i).get('aae116')=='2'){
					alert(addStore.data.itemAt(i).get('aac003')+"已经终止,不能保存！");
					return;
				}
				listData[j]={};				
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].aaz308=addStore.data.itemAt(i).get('aaz308');
				listData[j].eac046=addStore.data.itemAt(i).get('eac046');
				listData[j].eae003=addStore.data.itemAt(i).get('eae003');
				listData[j].aaa036=addStore.data.itemAt(i).get('aaa036');
				listData[j].aaa037=addStore.data.itemAt(i).get('aaa037');
				listData[j].check=addStore.data.itemAt(i).get('check');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].aab001=addStore.data.itemAt(i).get('aab001');
				listData[j].aab004=addStore.data.itemAt(i).get('aab004');
						
				j++;
			   }	
		}
 		if(j==0){
			odin.alert("请先选中人员");
    		return;
		}
    	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}
	    
    	addStore.removeAll();
  		addStore.add(addData);
        odin.getGridJsonData("list");

     	odin.submit(document.MinorAilmentsForm,saveSuccess,failfun);		
     		
		
		
	}
	
	function saveSuccess()
{
	odin.alert("保存成功",doOther);
}
	
	function doOther(){
		odin.reset();
	}
	
		
	function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}
	
	
	
	
	
	

