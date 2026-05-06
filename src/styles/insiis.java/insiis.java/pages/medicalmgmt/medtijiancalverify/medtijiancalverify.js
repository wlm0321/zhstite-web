	
	
	function query(){
		if(document.all.eke054.value==""){
		   alert("年份不能为空！");
	  	   return false;   
		}
		if(document.all.eaz002.value==""){
  	       alert("审核状态不能为空！");
  	       return false;   
	  	}
	  	if(document.all.eaz002.value=="1"||document.all.eaz002.value=="2"){
  	       document.all.shtg.disabled=true;
	  	}else{
  	       document.all.shtg.disabled=false;
	  	}
	  	var MedtijiancalverifyBSDTO={};
	  	MedtijiancalverifyBSDTO.aac001 = document.all.aac001.value;
	  	MedtijiancalverifyBSDTO.akc021 = document.all.akc021.vaiue;
	  	var eke054 = document.all.eke054.value;
	  	var eke084 = document.all.eke084.value;
	  	var eaz002 = document.all.eaz002.value;
		//queryByType(eke054,eaz002,queryExpMasterSuccess,failfun,null,null); 
		var sql="select a.eac001 eac001,a.aac003 aac003,b.aab004 aab004,k.akc021 akc021,k.eke083 eke083,k.eke084 eke084,k.aaz308 aaz308 " +
				"from Ac01 a,Ae10 b,Kcid k where a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 like '4%' and k.eke054 = '" + eke054 + "' " +
				"and k.eaz002 = '" + eaz002 + "'";
   if (eke084.replace(/(^\s*)|(\s*$)/g, "").length>0 ){
	sql=sql+" and k.eke084="+  eke084   ;
	}
		if(document.all.aac001.value){
	
		sql=sql+" and a.aac001= "+document.all.aac001.value;
	}
	if(document.all.akc021.value){
	
		sql=sql+" and k.akc021= "+document.all.akc021.value;
	}
//	 document.all.eke054.value = sql;
		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		odin.loadPageGridWithQueryParams('grid1', params); 			
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=(response.data[i])[0];
  			grid1Data[i].data.aac003=(response.data[i])[1];
  			grid1Data[i].data.akc021=(response.data[i])[2];
  			grid1Data[i].data.eke083=(response.data[i])[3];
  			grid1Data[i].data.eke084=(response.data[i])[4];	
  			grid1Data[i].data.aaz308=(response.data[i])[5];
  			
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
  	 function failfun(){
  	 	alert("查询失败！");
  	 }
  	
  	function save(){
		document.all.falg.value="1";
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
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid1");
            odin.submit(document.MedtijiancalverifyForm,doSuccess,fail);  
		   } 
		 document.all.shtg.disabled=true;
	}
	function doSuccess(){
        alert("审核通过");
  		document.all.shtg.disabled=false;
  		query();
  	}
  	
  	function update(){
  		document.all.falg.value=2;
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
            odin.submit(document.MedtijiancalverifyForm,doSuccess1,fail);  
		}
		document.all.shbtg.disabled=true;    
	}
	
		 function fail(response){
	 	odin.showErrorMessage(response);
	 }	
	 
	function doSuccess1(){
  		alert("操作成功");
  		document.all.shbtg.disabled=false;
  		query();
  	}
  	
  	
    //////////////////获取业务的操作日志////////////////////////////
	//function getOpsenoInfo(grid,rowIndex,e){
	//	var aka030=grid.store.data.itemAt(rowIndex).get("aka030");
		//if(aka030=='4'){
	 //       var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
	//        showOriOpLog(opseno);
	   // }else{
	    //	var aaz216=grid.store.data.itemAt(rowIndex).get("aaz216");
		//	return "<a href='javascript:showDetail("+aaz216+")'>费用明细</a>";
	   // }
	//}
	function getOpsenoInfo(grid, rowIndex, colIndex, event){
		var opseno = grid.store.getAt(rowIndex).get('opseno');
		doOpenMoreInfoTab(opseno);
	}
    ///////////////////界面还原///////////////////////////
	/*function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}*/
	function doOpenMoreInfoTab(opseno){
		var src=contextPath+"/common/auditAction.do?method=getOriSource&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="businessOldPage";
		var atitle="业务原始界面";
		var tab=tabs.getItem(aid);        
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);  
	}
	
	
	
	function opsenToDetail(aaz216,params,record){
	var aaz216=record.data.aaz216;
	return "<a href='javascript:showDetail("+aaz216+")'>费用明细</a>";
	
	}
	
	function showDetail(aaz216){
		var src=contextPath+"/pages/medicalmgmt/reimburseverify/ReimburseDetail.jsp?aaz216="+aaz216;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="报销费用明细";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
  	

