	var canSave = true;
	var fileNameSim = "医院导出";
	var sheetNameSim ="医院导出";
    var querySQLSim = "";

function findMedOrg(){
	
	  var hql="select t.aaz107,t.akb020,t.aae044,t.aka101,t.akb029,t.akb023,t.akb022,t.akb024,t.aaa162,t.aae004,t.aae005,t.aae006,t.ake514," +
			"t.akf003,t.ekf010,t.aae030,t.aae031,t.aaa027,t.aae159,t.aae007,t.aae100,t.aae011,t.ekf004,t.akb025,t.akb026,t.akb027," +
			"t.ekf005,k.aae044 aae044_1,nvl(k.akb029,'999') akb0291,t.akb028,t.akb030,t.akb031,t.aae013,t.gaa001 " +
			"from Kb01 t,kb01 k where k.aaz107(+)=t.ekf005 ";
	var hql2="select t.aaz107 from Kb01 t where 1=1 ";
			
	querySQLSim=" select ekf004 管理员,akb020 定点机构编码,aae044 定点机构名称,sbp_public.f_Get_Codeview('AKA101', aka101) 等级," +
			" ekf005 主医疗机构编码,(select k.aae044 from kb01 k where k.aaz107(+)=t.ekf005) 主医疗机构名称, " +
    		" t.akb029 排序序号, sbp_public.f_Get_Codeview('AKB023', akb023) 类别,sbp_public.f_Get_Codeview('AKB022', akb022) 定点机构类型," +
    		" sbp_public.f_Get_Codeview('AKB024', akb024) 医院性质,sbp_public.f_Get_Codeview('AAA162', aaa162) 协议状态 , " +
    		" sbp_public.f_Get_Codeview('AAE100', aae100) 状态 ,aae030 开始时间,aae031 结束时间, " +
    		" sbp_public.f_Get_Codeview('AKB025', akb025) 总额预付 ,sbp_public.f_Get_Codeview('AKB026', akb026) 是否盈利 ,akb027 铜牌号," +
    		" akf003 IP地址, ekf010 分配服务器地址, aae004 信息科联系人, aae005 联系方式  ,aae006 地址,aae007 邮政编码 , ake514 床位数 ," +
    		" sbp_public.f_Get_Codeview('AKB028', akb028) 是否可下载, akb030 类号, akb031 尾号,t.gaa001 国家编码, aae013 备注 "+ 
    		" from Kb01 t where 1=1 ";
			
    var sql="";
	var aka101=document.all.aka101.value;
 	if(aka101!=null&&aka101!=""){
 		sql += " and t.aka101 = '" + aka101 + "'";
 	}
	var akb023=document.all.akb023.value;
 	if(akb023!=null&&akb023!=""){
 		sql += " and t.akb023 = '" + akb023 + "'";
 	}
	var akb022=document.all.akb022.value;
 	if(akb022!=null&&akb022!=""){
 		sql += " and t.akb022 = '" + akb022 + "'";
 	}
	var aae100=document.all.aae100.value;
	if(aae100!=null&&aae100!=""){
 		sql +=  " and t.aae100 = '" + aae100 + "' ";
 	} 
	var ekf004=document.all.ekf004.value;
	if(ekf004!=null&&ekf004!=""){
 		sql += " and t.ekf004 = '" + ekf004 + "'";
 	}
	var akb024=document.all.akb024.value;
 	if(akb024!=null&&akb024!=""){
 		sql += " and t.akb024 = '" + akb024 + "'";
 	}
	var akb026=document.all.akb026.value;
 	if(akb026!=null&&akb026!=""){
 		sql += " and t.akb026 = '" + akb026 + "'";
 	}
	var akb025=document.all.akb025.value;
 	if(akb025!=null&&akb025!=""){
 		sql += " and t.akb025 = '" + akb025 + "'";
 	}
 	
	var aae044=document.all.aae044.value;
	var akb020=document.all.akb020.value;
	var ekf005s=document.all.ekf005s.value;
	
	if(ekf005s!=null&&ekf005s!=""){
		if(ekf005s=='1'){//1查询主医疗机构
			sql += " and (t.ekf005 is null or t.ekf005=t.aaz107)"
	 		if(akb020!=null&&akb020!=""){
				sql += " and t.akb020 like '%"+ akb020 +"%'";
	 		}
		 	else if(aae044!=null&&aae044!=""){
		 		sql += " and t.aae044 like '%" + aae044 + "%'";
		 	}
		 	hql += sql;
		 	querySQLSim += sql;
		}
		else if(ekf005s=='2'){//2查询从医疗机构
			hql2 += sql;
	 		if(akb020!=null&&akb020!=""){
				hql2 += " and t.akb020 like '%"+ akb020 +"%'";
	 		}
		 	if(aae044!=null&&aae044!=""){
		 		hql2 += " and t.aae044 like '%" + aae044 + "%'";
		 	}
			hql += sql+" and t.ekf005 in("+hql2+") ";
			querySQLSim += sql+" and t.ekf005 in("+hql2+") ";
		}
	}
	else{
 		if(akb020!=null&&akb020!=""){
			sql += " and t.akb020 like '%"+ akb020 +"%'";
 		}
	 	if(aae044!=null&&aae044!=""){
	 		sql += " and t.aae044 like '%" + aae044 + "%'";
		}
	 	hql += sql;
	 	querySQLSim += sql;
	}
	
 	var params = {};
    	params.querySQL = hql+" order by aka101 desc";
    	params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('grid1', params);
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
		grid1Data[i].data.akb022 = (response.data[i]).akb022;
		grid1Data[i].data.akb024 = (response.data[i]).akb024;
		grid1Data[i].data.aaa162 = (response.data[i]).aaa162;
		grid1Data[i].data.aae004 = (response.data[i]).aae004;
		grid1Data[i].data.aae005 = (response.data[i]).aae005;
		grid1Data[i].data.aae006 = (response.data[i]).aae006;
		grid1Data[i].data.ake514 = (response.data[i]).ake514;
		grid1Data[i].data.akf003 = (response.data[i]).akf003;
		grid1Data[i].data.ekf010 = (response.data[i]).ekf010;
		grid1Data[i].data.aae030 = (response.data[i]).aae030;
		grid1Data[i].data.aae031 = (response.data[i]).aae031;
		grid1Data[i].data.aaa027 = (response.data[i]).aaa027;
		grid1Data[i].data.aae159 = (response.data[i]).aae159;
		grid1Data[i].data.aae007 = (response.data[i]).aae007;
		grid1Data[i].data.akb025 = (response.data[i]).akb025;
		grid1Data[i].data.akb026 = (response.data[i]).akb026;
		grid1Data[i].data.akb027 = (response.data[i]).akb027;
		grid1Data[i].data.akb028 = (response.data[i]).akb028;
	}
	grid1Store.removeAll();
  	grid1Store.add(grid1Data);
}
function doNew(cxobj){
	if(MDParam.param1=='1'){
		cxobj.disable();
		return;
	}
	var obj ={};
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medorgmgmt/MedOrgMgmt_info.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:40");
  	if(rs){
    	findMedOrg();
    }
}

