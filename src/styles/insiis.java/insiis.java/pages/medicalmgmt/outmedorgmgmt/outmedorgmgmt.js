
var fileNameSim = "异地医院导出";
var sheetNameSim ="异地医院导出";
var querySQLSim = "";

function findMedOrg(){
	var momdto = {};
	odin.ext.getCmp('grid1').store.removeAll();
	momdto.akb020 = document.all.akb020.value;
	momdto.aae044 = document.all.aae044.value;
	momdto.aka101 = document.all.aka101.value;
	momdto.akb023 = document.all.akb023.value;
	momdto.akb022 = document.all.akb022.value;
	momdto.aae100 = document.all.aae100.value;
    momdto.aaa027 = document.all.aaa170.value;
//	query(momdto,findMedOrgSuccess,null);
    var sql="";var sql1="";var sql2="";var sql3="";var sql4="";var sql5="";
	var hql="select t.aaz107 aaz107,t.akb020 akb020,t.aae044 aae044,t.aka101 aka101," +
			" t.akb023 akb023,t.akb022 akb022,t.aaa162 aaa162,t.aae004 aae004,t.aae005 aae005," +
			" t.aae006 aae006,t.ake514 ake514,aka020,aka021,t.akf003 akf003,t.ekf010 ekf010," +
			" t.aae030 aae030,t.aae031 aae031 ,t.aae159 aae159," +
			" (select aaa103 from aa10 where aaa100='EAE056' and aaa102=t.aaa027) aaa0271," +
			" aaa027,t.aae007 aae007,aae100,t.aae011 from Kb01 t where 1=1";
 	if(momdto.akb020!=null&&momdto.akb020!=""){
 		sql1 = " and t.akb020 like '%" + momdto.akb020 + "%'";
 	} 
 	if(momdto.aae044!=null&&momdto.aae044!=""){
 		sql2 = " and t.aae044 like '%" + momdto.aae044 + "%'";
 	} 
 	if(momdto.aka101!=null&&momdto.aka101!=""){
 		sql3 = " and t.aka101 = '" + momdto.aka101 + "'";
 	} 
 	if(momdto.akb023!=null&&momdto.akb023!=""){
 		sql4 = " and t.akb023 = '" + momdto.akb023 + "'";
 	} 
  	if(momdto.akb022!=null&&momdto.akb022!=""){
  		sql5 = " and t.akb022 = '" + momdto.akb022 + "'";
    } 
    else{
    	if(MDParam.param1!='1'){
    		sql5 = " and t.akb022 not in('1','5','6','9','10') ";
    	}
    }
  	if(momdto.aaa027!=null&&momdto.aaa027!=""){
  		sql5 =sql5+ " and t.aaa027 = '" + momdto.aaa027 + "'";
  	}  
 	if(momdto.aae100!=null&&momdto.aae100!=""){
 		sql5 =sql5+  " and t.aae100 = '" + momdto.aae100 + "'";
 	} 
 	sql = hql + sql1 + sql2 + sql3 + sql4 + sql5;
 //	document.all.akb020.value=sql;
 	var params = {};
    params.querySQL = sql+ " order by  t.aka101 desc";
    params.sqlType = "SQL";
    
     querySQLSim=" select akb020 定点机构编码,aae044 定点机构名称 , sbp_public.f_Get_Codeview('AKA101', aka101) 等级, sbp_public.f_Get_Codeview('AKB023', akb023) 类别 ,sbp_public.f_Get_Codeview('AAE100', aae100)状态, " +
    		" aaa027 统筹区,aka020  拼音 ,aka021 五笔, aae005 联系方式  ,aae006 地址,aae007 邮编    "
 + "from Kb01 t where 1=1    and akb022    in ('3','4','5','6' ) "  + sql1 + sql2 + sql3 + sql4 + sql5;
               // document.all.aae044.value=querySQLSim;
    odin.loadPageGridWithQueryParams('grid1', params);
    
}
function findMedOrgSuccess(response){
	alert("222");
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
 	obj.aaz107 = 0;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/MedOrgMgmt_info.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:25"); 
	//var rs=window.showModalDialog("OpenoutmedorgmgmtAction.do",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:25");
//	var rs=window.showModalDialog("OpenMedOrgMgmt_infoAction.do",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:34");	
    if(rs){
    	findMedOrg();
    }
}

