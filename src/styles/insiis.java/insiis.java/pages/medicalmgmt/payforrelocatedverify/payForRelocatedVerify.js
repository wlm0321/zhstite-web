var aac001;
function checkRetrieAdminAudit(response){
	aac001 = response.aac001;
   	document.all.aac001.value=aac001;
   	var qemDTO = {};
   	qemDTO.aac001 = aac001;
   	queryKc94(qemDTO,getKc94Success,null,true,true);
}


function getKc94Success(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aaz308=(response.data[i])[0];
		grid1Data[i].data.aac001=(response.data[i])[1];
		grid1Data[i].data.aac003=(response.data[i])[2];	
		grid1Data[i].data.eae020=(response.data[i])[3];
		grid1Data[i].data.aae019=(response.data[i])[4];
		grid1Data[i].data.aae011=(response.data[i])[5];
		grid1Data[i].data.aaz002=(response.data[i])[6];
		//grid1Data[i].data.aae036=odin.Ajax.formatDateTime((response.data[i])[6]);
		grid1Data[i].data.费用分组="点击合并";
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function doAudit(){
	var store = odin.ext.getCmp('grid1').store;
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
		odin.getGridJsonData("grid1");	
		document.all.flag.value="1"; 
        odin.submit(document.PayForRelocatedVerifyForm,doSuccess,null);  
	   } 
}

function unAudit(){
	var store = odin.ext.getCmp('grid1').store;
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
		odin.getGridJsonData("grid1");	
		document.all.flag.value="2"; 
        odin.submit(document.PayForRelocatedVerifyForm,doSuccess,null);  
	   } 
}

function doSuccess(){
	alert("复核完毕！");
	var qemDTO = {};
   	qemDTO.aac001 = document.all.aac001.value;
	queryKc94(qemDTO,getKc94Success,null,true,true);
}