function doDbClick(grid1,rowIndex,event){
	var obj ={};
	if(MDParam.param1=='1'){
	 	obj.cxobj='1' ;
	}
	obj.aaz107 = grid1.store.getAt(rowIndex).get("aaz107");
	obj.akb020 = grid1.store.getAt(rowIndex).get("akb020");
	obj.aae044 = grid1.store.getAt(rowIndex).get("aae044");
	obj.aka101 = grid1.store.getAt(rowIndex).get("aka101");
	obj.aae100 = grid1.store.getAt(rowIndex).get("aae100");
	obj.akb023 = grid1.store.getAt(rowIndex).get("akb023");
	obj.akb022 = grid1.store.getAt(rowIndex).get("akb022");
	obj.akb024 = grid1.store.getAt(rowIndex).get("akb024");
	obj.aaa162 = grid1.store.getAt(rowIndex).get("aaa162");
	obj.ekf004 = grid1.store.getAt(rowIndex).get("ekf004");
	obj.akb025 = grid1.store.getAt(rowIndex).get("akb025");
	obj.akb026 = grid1.store.getAt(rowIndex).get("akb026");
	obj.akb027 = grid1.store.getAt(rowIndex).get("akb027");
	obj.akb028 = grid1.store.getAt(rowIndex).get("akb028");
	if(grid1.store.getAt(rowIndex).get("aae004") == null){
		obj.aae004 = "";
	}else{
		obj.aae004 = grid1.store.getAt(rowIndex).get("aae004");
	}
	if(grid1.store.getAt(rowIndex).get("aae005")==null){
		obj.aae005 = "";
	}else{
		obj.aae005 = grid1.store.getAt(rowIndex).get("aae005");
	}
	if(grid1.store.getAt(rowIndex).get("aae006")==null){
		obj.aae006 = "";
	}else{
		obj.aae006 = grid1.store.getAt(rowIndex).get("aae006");
	}
	if(grid1.store.getAt(rowIndex).get("ake514") == null){
		obj.ake514 = "";
	}else{
		obj.ake514 = grid1.store.getAt(rowIndex).get("ake514");
	}
	if(grid1.store.getAt(rowIndex).get("akf003") == null){
		obj.akf003 = "";
	}else{
		obj.akf003 = grid1.store.getAt(rowIndex).get("akf003");
	}
	
	if(grid1.store.getAt(rowIndex).get("ekf004") == null){
		
		obj.ekf004 = "";
	}else{
		
		obj.ekf004 = grid1.store.getAt(rowIndex).get("ekf004");
	}
	
	if(grid1.store.getAt(rowIndex).get("ekf010") == null){
		obj.ekf010 = "";
	}else{
		obj.ekf010 = grid1.store.getAt(rowIndex).get("ekf010");
	}
	if(grid1.store.getAt(rowIndex).get("aae030") == null){
		obj.aae030 = "";
	}else{
		obj.aae030 = grid1.store.getAt(rowIndex).get("aae030");
	}
	if(grid1.store.getAt(rowIndex).get("aae031") == null){
		obj.aae031 = "";
	}else{
		obj.aae031 = grid1.store.getAt(rowIndex).get("aae031");
	}
	if(grid1.store.getAt(rowIndex).get("aaa027") == null){
		obj.aaa027 = "";	
	}else{
		obj.aaa027 = grid1.store.getAt(rowIndex).get("aaa027");
	}
	if(grid1.store.getAt(rowIndex).get("aae159") == null){
		obj.aae159 = "";
	}else{
		obj.aae159 = grid1.store.getAt(rowIndex).get("aae159");
	}
	if(grid1.store.getAt(rowIndex).get("aae007") == null){
		obj.aae007 = "";
	}else{
		obj.aae007 = grid1.store.getAt(rowIndex).get("aae007");
	}
	if(grid1.store.getAt(rowIndex).get("akb029") == null){
		obj.akb029 = "";
	}else{
		obj.akb029 = grid1.store.getAt(rowIndex).get("akb029");
	}
	if(grid1.store.getAt(rowIndex).get("akb030") == null){
		obj.akb030 = "";
	}else{
		obj.akb030 = grid1.store.getAt(rowIndex).get("akb030");
	}
	if(grid1.store.getAt(rowIndex).get("akb031") == null){
		obj.akb031 = "";
	}else{
		obj.akb031 = grid1.store.getAt(rowIndex).get("akb031");
	}
	if(grid1.store.getAt(rowIndex).get("aae013") == null){
		obj.aae013 = "";
	}else{
		obj.aae013 = grid1.store.getAt(rowIndex).get("aae013");
	}
	if(grid1.store.getAt(rowIndex).get("aaa027") == null){
		obj.aaa027 = "";
	}else{
		obj.aaa027 = grid1.store.getAt(rowIndex).get("aaa027");
	}
	if(grid1.store.getAt(rowIndex).get("ekf005") == null){
		obj.ekf005 = "";
	}else{
		obj.ekf005 = grid1.store.getAt(rowIndex).get("akb0291")+"-"+grid1.store.getAt(rowIndex).get("ekf005");
	}
	if(grid1.store.getAt(rowIndex).get("gaa001") == null){
		obj.gaa001 = "";
	}else{
		obj.gaa001 = grid1.store.getAt(rowIndex).get("gaa001");
	}
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medorgmgmt/MedOrgMgmt_info.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:40");
	if(rs){
    	findMedOrg();
    }
}

