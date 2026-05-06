
function loadPage(treenode, url){
	document.all.functionid.value = treenode.id;
};
	


var sql ="select 'false' as pass,'false' as fail,au.seno as seno,au.opseno as opseno_src,func.title as functiontitle,func.functionid as functionid,ul.digest as digest,su.operatorname as aae011,ul.aae036 as aae036,au.auflag as auflag,ul.opseno as opseno,func.reauflag as reauflag " 
		+"from operationaudit au,sbds_userlog ul,sysfunction func,sysuser su "
		+"where	(au.auopseno = ul.opseno or au.opseno = ul.opseno) and ul.functionid = func.functionid and ul.aae011=su.username and ul.eae024='0' and (au.reauflag = '0' or au.reauflag is null)";
    
var querySQLSim_temp = "select au.seno 业务流水号,func.title 业务名称,ul.digest 摘要信息,su.operatorname 经办人,ul.aae036 经办日期 " 
				+"from operationaudit au,sbds_userlog ul,sysfunction func,sysuser su "
				+"where	 (au.auopseno = ul.opseno or au.opseno = ul.opseno) and ul.functionid = func.functionid and ul.aae011=su.username and ul.eae024='0' and (au.reauflag = '0' or au.reauflag is null)";
    
var fileNameSim = "业务复核";
var sheetNameSim = "业务复核";
var querySQLSim = "select au.seno 业务流水号,func.title 业务名称,ul.digest 摘要信息,su.operatorname 经办人,ul.aae036 经办日期 " 
				+"from operationaudit au,sbds_userlog ul,sysfunction func,sysuser su "
				+"where	(au.auopseno = ul.opseno or au.opseno = ul.opseno) and ul.functionid = func.functionid and ul.aae011=su.username and ul.eae024='0' and (au.reauflag = '0' or au.reauflag is null)";

   function query(){
   	 doGetAuditGridData();
   }
     				   
function doGetAuditGridData(){
	
	var aae002 ;
	var uptype = MDParam.param2;	//征缴“0”，支付“1”
	if(uptype=="1"){
		aae002 = SysParam.pyym;
	}else{
		aae002 = SysParam.opym;
	}
	var sql_where = "";
	
	var functionid = document.all.functionid.value;
	if(functionid != null && functionid != ""){

		sql_where = sql_where + " and ul.functionid='"+functionid+"'";
	}else{
		var aaa116 = MDParam.param1;

		sql_where = sql_where + " and ul.functionid in (select functionid from ea08 where aaa116='"+aaa116+"')";

	}
	var aae011 = document.all.aae011.value;
	if(aae011 != null && aae011 != ""){
		sql_where = sql_where + " and ul.aae011='"+aae011+"'";
	}
	
	var begin =  document.all.begin.value;
	if(begin != null && begin != ""){
		sql_where = sql_where + " and to_char(ul.aae036,'yyyymmdd')>='"+begin+"'";
	}
	var end =  document.all.end.value;
	if(end != null && end != ""){
		sql_where = sql_where + " and to_char(ul.aae036,'yyyymmdd')<='"+end+"'";
	}
	if((begin == null || begin == "") && (end == null || end == "")){
		sql_where = sql_where + " and ul.aae002="+aae002;
	}
	var bili =  document.all.bili.value;
	if(bili != null && bili != ""){
		sql_where = sql_where + " and mod(rownum,100)<="+bili+"";
	}
	querySQLSim = querySQLSim_temp;
   
    
	
	if(sql_where==null || sql_where==""){
		var querySQL=sql;
	}else{
		var querySQL=sql+sql_where;
	}
	
	//querySQL += " order by ul.opseno ";
	//odin.alert(querySQL);
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('auditGrid', params);
    
    
    if(sql_where==null || sql_where==""){
		querySQLSim +=" order by ul.opseno ";
	}else{
		querySQLSim += (sql_where+" order by ul.opseno ");
	}
}
   

function doRowDClick(grid, rowIndex, colIndex, event){
	var opseno = grid.store.getAt(rowIndex).get('opseno');
	var opseno_src = grid.store.getAt(rowIndex).get('opseno_src');
	var src=contextPath+"/common/auditAction.do?method=getOriSource&opseno="+opseno_src;
	var tabs=top.main.tabs;
	var aid="businessOldPage";
	var atitle="业务原始界面";
	var tab=tabs.getItem(aid);        
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);  
}	
    
   function save(){
   	  var params = new Array();
   	  var griddata = odin.ext.getCmp('auditGrid').store.data;
   	  var index = 0;
		for(var i = 0; i < griddata.length; i++){
			if(griddata.itemAt(i).get('pass')==true  || griddata.itemAt(i).get('fail')==true   ){
				var auditBean = {};
				auditBean.opseno_src = griddata.itemAt(i).get('opseno_src');
				if(griddata.itemAt(i).get('pass')== true){
					auditBean.reauflag = "1" ;	//审核通过
				}else{
					auditBean.reauflag = "2" ;	//审核不通过
				}
				params[index] = auditBean;
				index++;
			}
		}
	  var gridJsonStr = odin.ext.encode(params);
      document.all.auditList.value = gridJsonStr;
      alert(document.all.auditList.value);
      odin.submit(reauditoldform,saveSucc,saveFail);  
   }
   function saveSucc(){
    	alert("保存成功！");
  		odin.reset();
    }
    
    function saveFail(response){
    	odin.showErrorMessage(response);
    }
       

   

