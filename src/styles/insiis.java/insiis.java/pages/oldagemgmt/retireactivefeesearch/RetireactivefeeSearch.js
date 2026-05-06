function doQuery(){
	var aae001;
	var aaz001;
	
	if(document.all.aae001.value==null || document.all.aae001.value==""){
		odin.alert("请输入年度！");
	}

	if(document.all.aaz001.value==null || document.all.aaz001.value==""){
		odin.alert("请输入单位！");
	}
	aae001=document.all.aae001.value;
	aaz001=document.all.aaz001.value;
	findInfo(aaz001,aae001,getInfoSuccess,checkFail);		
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
	
		
function checkFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}

