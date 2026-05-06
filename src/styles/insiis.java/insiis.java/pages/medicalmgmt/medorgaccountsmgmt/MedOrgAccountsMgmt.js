	function findMedOrg(){
		var a = document.all.aae030.value;
		var b = document.all.aae031.value;
		var aae030 = a.replace(/\s|\-/g, "");
		var aae031 = b.replace(/\s|\-/g, "");
		var medDTO = {};
		medDTO.akb020 = document.all.akb020.value;
		medDTO.aae044 = document.all.aae044.value;
		medDTO.aka101 = document.all.aka101.value;
		medDTO.akb023 = document.all.akb023.value;
		medDTO.akb022 = document.all.akb022.value;
		medDTO.aka020 = document.all.aka020.value;
		medDTO.aka021 = document.all.aka021.value;
		medDTO.aae030 = aae030;
		medDTO.aae031 = aae031;
//		odin.alert(document.all.aae044.value+"-"+medDTO.akb020); 
		query(medDTO,findMedOrgSuccess,null);
	}
	function findMedOrgSuccess(response){
		var grid1Store=Ext.getCmp("grid1").store;
		var grid1Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.check = false;
			grid1Data[i].data.aaz107 = (response.data[i]).aaz107;
	        grid1Data[i].data.akb020 = (response.data[i]).akb020;
	        grid1Data[i].data.aae044 = (response.data[i]).aae044;
			grid1Data[i].data.aka101 = (response.data[i]).aka101;
			grid1Data[i].data.akb023 = (response.data[i]).akb023;		
			grid1Data[i].data.aae008 = (response.data[i]).aae008;
			grid1Data[i].data.aae009 = (response.data[i]).aae009;
			grid1Data[i].data.aae010 = (response.data[i]).aae010;
		}
			grid1Store.removeAll();
		  	grid1Store.add(grid1Data);
	}
	function doDbClick(){
		 
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.aae009.value=record.data.aae009;
		document.all.aae008.value=record.data.aae008;
		//odin.setSelectValue("aae008",record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.aaz107.value=record.data.aaz107;
		document.all.aae0441.value=record.data.aae044;
	}
	
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
	function doTime(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		obj.value = date.format('Y-m-d');
	}
	function doAae031(obj){
		doTime(obj);
		if(obj.value==""){
			return false;
		}
	} 
	
	function save1(cxobj){
		if(MDParam.param1=='1'){
			cxobj.disable();
	 	 	return;
	 }
	 
		
		if(document.all.aaz107.value=="")
	  	    {
	  	       alert("请先选择要维护的定点医疗机构");
	  	       return false;   
	  	    }
		odin.submit(document.MedOrgAccountsMgmForm,doSuccess,null); 		
	}
	
	 var fileNameSim = "单位人员信息";
	 var sheetNameSim = "单位人员信息";
	 var querySQLSim = "";
	function expMyLee(){
		var akb020 = document.all.akb020.value;
		var aae044 = document.all.aae044.value;
		var aka101 = document.all.aka101.value;
		var akb023 = document.all.akb023.value;
		var akb022 = document.all.akb022.value;
		var aka020 = document.all.aka020.value;
		var aka021 = document.all.aka021.value;
		var a = document.all.aae030.value;
		var b = document.all.aae031.value;
		var aae030 = a.replace(/\s|\-/g, "");
		var aae031 = b.replace(/\s|\-/g, "");
		var sql;var sql1;var sql2;var sql3;var sql4;var sql5;var sql6;var sql7;var sql8;var sql9;
		    sql = "select a.akb020 定点机构编码,a.aae044 定点机构名称,sbp_public.f_Get_Codeview('AKA101', a.aka101) 等级,sbp_public.f_Get_Codeview('akb023', a.akb023)  类别,a.aae008 银行名称,a.aae009 户名,a.aae010 银行帐号 from Kb01 a where 1=1";
		if(akb020!=null&&akb020!=""){
			sql1 = " and a.akb020 like '%"+akb020+"%'"
		}else{
			sql1 = "";
		}
		if(aae044!=null&&aae044!=""){
			sql2 = " and a.aae044 like '%"+aae044+"%'"
		}else{
			sql2 = "";
		}
		if(aka101!=null&&aka101!=""){
			sql3 = " and a.aka101 = '"+aka101+"'"
		}else{
			sql3 = "";
		}
		if(akb023!=null&&akb023!=""){
			sql4 = " and a.akb023 = '"+akb023+"'"
		}else{
			sql4 = "";
		}
		if(akb022!=null&&akb022!=""){
			sql5 = " and a.akb022 = '"+akb022+"'"
		}else{
			sql5 = "";
		}
		if(aka020!=null&&aka020!=""){
			sql6 = " and a.aka020 like '%"+aka020+"%'"
		}else{
			sql6 = "";
		}
		if(aka021!=null&&aka021!=""){
			sql7 = " and a.aka021 like '%"+aka021+"%'"
		}else{
			sql7 = "";
		}
		if(aae030!=null&&aae030!=""){
			sql8 = " and a.aae030 >= "+aae030+""
		}else{
			sql8 = "";
		}
		if(aae031!=null&&aae031!=""){
			sql9 = " and a.aae030 <= "+aae031+""
		}else{
			sql9 = "";
		}
		sql = sql + sql1 + sql2 + sql3 + sql4 + sql5 +sql6 + sql7 + sql8 + sql9;
		//alert(sql);
		var params = {};
	    params.querySQL = sql;
	    params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('grid1', params);
	    var hql;var hql1;var hql2;var hql3;var hql4;var hql5;var hql6;var hql7;var hql8;var hql9;
	    hql = "select a.akb020 定点机构编码,a.aae044 定点机构名称,sbp_public.f_Get_Codeview('AKA101', a.aka101) 等级,sbp_public.f_Get_Codeview('AKB023', a.akb023)  类别,a.aae008 银行名称,a.aae009 户名,a.aae010 银行帐号 from Kb01 a where 1=1";
	    if(akb020!=null&&akb020!=""){
			hql1 = " and a.akb020 like '%"+akb020+"%'"
		}else{
			hql1 = "";
		}
		if(aae044!=null&&aae044!=""){
			hql2 = " and a.aae044 like '%"+aae044+"%'"
		}else{
			hql2 = "";
		}
		if(aka101!=null&&aka101!=""){
			hql3 = " and a.aka101 = '"+aka101+"'"
		}else{
			hql3 = "";
		}
		if(akb023!=null&&akb023!=""){
			hql4 = " and a.akb023 = '"+akb023+"'"
		}else{
			hql4 = "";
		}
		if(akb022!=null&&akb022!=""){
			hql5 = " and a.akb022 = '"+akb022+"'"
		}else{
			hql5 = "";
		}
		if(aka020!=null&&aka020!=""){
			hql6 = " and a.aka020 like '%"+aka020+"%'"
		}else{
			hql6 = "";
		}
		if(aka021!=null&&aka021!=""){
			hql7 = " and a.aka021 like '%"+aka021+"%'"
		}else{
			hql7 = "";
		}
		if(aae030!=null&&aae030!=""){
			hql8 = " and a.aae030 >= "+aae030+""
		}else{
			hql8 = "";
		}
		if(aae031!=null&&aae031!=""){
			hql9 = " and a.aae030 <= "+aae031+""
		}else{
			hql9 = "";
		}
	    querySQLSim =hql + hql1 + hql2 + hql3 + hql4 + hql5 +hql6 + hql7 + hql8 + hql9;
	    odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
	}
	function doSuccess(){
  		alert("修改完成");
  		findMedOrg();
  		document.all.aae009.value="";
  		document.all.aae008.value="";
	//	odin.setSelectValue("aae008","");
		document.all.aae010.value="";
		document.all.aaz107.value="";
		document.all.aae044.value="";
  	}
  	
  	function expMyExcel(){
	   expExcel("grid1");
	}