function doModify(cxobj){
	if(MDParam.param1=='1'){
		cxobj.disable();
 	 	return;
 	}
	var store = odin.ext.getCmp('grid1').store;
	var checkNum = 0;
	var obj ={};
	var aaz107;
	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	    	aaz107 = rs.get('aaz107');
  	    	obj.aaa027 = rs.get('aaa027');
  	    	obj.akb020 = rs.get('akb020');
  	    	obj.aae044 = rs.get('aae044');
  	    	obj.aka101 = rs.get('aka101');
  	    	obj.akb023 = rs.get('akb023');
  	    	obj.akb022 = rs.get('akb022');
  	    	obj.akb024 = rs.get('akb024');
  	    	obj.aaa162 = rs.get('aaa162');
  	    	obj.aae004 = rs.get('aae004');
  	    	obj.aae005 = rs.get('aae005');
  	    	obj.aae006 = rs.get('aae006');
  	    	obj.ake514 = rs.get('ake514');
  	    	obj.akf003 = rs.get('akf003');
  	    	obj.ekf010 = rs.get('ekf010');
  	    	obj.aae030 = rs.get('aae030');
  	    	obj.aae031 = rs.get('aae031');
  	    	obj.aae159 = rs.get('aae159');
  	    	obj.aae007 = rs.get('aae007');
  	    	obj.akb025 = rs.get('akb025');
  	    	obj.akb026 = rs.get('akb026');
  	    	obj.akb027 = rs.get('akb027');
  	    	obj.akb028 = rs.get('akb028');
  	    	checkNum++;
  	    }
  	}
  	if(checkNum == 1){
  		obj.aaz107 = aaz107;
  		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medorgmgmt/MedOrgMgmt_info.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:40");
		if(rs){
	    	findMedOrg();
	    }  		
  	}else{
  		alert("请确认数据选择或存在数据多选！");
  	}
}

function doStop(cxobj){
	if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	}
	document.all.flag.value="-1";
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
  		odin.getGridJsonData('grid1'); 
  	//	alert(document.all.flag.value);
  		odin.submit(document.MedOrgMgmtForm,doStopSuccess,null);
	}
}

 function doStopSuccess(){
 	alert("操作成功！");
 	findMedOrg();
 }
 function  doOpen(cxobj){
 	   if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	 }
 	document.all.flag.value="1";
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
  		odin.getGridJsonData('grid1'); 
  		odin.submit(document.MedOrgMgmtForm,doStopSuccess,null);
	}	 
 }
  	function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}	

