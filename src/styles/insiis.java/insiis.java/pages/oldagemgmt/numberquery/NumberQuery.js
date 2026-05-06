
	function doQuery(){
		searchPersonInfo(succfun,failfun);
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
	
	function expExcelData(){
		expExcel("list");
	} 
	


