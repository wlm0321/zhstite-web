       	////////////控制日期格式////////////
 	function time(){
		var data=SysParam.opym;
		document.all.aae001.value=data.toString().substring(0,4);
	}
	
	function save(){}
	    function query(){}
	function compute(){}
	function clear(){
		odin.reset();
	}
	
	function findPersonInfo(record){
		var aac001=record.aac001;
		var aae001=document.all.aae001.value;
		if(aac001!=null&&aac001!=""){
			var aaz001="";
			getMedicalAccountQuery(aac001,aaz001,aae001,getMedicalAccountQuerysuccfun,checkfail);
		}
	}
	
	function getUnitsInsureInfo(response){
		var aaz001=response.data.aaz001;
		var aae001=document.all.aae001.value;
		if(aaz001!=null&&aaz001!=""){
			var aac001="";
			getMedicalAccountQuery(aac001,aaz001,aae001,getMedicalAccountQuerysuccfun,checkfail);
		}
	}
	
	
	 function checkfail(response){
	 	odin.showErrorMessage(response);
		odin.reset();
	 }
	 
	 function getMedicalAccountQuerysuccfun(response){
	 	 	var ac01Store=Ext.getCmp("ac58").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i] = new Ext.data.Record(response.data[i]);
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 
	 }
	 
	   //退休失败导出
     function expExcelData2(){
		expExcel("ac58");	
     }

