
function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=aac001;
	document.all.aac003.value=aac003;
	odin.ext.getCmp('grid').store.removeAll();
  	odin.ext.getCmp('grid3').store.removeAll();
  	var pfeoDTO={};
	pfeoDTO.aac001=document.all.aac001.value;
	pfeoDTO.startDate="";
	pfeoDTO.endDate="";
	queryEspVerify(pfeoDTO,querySuccess,doFail);
	}
function querySuccess(response){
	var gridStore=Ext.getCmp("grid").store;
	var gridData=new Array(response.data.kci9List.length);
	for(var i=0;i<response.data.kci9List.length;i++){	
		gridData[i]=new Ext.data.Record({});
		gridData[i].data.check=false;
		gridData[i].data.eac001=(response.data.kci9List[i])[1].eac001;
		gridData[i].data.aac001=(response.data.kci9List[i])[0].aac001;
		gridData[i].data.aaz308=(response.data.kci9List[i])[0].aaz308;
		gridData[i].data.ekz009=(response.data.kci9List[i])[0].ekz009;
		gridData[i].data.aac003=(response.data.kci9List[i])[1].aac003;
		gridData[i].data.akc021=(response.data.kci9List[i])[0].akc021;
		gridData[i].data.aae001=(response.data.kci9List[i])[0].aae001;
		gridData[i].data.elc007=(response.data.kci9List[i])[0].elc007;
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}
function doDbClick1(grid,rowIndex,event){
	odin.ext.getCmp('grid3').store.removeAll();
	var ds=grid.store.data;
	var ekz006=ds.itemAt(rowIndex).get("ekz009");
	queryInfoItem(ekz006,itemQuerySuccess1,doFail,true,true);
}
function itemQuerySuccess1(response){
	var grid2Store=Ext.getCmp("grid3").store;
	var grid2Data = new Array(response.data.kc25List.length);
	for(var i=0;i<response.data.kc25List.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.aaz217=(response.data.kc25List[i])[1].aaz217;
		grid2Data[i].data.aaz216=(response.data.kc25List[i])[1].aaz216;
		grid2Data[i].data.aaz107=(response.data.kc25List[i])[1].aaz107;
		grid2Data[i].data.ake010=(response.data.kc25List[i])[1].ake010;
		grid2Data[i].data.akb081=(response.data.kc25List[i])[1].akb081;
		grid2Data[i].data.akc264=(response.data.kc25List[i])[1].akc264;
		grid2Data[i].data.ake034=(response.data.kc25List[i])[0].ake034;
		grid2Data[i].data.akb067=(response.data.kc25List[i])[1].akb067;
  		grid2Data[i].data.kbje=(response.data.kc25List[i])[0].akb081-(response.data.kc25List[i])[0].eke045-(response.data.kc25List[i])[0].ake043-(response.data.kc25List[i])[0].ake034;
		grid2Data[i].data.dyzx=(response.data.kc25List[i])[1].ekz006;
	}
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
}
function doFail(){
	
}
//审核通过
	function green1(){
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
            odin.submit(document.all.pfevForm,doSuccess3,null);  
		   }
	}
	//审核不通过
	function red1(){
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
	            odin.submit(document.all.pfevForm,doSuccess3,null);  
			   }
		} 
	function doSuccess3(){
  		alert("保存成功!");
  		odin.ext.getCmp('grid').store.removeAll();
  		odin.ext.getCmp('grid3').store.removeAll();
  		var pfeoDTO={};
		pfeoDTO.aac001=document.all.aac001.value;
		pfeoDTO.startDate="";
		pfeoDTO.endDate="";
		queryEspVerify(pfeoDTO,querySuccess,doFail);
  		}

