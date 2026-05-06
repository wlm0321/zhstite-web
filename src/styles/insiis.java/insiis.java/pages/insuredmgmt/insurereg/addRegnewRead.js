 var aac001;
 function clear(){
     	odin.reset();
     }
     
     function query(){}
     
     function compute(){}
     
     function save(){
     	odin.getGridJsonData("list2");
     	saveDslw(aac001,saveSuccess,null);
     }
     
     function saveSuccess(response){
     	alert("地税发送成功");
     	odin.reset();
     }
     
     
     function checkPersonInfo(record){
     	 aac001=record.aac001;
     	if(aac001!=""){ 
			 checkDslw(aac001,checkDslwSuccess,checkPersonInsuStateFail);	 	 
		}  
     }
     
     function checkPersonInsuStateFail(response){
  	      odin.showErrorMessage(response);
  	     //odin.reset();
  	}
  	
  	function checkDslwSuccess(response){
  		var ab02Store=Ext.getCmp("list2").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.eac001=response.data[i].eac001;	
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eac151=response.data[i].eac151;
  			ab02Data[i].data.aaz002=response.data[i].aaz002;
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 
  	}

