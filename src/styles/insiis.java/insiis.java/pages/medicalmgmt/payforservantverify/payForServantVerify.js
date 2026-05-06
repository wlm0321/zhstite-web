function query(){
	Ext.getCmp("gridReiExp").store.removeAll();
	var qemDTO = {};
	qemDTO.aac001 = document.all.aac001.value;
	qemDTO.aac003 = document.all.aac003.value;
	qemDTO.aae135 = document.all.aae135.value;
	qemDTO.aae001 = document.all.aae001.value;
	if(document.all.aae001.value == ""){
		alert("请输入年度！");
	}else{
		applyQuery(qemDTO,queryExpMasterSuccess,null);
	}
}

function queryExpMasterSuccess(response){
	var grid1Store=Ext.getCmp("gridReiExp").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.ekz009=(response.data[i])[6];
		grid1Data[i].data.eac001=(response.data[i])[0];
		grid1Data[i].data.aac003=(response.data[i])[1];	
		grid1Data[i].data.elc007=(response.data[i])[2];
		grid1Data[i].data.aae013=(response.data[i])[3];
		grid1Data[i].data.aae011=(response.data[i])[4];
		grid1Data[i].data.aae036=odin.Ajax.formatDateTime((response.data[i])[5]);
		grid1Data[i].data.aae016=(response.data[i])[7];
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
 }
  	 
 function isEmpty(){
 	document.all.aae001.value="";
 }
 
 function doAudit(){		
  	var store = odin.ext.getCmp('gridReiExp').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{  	
  		document.all.flag.value = "1";
	  	odin.getGridJsonData('gridReiExp'); 	 
		odin.submit(document.PayForServantVerifyForm,doAuditSuccess,null); 
	}
}

function doAuditSuccess(){
	alert("公务员困难补助复核成功！");
	query();
}

function unAudit(){
  	var store = odin.ext.getCmp('gridReiExp').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{  	
  		document.all.flag.value = "2";
	  	odin.getGridJsonData("gridReiExp"); 	 
		odin.submit(document.PayForServantVerifyForm,unAuditSuccess,null); 
	}
}

function unAuditSuccess(){
	alert("审核不通过！");
	query();
}

