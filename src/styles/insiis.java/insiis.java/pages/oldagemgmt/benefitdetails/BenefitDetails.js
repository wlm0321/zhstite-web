	var canSave= false;
	var aac001;
	var aac007;
	function doSelect(record){
		//人员ID	
		aac001 	= record.aac001;
		checkperson(aac001,checkSucc,checkFail);			
	}
	
	function checkSucc(response){
			
			
			
		}
		
	function checkFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

	
	function query(){
		if(aac001==null || aac001 ==''){
			odin.alert("请先选择人员");
			return;
		}
		if(document.all.aac007.value==null || document.all.aac007.value ==''){
			odin.alert("请先输入时间");
			return;
		}	 
		 aac007 =new String(new String(document.all.aac007.value).substr(0,4))+(new String(document.all.aac007.value)).substr(5,6);	 
		findInfo(aac001,aac007,getInfoSuccess,checkFail);			
	}
	
	function getInfoSuccess(response){
		
		var griddataStore=Ext.getCmp("list").store;
  		var griddataData=new Array(response.data.length);
  		
  		for(var i=0;i<response.data.length;i++){	
  					griddataData[i]=new Ext.data.Record(response.data[i]);					
  		}
		griddataStore.removeAll();
  		griddataStore.add(griddataData); 	
		
	}		
	
	function print(){
	
		if(confirm("是否打印离休干部养老金发放明细单？")){
			odin.billPrint("JX02010011","", " KSSJ  "+ aac007 +"  RYID  "+aac001,true);				
		}		
			odin.reset();
		}		
    	

	
	
	function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}	

