
var sql ="select au.seno as seno,func.title as functiontitle,func.functionid as functionid,ul.digest as digest,su.operatorname as aae011,ul.aae036 as aae036,au.auflag as auflag,ul.opseno as opseno,func.reauflag as reauflag " 
		+"from operationaudit au,sbds_userlog ul,sysfunction func,sysuser su "
		+"where	func.reauflag='1' and au.opseno = ul.opseno and ul.functionid = func.functionid and ul.aae011=su.username and ul.eae024='0' and au.auflag = '1' and (au.reauflag = '0' or au.reauflag is null)";
    
var querySQLSim_temp = "select au.seno 业务流水号,func.title 业务名称,ul.digest 摘要信息,su.operatorname 经办人,ul.aae036 经办日期 " 
				+"from operationaudit au,sbds_userlog ul,sysfunction func,sysuser su "
				+"where	func.reauflag='1' and au.opseno = ul.opseno and ul.functionid = func.functionid and ul.aae011=su.username and ul.eae024='0' and au.auflag = '1' and (au.reauflag = '0' or au.reauflag is null)";
    
var fileNameSim = "业务复核";
var sheetNameSim = "业务复核";
var querySQLSim = "select au.seno 业务流水号,func.title 业务名称,ul.digest 摘要信息,su.operatorname 经办人,ul.aae036 经办日期 " 
				+"from operationaudit au,sbds_userlog ul,sysfunction func,sysuser su "
				+"where	func.reauflag='1' and au.opseno = ul.opseno and ul.functionid = func.functionid and ul.aae011=su.username and ul.eae024='0' and au.auflag = '1' and (au.reauflag = '0' or au.reauflag is null)";
     				   
function doGetAuditGridData(where){
	
	querySQLSim = querySQLSim_temp;
   
    if(MDParam.param1){   	
		sql+=" and ul.functionid='"+MDParam.param1+"' ";
		querySQLSim+=" and ul.functionid='"+MDParam.param1+"' ";
	}
	
	if(where==null || where==""){
		var querySQL=sql;
	}else{
		var querySQL=sql+where;
	}
	
	querySQL += " order by ul.opseno ";
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('auditGrid', params);
    
    
    if(where==null || where==""){
		querySQLSim +=" order by ul.opseno ";
	}else{
		querySQLSim += (where+" order by ul.opseno ");
	}
}

function doFormatBirthDay(value, params, record, rowIndex, colIndex, ds){
    return value.substring(0,16);
}
function initLookInfo(value, params, record, rowIndex, colIndex, ds){
    return "<font color=red><a href='javascript:void(0);' onclick='doOpenMoreInfoTab("+value+")' >详细信息</a></font>";
}
function doOpenMoreInfoTab(opseno){
	var src=contextPath+"/common/auditAction.do?method=getOriSource&opseno="+opseno;
	var tabs=top.main.tabs;
	var aid="businessOldPage";
	var atitle="业务原始界面";
	var tab=tabs.getItem(aid);        
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);  
}
function renderDigest(value, params, record, rowIndex, colIndex, ds){
    return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
}
function renderOpseno(value){
	return "<font color=red><b>"+value+"</b></font>";
}
function doRowDClick(grid, rowIndex, colIndex, event){
	
	//var benefitListStore=Ext.getCmp("auditGrid").store;
	//var opseno = benefitListStore.getAt(rowIndex).get('opseno');
	var opseno = grid.store.getAt(rowIndex).get('opseno');
	doOpenMoreInfoTab(opseno);
}
function renderAuflag(value, params, record, rowIndex, colIndex, ds){
    if(value==1){
		return "<font color=red><b>通过</b></font>";
	}else{
		return "<font color=red><b>不通过</b></font>";
	}
}
/**
 * 审核操作
 */
function doAudit(){
	var store = odin.ext.getCmp('auditGrid').store;
	if(store.getCount()>0){
		var params = new Array();
		var index = 0;
		for(i=0;i<store.data.length;i++){  
			var check = store.data.itemAt(i).get('check');
			if(check){
				var opseno = store.data.itemAt(i).get('opseno');
				var auditBean = {};
				auditBean.opseno = opseno;
				params[index] = auditBean;
				index++;
			}
		}
		if (index == 0) {
			alert('请选择要审核的项！');
			return false;
		}
		
		document.all.auditObjs.value = odin.ext.encode(params);
		
		odin.submit(reAuditForm,doAuditSucc,doAuditFail);
		
	}else{
		alert('请选择要复核的项！');
	}
}	
	
function doAuditSucc(response){
	doGetAuditGridData();
	alert("复核成功！");
}

function doAuditFail(response){
	alert("复核失败！");
	odin.reset();
}

function simpleQueryByDate(){
	
	var where="";
	var querydate=document.all.querydate.value;
	if(querydate!=""){
		where=where+" and ul.aae036>=to_date('"+querydate+"','yyyy-mm-dd') and ul.aae036<to_date('"+querydate+"','yyyy-mm-dd')+1";
	}
	doGetAuditGridData(where);
}

function expPersonInfo(){
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
}







