	function doSelect(response){	
		document.all.aaz001.value = response.data.aaz001;
		query();		        		
	}
	
	function query(){
		var aaz001 = document.all.aaz001.value;
		loadPersonInfo(aaz001, querySucc, null);
	}
	
	function querySucc(response){
		var benefitListStore = Ext.getCmp("list").store;
    	var rs = new Array();
    	var money = 0;
    	var count = 0;
  		for(i=0;i<response.data.length;i++){
  			rs[i] = new Ext.data.Record(response.data[i]);	
  			money = money + response.data[i].eic101;
  			count = count + 1;			
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		document.all.count.value = count;
  		document.all.money.value = money;
	 	canSave = true;	
	}
	
	function save(){
		odin.submit(document.benefitgovbatchrecoverForm, saveSucc, null);
	}
	
	function saveSucc(response){
		alert("保存成功！");
		odin.reset();
	}

