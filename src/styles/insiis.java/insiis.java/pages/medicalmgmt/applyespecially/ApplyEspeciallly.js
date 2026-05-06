var itemData;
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

function getApplyInfo1(){
	odin.ext.getCmp('grid5').store.removeAll();
	if(document.all.eaz002.value=="0"){
		document.all.cx.disabled=false;
		document.all.jr.disabled=false;
	}
	if(document.all.eaz002.value=="1"){
		document.all.jr.disabled=true;
		document.all.cx.disabled=false;
	}
	if(document.all.eaz002.value=="2"){
		document.all.jr.disabled=false;
		document.all.cx.disabled=true;
	}
	var medOrg=document.all.akb020.value;
	var startDate=document.all.ake010_str.value;
	var endDate=document.all.ake010_end.value;
	var eac001=document.all.eac001.value;
	var eaz002=document.all.eaz002.value;
	var aqDTO={};
	aqDTO.medOrg=document.all.akb020.value;
	aqDTO.startDate=document.all.ake010_str.value;
	aqDTO.endDate=document.all.ake010_end.value;
	aqDTO.eac001=document.all.eac001.value;
	aqDTO.eaz002=document.all.eaz002.value;
	aqDTO.eaz006=document.all.eaz006.value;
 	queryInfoMsg(aqDTO,getInfoSuccess,doFail);
}
//	function getApplyInfo1(){
//		odin.ext.getCmp('grid5').store.removeAll();
//		if(document.all.eaz002.value=="0"){
//			document.all.cx.disabled=false;
//			document.all.jr.disabled=false;
//		}
//		if(document.all.eaz002.value=="1"){
//			document.all.jr.disabled=true;
//			document.all.cx.disabled=false;
//		}
//		if(document.all.eaz002.value=="2"){
//			document.all.jr.disabled=false;
//			document.all.cx.disabled=true;
//		}
//		var medOrg=document.all.akb020.value;
//		var startDate=document.all.ake010_str.value;
//		var endDate=document.all.ake010_end.value;
//		var eac001=document.all.eac001.value;
//		var eaz002=document.all.eaz002.value;
//		
//	}
	
	function getInfoSuccess(response){
  		var gridStore=Ext.getCmp("grid5").store;
  		var gridData=new Array(response.data.queryList.length); 		
  		for(var i=0;i<response.data.queryList.length;i++){		
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.eaz005=(response.data.queryList[i])[0].eaz005;
  			gridData[i].data.eaz008=(response.data.queryList[i])[0].eaz008;
  			gridData[i].data.ekz003=(response.data.queryList[i])[0].ekz003;
  			gridData[i].data.eaz002=(response.data.queryList[i])[0].eaz002;
  			gridData[i].data.eaz012=(response.data.queryList[i])[0].eaz012;
  			gridData[i].data.eaz006=(response.data.queryList[i])[0].eaz006;
  			gridData[i].data.akb020=(response.data.queryList[i])[0].aaz107;
  			gridData[i].data.eac001=(response.data.queryList[i])[1].eac001;
  			gridData[i].data.aaz216=(response.data.queryList[i])[0].aaz216; 
  			gridData[i].data.ake023=(response.data.queryList[i])[1].ake023;
  			gridData[i].data.aac003=(response.data.queryList[i])[1].aac003;
  			gridData[i].data.aac004=(response.data.queryList[i])[1].aac004;
  			gridData[i].data.akc021=(response.data.queryList[i])[1].akc021;
  			gridData[i].data.aae030=(response.data.queryList[i])[1].aae030;
  			gridData[i].data.aae031=(response.data.queryList[i])[1].aae031;
  			gridData[i].data.eke052=(response.data.queryList[i])[1].eke052;
  			gridData[i].data.akb081=(response.data.queryList[i])[1].akb081;
  			gridData[i].data.eke060=(response.data.queryList[i])[1].eke060;
  			gridData[i].data.ake051=(response.data.queryList[i])[1].ake051;
  			gridData[i].data.ake039=(response.data.queryList[i])[1].ake039;
  			gridData[i].data.eke074=(response.data.queryList[i])[2].eke074;
  			if((response.data.queryList[i])[1].ake039-(response.data.queryList[i])[2].eke074>=0){
  				gridData[i].data.cdefy=odin.round((response.data.queryList[i])[1].ake039-(response.data.queryList[i])[2].eke074,2);
  				}else{
  					gridData[i].data.cdefy=0;
  					}
  			gridData[i].data.ake024=(response.data.queryList[i])[1].ake024; 
  			gridData[i].data.费用分组="点击合并";			
	  		} 
		gridStore.removeAll();
  		gridStore.add(gridData);
  	}
	function doFail(){
		
	}
	function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		var aaz216=ds.itemAt(rowIndex).get("aaz216");
		queryItem(aaz216,itemQuerySuccess,queryFail);      
	}
	function itemQuerySuccess(response){
	
		
	var grid1Data = new Array(response.data.queryList_yp.length);
	for(var i=0;i<response.data.queryList_yp.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
		grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
		grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
		grid1Data[i].data.ake005=(response.data.queryList_yp[i])[16];
		grid1Data[i].data.ake006=(response.data.queryList_yp[i])[17];
		grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
		grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
		grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
		grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
		grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
		grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
		grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
		grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
		grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[11];
		grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
		grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
		grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
		grid1Data[i].data.kbje=odin.round((response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8],2);
		grid1Data[i].data.aka061=(response.data.queryList_yp[i])[15];
	}
	
	var grid2Data = new Array(response.data.queryList_zl.length);
	for(var i=0;i<response.data.queryList_zl.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
		grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
		grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
		grid2Data[i].data.ake005=(response.data.queryList_zl[i])[16];
		grid2Data[i].data.ake006=(response.data.queryList_zl[i])[17];
		grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
		grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
		grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
		grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
		grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
		grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
		grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
		grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
		grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[11];
		grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
		grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
		grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
		grid2Data[i].data.kbje=odin.round((response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8],2);	
		grid2Data[i].data.aka061=(response.data.queryList_zl[i])[15];
	}
		var obj ={};
		obj.grid1Data=grid1Data;
		obj.grid2Data=grid2Data;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");
	
	    /**
	    itemData = new Array(response.data.length);
	    for(var i=0;i<response.data.length;i++){
			itemData[i] = new Ext.data.Record({});
			itemData[i].data.ekd007 = i+1;
			itemData[i].data.ake003 = response.data[i].ake003;
			itemData[i].data.ake005 = response.data[i].ake005;
			itemData[i].data.ake006 = response.data[i].ake006;
			itemData[i].data.aka074 = response.data[i].aka074;
			itemData[i].data.aka067 = response.data[i].aka067;
			itemData[i].data.aka068 = response.data[i].aka068;
			itemData[i].data.akc226 = response.data[i].akc226;
			itemData[i].data.aae019 = response.data[i].aae019;
			itemData[i].data.aka069 = response.data[i].aka069;
			itemData[i].data.akc228 = response.data[i].akc228;
			itemData[i].data.ekc058 = response.data[i].aae019-response.data[i].akc228;
			}
		var obj ={};
		obj.itemData=itemData;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");
		**/	
	}
	function queryFail(){
	}
	/**
	function showOriOpLog(aaz216){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&aaz216="+aaz216;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}**/
	//审核通过
	function green(){
	var store = odin.ext.getCmp('grid5').store;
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
			odin.getGridJsonData("grid5");	 
            odin.submit(document.all.applyForm,doSuccess,null);  
		   }
	}
	//审核不通过
	function red(){
		var store = odin.ext.getCmp('grid5').store;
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
				odin.getGridJsonData("grid5");	 
	            odin.submit(document.all.applyForm,doSuccess,null);  
			   }
		} 
	function doSuccess(response){
  		alert("保存成功!");
  		getApplyInfo1();
  		document.all.printflag.value=response.data;
  		}
  	function print(){
//  		var aaz1071=document.all.akb020.value;
//  		if(aaz1071==""){
//  		 	aaz1071='*';
//  		}
//  		var eac001=document.all.eac001.value;
//  		if(eac001==""){
//  			eac001='*';
//  		}
//  		var aae030=document.all.ake010_str.value.replace(/-/g,"");
//  		if(aae030==""){
//  			aae030='*';
//  		}
//  		var aae031=document.all.ake010_end.value.replace(/-/g,"");
//  		if(aae031==""){
//  			aae031='*';
//  		}
		var aaz216 = "''";
		var store = odin.ext.getCmp('grid5').store;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	    	aaz216 = aaz216 + ",'"+rs.get('aaz216')+"'";
	  	    }
		}	
		odin.billPrint("YW03010009","","ID " +aaz216,true);	
  		/**
  		if((document.all.printflag.value=="")||(document.all.flag.value=="-1")){
  			alert("没有可以操作的记录");
  			return false;
  		}
  		var printFlag=document.all.printflag.value;
  		if(printFlag!=null){
  			odin.billPrint("YW03010009","","ID "+printFlag,true);
  		}else{
  			odin.billPrint("YW03010009","","ID *",true);
  		}*/
  	}
  	
  	function namePrint(){
	   var aaz216 = "''";
		var store = odin.ext.getCmp('grid5').store;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	    	aaz216 = aaz216 + ",'"+rs.get('aaz216')+"'";
	  	    }
		}	
		odin.billPrint("YW03030053","","ID " +aaz216,true);	
	}


