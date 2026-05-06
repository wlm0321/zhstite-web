  	
	var canSave=false;
	
	function doChange(response){
		document.all.aaz001.value = response.data.aaz001;
	}
	
	function doChangeFail(response){
		odin.showErrorMessage(response);
	}
	
	function canBenefitPause(response){
		document.all.aac001.value = response.aac001;
	}
	
	function doQuery(){
		var aac001=document.all.aac001.value;
		var aaz001=document.all.aaz001.value;
		var eab009=document.all.eab009.value;
		var aae008=document.all.aae008.value;
		var aae002=document.all.aae002.value;
		
		
		
		loadBasicInfo(aac001,aaz001,eab009,aae008,aae002,loadBasicInfoSucc,loadBasicInfoFail);
	}
	
	function loadBasicInfoSucc(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    		rs[i].data.hz='';
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		canSave= true;
	}
	
	function loadBasicInfoFail(response){
		odin.showErrorMessage(response);
	}
	
	function save(){
		if(!canSave){
	 		odin.alert("请先查询,再保存！");
	 		return;
	 	}
	 	
	 	var addStore = Ext.getCmp('list').store;	
		var records="";
		var j=0;
		var total = 0;
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				if(addStore.data.itemAt(i).get('flag')=='未到帐'){
					alert(addStore.data.itemAt(i).get('aac003')+"未到帐,不能保存！");
					//alert("11");
					return;
				}
				records=records+addStore.data.itemAt(i).get("aac001")+",";
				j++;
				total = parseFloat(total) + Math.round(parseFloat(addStore.data.itemAt(i).get('eic009'))*100)/100;
			   }	
		}
 		if(!records){
			alert("请选择人员");
			return;
		}
		if(!confirm("本次核定共:"+j+"人,核定金额:"+total+"元"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }	
		records=records.substr(0,records.length-1); 
		document.all.gridAac001.value=records;
	 	odin.submit(EnterbenefitpatchForm,saveSucc,saveFail);	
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

	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}



	
			
	
	
	
	
	

