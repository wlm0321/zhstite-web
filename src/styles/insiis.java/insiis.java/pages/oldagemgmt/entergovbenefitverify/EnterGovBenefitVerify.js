
	var rowNum = null;
	
	var sql = "select 'false' as check1,'false' as check2,au.seno as seno,func.title as functiontitle,func.functionid as functionid,ul.digest as digest,"
    		     +" su.operatorname as aae011,ul.aae036 as aae036,ul.opseno as opseno,"
    		     +" ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135" 
    			 +" from operationaudit au,sbds_userlog ul,sysfunction func,sysuser su,Ic11 ic11,Ac01 ac01"
    			 +" where au.opseno = ul.opseno and ul.functionid = func.functionid and ul.aae011=su.username and ic11.aaz002=au.seno and ic11.aae100='0' and ic11.aac001=ac01.aac001";    
	
	function doGetAuditGridData(where){
		
		if(MDParam.param1 == "RTTRMT_CALC_SYZRQY"){	
			sql+=" and ic11.aae140='10' ";
		}
		if(MDParam.param1 == "RTTRMT_CALC_SYZRSY"){
			sql+=" and ic11.aae140='11' ";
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
    	//odin.alert(params.querySQL);
    	odin.loadPageGridWithQueryParams('auditGrid', params);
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
	
	function check1Oncheck(rowIndex,colIndex,dataIndex,gridName){
		var check1=Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("check1");
		var check2=Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("check2");
		if(check1 && check2){
			Ext.getCmp(gridName).store.data.itemAt(rowIndex).set("check2",false);	
		}
		
		if(check1){
			if(rowNum!=null && rowNum != rowIndex){
				Ext.getCmp(gridName).store.data.itemAt(rowNum).set("check1",false);	
				Ext.getCmp(gridName).store.data.itemAt(rowNum).set("check2",false);	
			}
			document.all.aac001.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("aac001");
			document.all.aac003.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("aac003");
			document.all.eac001.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("eac001");
			document.all.aae135.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("aae135");
			document.all.aae140.value = '10';
			document.all.aae140s.value = '企业养老';
			rowNum = rowIndex;
		}else{
			document.all.aac001.value = '';
		}
	}
	
	function check2Oncheck(rowIndex,colIndex,dataIndex,gridName){
		var check1=Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("check1");
		var check2=Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("check2");
		if(check1 && check2){
			Ext.getCmp(gridName).store.data.itemAt(rowIndex).set("check1",false);	
		}
		
		if(check2){
			if(rowNum!=null && rowNum != rowIndex){
				Ext.getCmp(gridName).store.data.itemAt(rowNum).set("check1",false);	
				Ext.getCmp(gridName).store.data.itemAt(rowNum).set("check2",false);	
			}
			document.all.aac001.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("aac001");
			document.all.aac003.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("aac003");
			document.all.eac001.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("eac001");
			document.all.aae135.value = Ext.getCmp(gridName).store.data.itemAt(rowIndex).get("aae135");
			document.all.aae140.value = '11';
			document.all.aae140s.value = '事业养老';
			rowNum = rowIndex;
		}else{
			document.all.aac001.value = '';
		}
		
	}
	
	function expExcelData(){
		expExcel("auditGrid");
	} 
	
	function checkEnterbenefitConfirm(response){
		var aac001=response.aac001; 
		document.all.aac001.value=aac001;
		canEnjoyVerifyBenefit(aac001,canEnjoyVerifyBenefitSuccess,doFail);
	} 	
	
	function canEnjoyVerifyBenefitSuccess(response){ 
   		document.all.aac001.value=response.data.aac001;
   		var params = document.all.params.value;
   		var aae140 = response.data.aae140;
   		if(params=="RTTRMT_CALC_SYZRSY" && aae140=="10"){
   			alert("请到企业养老待遇管理模块中做审核");
			odin.reset();
   		}
   		if(params=="RTTRMT_CALC_SYZRQY" && aae140=="11"){
   			alert("请到事业养老待遇管理模块中做审核");
			odin.reset();
   		}
	}

	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function save(){
		var aac001=document.all.aac001.value;
		if(!document.all.aac001.value){
			odin.alert("请选择要审核的项！");
			return;
		}
		//alert(document.all.aac001.value+" ; "+document.all.aac003.value+" ; "+document.all.eac001.value+" ; "+document.all.aae135.value+" ; "+document.all.aae140.value);
 		odin.submit(document.enterGovBenefitVerifyForm,doSuccess,null);
	}
	
	function doSuccess(response){
		aaz002 = response.data;
		odin.alert("退休待遇审核成功！",other);
	}
	
	function other(){
		odin.reset();
	}
	
	function refresh(){ 
		odin.reset();
		return;
	}
	
	
	function query(){}
	function clear(){}
	function compute(){}

