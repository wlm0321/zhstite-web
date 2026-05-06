	function findPersonInfo(response){
	 var aac001=response.aac001; 
	 document.all.aac001.value=aac001;
	 getPersonCardInfo(aac001,getPersonCardInfoSuccess,null);
	   
	}
	function getPersonCardInfoSuccess(response){
	 var ab02Store=Ext.getCmp("queryList").store;
     var ab02Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
			ab02Data[i]=new Ext.data.Record({});
			ab02Data[i].data.check=true;
			ab02Data[i].data.aac001=response.data[i].aac001;
			ab02Data[i].data.eac001=response.data[i].eac001;
			ab02Data[i].data.aae135=response.data[i].aae135;
			ab02Data[i].data.aac003=response.data[i].aac003;
			ab02Data[i].data.aac004=response.data[i].aac004;
			ab02Data[i].data.eac051=response.data[i].eac051;
			ab02Data[i].data.aae044=response.data[i].aae044;
		} 
		ab02Store.removeAll();
		ab02Store.add(ab02Data);
	}
	function getOrgInf(response){
	   employeeSearch(response);
	}
	function save(){
     odin.submit(document.batchCardChangeForm,saveSuccess,null); 
	  // expSocietyText("queryList");
	}
	function saveSuccess(response){
	  odin.alert("保存成功",doOther);
	 
	}
	function doOther(){
	 odin.reset();
	}
	function clear(){
	  odin.reset();
	}
	function saveAll(){
	}
	function query(){}
	function compute(){}

    function employeeSearch(response){
        var aaz001=response.data.aaz001;
		if(aaz001!=""){	    
			 odin.loadPageGridWithQueryParams("queryList",{aaz001:aaz001});	 
		}	  	
  	}