function doDbClick(grid,rowIndex,event){
	dto={};
	dto.aae044="~";
	dto.aaz107="~";
	dto.akb022="~";
	var ds=grid.store.data;
	for(var j=0;j<ds.length;j++){
 		if(ds.itemAt(j).get("check")){
		 	dto.aae044=dto.aae044+"~"+ds.itemAt(j).get("aae044");
			dto.aaz107=dto.aaz107+"~"+ds.itemAt(j).get("aaz107");
			dto.akb022=dto.akb022+"~"+ds.itemAt(j).get("akb022");
		}
	}
	window.returnValue=dto;
	window.close();
}


	 function   doModify1(){ 
	 	var grid=Ext.getCmp('grid1');
	var  akb022_temp = grid.getSelectionModel().getSelections()[0].data.akb022;
	 	if(akb022_temp == 5 || akb022_temp ==6){
	 		alert("异地医院无修改权限，请联系管理员");
	 		return false;
	 	}else{
	
	 if(grid.getSelectionModel().getSelections().length==0){
	 	alert("请先选择要修改的记录");
	 	return;
	 };
 	var record=grid.getSelectionModel().getSelections()[0] ;
 	  data=  record.data;
	var obj ={};
	//	 alert(obj. cxobj);
		 if(MDParam.param1=='1'){
	 	obj. cxobj='1' ;
	 	 
	 }
	obj.aaz107 = data.aaz107 ;
	obj.akb020 = data.akb020 ;
	obj.aka020 = data.aka020 ;
	obj.aka021 = data.aka021 ;
	obj.aae100 = data.aae100 ;
	obj.aaa027 = data.aaa027 ;
	obj.aae044 = data.aae044 ;
	obj.aka101 = data.aka101 ;
	obj.akb023 = data.akb023 ;
	obj.akb022 = data.akb022 ;
	obj.aaa162 = data.aaa162 ;
	if(data.aae004  == null){
		obj.aae004 = "";
	}else{
		obj.aae004 = data.aae004 ;
	}
	if(data.aae005 ==null){
		obj.aae005 = "";
	}else{
		obj.aae005 = data.aae005 ;
	}
	if(data.aae006 ==null){
		obj.aae006 = "";
	}else{
		obj.aae006 = data.aae006 ;
	}
	if(data.ake514  == null){
		obj.ake514 = "";
	}else{
		obj.ake514 = data.ake514 ;
	}
	if(data.akf003  == null){
		obj.akf003 = "";
	}else{
		obj.akf003 = data.akf003 ;
	}
	if(data.ekf010  == null){
		obj.ekf010 = "";
	}else{
		obj.ekf010 = data.ekf010 ;
	}
	if(data.aae030  == null){
		obj.aae030 = "";
	}else{
		obj.aae030 = data.aae030 ;
	}
	if(data.aae031  == null){
		obj.aae031 = "";
	}else{
		obj.aae031 = data.aae031 ;
	}
	if(data.aaa027  == null){
		obj.aaa027 = "";	
	}else{
		obj.aaa027 = data.aaa027 ;
	}
	if(data.aae159  == null){
		obj.aae159 = "";
	}else{
		obj.aae159 = data.aae159 ;
	}
	if(data.aae007  == null){
		obj.aae007 = "";
	}else{
		obj.aae007 = data.aae007 ;
	}
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/MedOrgMgmt_info.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:25");
if(rs){
    	findMedOrg();
    }
}
}
function doModify(){
	var store = odin.ext.getCmp('grid1').store;
	var checkNum = 0;

 
	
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
  	    	checkNum++;
  	    }
  	}
  	if(checkNum == 1){
  		obj.aaz107 = aaz107;
  		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/MedOrgMgmt_info.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:25");
	if(rs){
	    	findMedOrg();
	    }  		
  	}else{
  		alert("请确认数据选择或存在数据多选！");
  	}
}

function doStop(){

	
	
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

 function doStopSuccess(){
 	alert("停用保存成功！");
 	findMedOrg();
 }
    function eae055Change(){
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('aaa170','EAE056',null,filter);
		odin.setSelectValue("aaa170","");
	}
	
function doStop(cxobj){
		  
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
  		odin.submit(document.OutMedOrgMgmtForm,doStopSuccess,null);
	}	
}
	
	 function doStopSuccess(){
 	alert("停用保存成功！");
 	findMedOrg();
 }
	
	  	function expPersonInfo(){
 
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}

