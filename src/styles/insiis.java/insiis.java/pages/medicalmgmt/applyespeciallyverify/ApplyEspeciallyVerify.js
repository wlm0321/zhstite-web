function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
}

function doAae031(obj){
	doTime(obj);
	var today = new Date();
	var a = today.format('Y-m-d');
	if(obj.value>a){
		alert("不能大于今天!");
		obj.value=a;
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function getInfo(){
		odin.ext.getCmp('grid').store.removeAll();
		var medOrg=document.all.akb020.value;
		var startDate=document.all.ake010_str.value;
		var endDate=document.all.ake010_end.value;
		var eac001=document.all.eac001.value;
		var eaz005=document.all.eaz005.value;
		var aevDTO={};
		aevDTO.medOrg=document.all.akb020.value;
		aevDTO.startDate=document.all.ake010_str.value;
		aevDTO.endDate=document.all.ake010_end.value;
		aevDTO.eac001=document.all.eac001.value;
		aevDTO.eaz005=document.all.eaz005.value;
  		applyQuery(aevDTO,getInfoSuccess,doFail);
  		}
  	function getInfoSuccess(response){
  		var gridStore=Ext.getCmp("grid").store;
  		var gridData=new Array(response.data.length); 		
  		for(var i=0;i<response.data.length;i++){		
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.eaz008=response.data[i].eaz008;
  			gridData[i].data.ekz003=response.data[i].ekz003;
  			gridData[i].data.eaz005=response.data[i].eaz005;
  			gridData[i].data.eaz012=response.data[i].eaz012;
  			gridData[i].data.akb020=response.data[i].aaz107;
  			gridData[i].data.eac001=response.data[i].eac001; 
  			gridData[i].data.aac003=response.data[i].aac003;
  			gridData[i].data.aac004=response.data[i].aac004;
  			gridData[i].data.akc021=response.data[i].akc021;
  			gridData[i].data.aae030=response.data[i].aae030;
  			gridData[i].data.aae031=response.data[i].aae031;
  			gridData[i].data.eke052=response.data[i].eke052;
  			gridData[i].data.akc264=response.data[i].akc264;
  			gridData[i].data.eke060=response.data[i].eke060;
  			gridData[i].data.ake051=response.data[i].ake051;
  			gridData[i].data.ake039=response.data[i].ake039;
  			gridData[i].data.eke074=response.data[i].eke074;
  			if(response.data[i].ake039-response.data[i].eke074>=0){
  				gridData[i].data.cdefy=response.data[i].ake039-response.data[i].eke074;
  				}else{
  					gridData[i].data.cdefy=0;
  					}
  			gridData[i].data.ake024=response.data[i].ake024; 			
	  		} 
			gridStore.removeAll();
	  		gridStore.add(gridData);
  	}
    function doFail(){
    	
    }
//审核通过
	function green(){
	var store = odin.ext.getCmp('grid').store;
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
	  	    document.all.flag.value="1";
			odin.getGridJsonData("grid");	 
            odin.submit(document.all.verifyForm,doSuccess1,null);  
		   }
	}
	//审核不通过
	function red(){
		var store = odin.ext.getCmp('grid').store;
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
		  		document.all.flag.value="-1";
				odin.getGridJsonData("grid");	 
	            odin.submit(document.all.verifyForm,doSuccess2,null);  
			   }
		}
	function doSuccess1(response){
  		alert("保存成功!");
  		if(response.data!=null){
  			odin.billPrint("YW03010009","","ID "+response.data,true);
  		}else{
  			odin.billPrint("YW03010009","","ID * ",true);
  		}
  		getInfo();
  	}
  	function doSuccess2(response){
  		alert("保存成功!");
  		getInfo();
  	}

