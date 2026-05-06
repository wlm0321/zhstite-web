function itemQuerySuccess(response){
	 
	var grid1Store=Ext.getCmp("grid2").store;
	var grid1Data = new Array(response.data.queryList_yp.length);
	for(var i=0;i<response.data.queryList_yp.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		 
		grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
		grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
		grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
		
		grid1Data[i].data.aka061=(response.data.queryList_yp[i])[3];
		
		grid1Data[i].data.aka062=(response.data.queryList_yp[i])[4];
		
		grid1Data[i].data.aka067=(response.data.queryList_yp[i])[5];
		grid1Data[i].data.aka068=(response.data.queryList_yp[i])[6];
		grid1Data[i].data.akc226=(response.data.queryList_yp[i])[7];
		grid1Data[i].data.aae019=(response.data.queryList_yp[i])[8];
		grid1Data[i].data.aka069=(response.data.queryList_yp[i])[9];
		grid1Data[i].data.akc228=(response.data.queryList_yp[i])[10];
		grid1Data[i].data.aae283=(response.data.queryList_yp[i])[11];
		
	
		grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[12];
		
		grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
		grid1Data[i].data.akc065="";
		grid1Data[i].data.kbje=(response.data.queryList_yp[i])[8] - (response.data.queryList_yp[i])[10];
		
		
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
	
	
		var grid2Store=Ext.getCmp("grid3").store;
	var grid2Data = new Array(response.data.queryList_zl.length);
	for(var i=0;i<response.data.queryList_zl.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		 
		grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
		grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
		grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
		
		grid2Data[i].data.aka061=(response.data.queryList_zl[i])[3];
		
		grid2Data[i].data.aka062=(response.data.queryList_zl[i])[4];
		
		grid2Data[i].data.aka067=(response.data.queryList_zl[i])[5];
		grid2Data[i].data.aka068=(response.data.queryList_zl[i])[6];
		grid2Data[i].data.akc226=(response.data.queryList_zl[i])[7];
		grid2Data[i].data.aae019=(response.data.queryList_zl[i])[8];
	 
		grid2Data[i].data.aka069=(response.data.queryList_zl[i])[9];
		grid2Data[i].data.akc228=(response.data.queryList_zl[i])[10];
		grid2Data[i].data.aae283=(response.data.queryList_zl[i])[11];
		
	
		grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[12];
		
		grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
		grid2Data[i].data.akc065="";
		 
		grid2Data[i].data.kbje=(response.data.queryList_zl[i])[8] - (response.data.queryList_zl[i])[10];
		
		
	}
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
	
}
 function beforeTabChange(tabPanel,newTab,currentTab){
 	  var aaz216=document.all.aaz216.value;
 	  var aae283=document.all.aae283.value;
 
        if(newTab.getId()=="tab1"){//药品明细
	        var sql="select a.eke057 ,a.ake001,c.ake002,a.ake006,c.aka062,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.akc228) kbje,a.aaz107,a.aaz217,a.akb020 ,b.aaz212 ,d.ake010 ,b.akc269,b.akc265,d.ekz025,a.aka074,a.ake005,a.ake007   from Kc22 a,Kc36 b,Ka02 c ,Kc25 d where a.aaz213=b.aaz213(+) and d.aaz216=a.aaz216 and d.aae283=a.aae283 and c.ake001=a.ake001  and  a.ake003 = '1'    " +
 			" and a.aaz216 = " + aaz216 +" and a.aae283="+aae283  ;
 			 			if(document.all.ake001.value){
		sql=sql+" and a.ake001="+document.all.ake001.value;
	}
		if(document.all.ake002.value){
		sql=sql+" and c.ake002 like '%"+document.all.ake002.value+"%' ";
	}
		if(document.all.ake005.value){
		sql=sql+" and a.ake005="+document.all.ake005.value;
	}
		if(document.all.ake006.value){
		sql=sql+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
	}
		if(document.all.ake007bg.value){
		sql=sql+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
	}
		if(document.all.ake007ed.value){
		sql=sql+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
	}
 			
            var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
    		}	
        if(newTab.getId()=="tab2"){//诊疗明细
	        var sql="select a.eke057 ,a.ake001,c.ake002,a.ake006,c.aka062,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.akc228) kbje　 , a.aaz107 ,a.aaz217,a.akb020   ,b.aaz212 ,d.ake010 ,b.akc269,b.akc265 ,d.ekz025 ,a.ake005,a.ake007    from Kc22 a,Kc36 b,Ka03 c ,Kc25 d where a.aaz213=b.aaz213(+)  and d.aaz216=a.aaz216 and d.aae283=a.aae283  and c.ake001=a.ake001    and (a.ake003 = '2' or a.ake003 = '3')    "
			+" and a.aaz216 = " + aaz216 +" and a.aae283="+aae283  ;
  			if(document.all.ake001.value){
		sql=sql+" and a.ake001="+document.all.ake001.value;
	}
		if(document.all.ake002.value){
		sql=sql+" and c.ake002 like '%"+document.all.ake002.value+"%' ";
	}
		if(document.all.ake005.value){
		sql=sql+" and a.ake005="+document.all.ake005.value;
	}
		if(document.all.ake006.value){
		sql=sql+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
	}
		if(document.all.ake007bg.value){
		sql=sql+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
	}
		if(document.all.ake007ed.value){
		sql=sql+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
	}
 
 	        var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid3', params);
	}    
}
	
	
	
 function medListquery(query){
 	var sql="select a.eke057 ,a.ake001,c.ake002,a.ake006,c.aka062,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.akc228) kbje,a.aaz107,a.aaz217,a.akb020 ,b.aaz212 ,d.ake010 ,b.akc269,b.akc265,d.ekz025,a.aka074 ,a.ake005,a.ake007  from Kc22 a,Kc36 b,Ka02 c ,Kc25 d where a.aaz213=b.aaz213(+) and d.aaz216=a.aaz216 and d.aae283=a.aae283 and c.ake001=a.ake001  and  a.ake003 = '1'    " +
 			" and a.aaz216 = " + query.aaz216 +" and a.aae283="+query.aae283  ;
 
 	  var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
	
 	
 }
 function deduct2(e){
	    var grid = e.grid;
	    var record = e.record;
	    var field = e.field;
	 
	    var originalValue = e.originalValue;
	    var value = e.value;
	    row = e.row;
	    var column = e.column;
	    var rowData=grid.store.getAt(row);
	   
	    document.all.ekz025.value=rowData.get('ekz025');
	   
     if((document.all.ekz025.value=='1')||(document.all.ekz025.value=='2')){
		 	alert("该定点医疗机构已经经过月结算,不能扣款");
	 	rowData.set('akc265',"");
	 	return;
	 }
	    
	   
	 if(rowData.get('akc265')>rowData.get('kbje')){
	 	alert("扣除金额不能大于可报金额");
	 	return;
	 }
	 
    document.all.rownum.value=row;
       
       
	
	 
	  var c=rowData.get('akc265');
	 
	  if(c.length<1){
	 	alert("请先输入金额");
	 	return;
	 }
	  
 	  	var aaz212 = rowData.get('aaz212');//人员医疗费用复核扣款事件ID
 	  	var aka075 = rowData.get('aka075');//扣款类型
 	  	var aaz217 = rowData.get('aaz217');//
 	  	var aaz216 = rowData.get('aaz216');//
 	  	var aae283 = rowData.get('aae283');//结算次序号
 	  	var ake010 = rowData.get('ake010');//就诊结算日期
 	  	
 	  	var eae020 = document.all.eae020.value;//医保小险种类型
 	  
 	  	var aaz107 = rowData.get('aaz107');//
 	  	var aaz213 = rowData.get('aaz213');//人员医疗费用明细ID
 	  	var eke057 = rowData.get('eke057');//医嘱明细序号
 	  	var akc269 = document.all.akc269.value;//扣款原因
 	 // 	var eke079 = rowData.get('eke079');//扣款数量
 	  	var akc265 = rowData.get('akc265');//扣款金额
                 	
 		var qemDTO=  {};
 	 if(aaz212==null){
 	 	aaz212="0";
 	 }
 	    qemDTO.ake010=ake010;
 		qemDTO.aaz212=aaz212;
 		qemDTO.aaz217=aaz217;
 		qemDTO.aaz216=aaz216;
 		qemDTO.aae283=aae283;
 		qemDTO.eae020=eae020;
 		qemDTO.aaz107=aaz107;
 		qemDTO.aaz213=aaz213;
 		qemDTO.eke057=eke057;
 		qemDTO.akc269=akc269;
 		qemDTO.akc265=akc265;
 		qemDTO.flag="1";
 		 
 	    deductSave(qemDTO,success,null);
 		 

 		
 }
 function success(response){
  
 	 
 		 
  document.all.flag1.value='1';
 	 
 var dto= {};
     
 dto.aaz216=document.all.aaz216.value;
 dto.aae283=document.all.aae283.value;
 dto.eae020=document.all.eae020.value;
     window.returnValue=dto;
  
 	alert("修改成功");	
 }
 
 function doselect(record,index){
  
     
    document.all.akc269.value=record.get('key');
 }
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
	if(obj.value==""){
		return false;
	}
	 
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
 


