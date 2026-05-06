 /*
 获取个人历史缴费明细
 */
 
var fileNameSim = "历史发放月汇总明细";
var sheetNameSim = "历史发放月汇总明细";
var querySQLSim = "";

function retrieveMonthInfo(aac001,param1){
	var check=document.all.aac001.value;
	if(check==null || check==""){
		document.all.aac001.value=aac001;
	}
	var aac001=document.all.aac001.value;
	var bgAae002=document.all.bgAae002.value;
	var edAae002=document.all.edAae002.value;
	if(bgAae002!==null && bgAae002!="" && edAae002!=null && edAae002!=""){
		if(bgAae002>edAae002){
			odin.alert("开始年月大于结束年月");
			return;
		}
	}	
	
	querySQLSim = "select t.aae002 业务期,t.eac046 支付总额,t.eac063 其中补发金额,t.eic013 个人帐户支付额,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE145' and aa10.aaa102=t.aae145) 支付方式," 
			+"(select aa10.aaa103 from v_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=t.aae008) 发放银行," 
			+"t.aae010 银行帐号,t.eaz049 开户银行名称,t.aae009 银行账户名称 from acd8 t";
	if((bgAae002==null || bgAae002=="") && (edAae002==null || edAae002=="")){
		querySQLSim  +=" where t.aac001="+aac001+" and t.eae003 in('10','11','13','16') and t.aae145='11' order by t.aae002 desc";
	}
	if(bgAae002!==null && bgAae002!="" && edAae002!=null && edAae002!=""){
		querySQLSim  +=" where t.aac001="+aac001+" and t.eae003 in('10','11','13','16') and t.aae145='11' and (t.aae002 between "+bgAae002+" and "+edAae002+") order by t.aae002 desc";
	}
	if(bgAae002!==null && bgAae002!="" && (edAae002==null || edAae002=="")){
		querySQLSim  +=" where t.aac001="+aac001+" and t.eae003 in('10','11','13','16') and t.aae145='11' and (t.aae002 >="+bgAae002+") order by t.aae002 desc";
	}
	if(edAae002!==null && edAae002!="" && (bgAae002==null || bgAae002=="")){
		querySQLSim  +=" where t.aac001="+aac001+" and t.eae003 in('10','11','13','16') and t.aae145='11' and (t.aae002 <="+edAae002+") order by t.aae002 desc";
	}
	
	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010,"
			+" c.aab001,d.aab004,to_char(a.aic162,'yyyyMMdd') aic162,b.eae007,"
			+" decode(nvl((a.eic022),0),0,'',decode(sign(mod((a.eic022),12)-9),1,floor((a.eic022)/12)||'.'||mod((a.eic022),12),floor((a.eic022)/12)||'.0'||mod((a.eic022),12))) eic022,a.eac115"
			+" from ac82 t,ic10 a,ac60 b,ab01 c,ae10 d " 
			+" where t.aac001="+aac001+" and t.aac001=a.aac001 and t.aac001=b.aac001 and t.eae003 in ('10','13','16','11') and a.aae140=b.eae003 and c.aaz001=b.aaz001 and d.aaz001=c.aaz001 order by t.aae002 ,eac046 asc";				
	
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('gridItem', param1);	
	retriveMonthPayInfo1(aac001,bgAae002,edAae002,param1,MonthPayInfoSucc,MonthPayInfoFail);
	
	//odin.loadPageGridWithQueryParams("gridItem",{aac001:aac001,bgAae002:bgAae002,edAae002:edAae002});
//odin.loadPageGridWithQueryParams("gridItem",{aac001:aac001});
}

function MonthPayInfoSucc(response){
	var benefitListStore=Ext.getCmp("gridItem").store;
    var rs=new Array(response.data.length);
  	for(i=0;i<response.data.length;i++){
  		//alert(response.data.eaz047);
    	rs[i] = new Ext.data.Record(response.data[i]);
    	rs[i].hz='';
    }
	benefitListStore.removeAll();
  	benefitListStore.add(rs);
}

function MonthPayInfoFail(response){
	odin.showErrorMessage(response);
}



/*
function retriveMonthPayInfoSucc(response){

			var MonthPayLst=response.data;
			var gridItemStore=Ext.getCmp("gridItem").store;
			var itemData = new Array(MonthPayLst.length);		
	    	for(var i=0;i<MonthPayLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.eaz047 = MonthPayLst[i].eaz047;
				itemData[i].data.aae002 = MonthPayLst[i].aae002;
				itemData[i].data.eac046 = MonthPayLst[i].eac046;
				itemData[i].data.eac063 = MonthPayLst[i].eac063;
				itemData[i].data.eic013 = MonthPayLst[i].eic013;
				itemData[i].data.aae145 = MonthPayLst[i].aae145;
				itemData[i].data.aae008 = MonthPayLst[i].aae008;
				itemData[i].data.aae010 = MonthPayLst[i].aae010;
				itemData[i].data.eaz049 = MonthPayLst[i].eaz049;
				itemData[i].data.aae009 = MonthPayLst[i].aae009;
				itemData[i].data.eac014 = MonthPayLst[i].eac014;
				itemData[i].data.eac015 = MonthPayLst[i].eac015;
				itemData[i].data.eac016 = MonthPayLst[i].eac016;
				itemData[i].data.aae013 = MonthPayLst[i].aae013;
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
			
}*/
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	var eaz070=ds.itemAt(rowIndex).get("eaz070");
	var aac001=document.all.aac001.value;
	
	window.showModalDialog("HistoryPayInfo.jsp?eaz047="+eaz070+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     

}

function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

//function retrieveMonthByAae002Info(aac001){
//	var bgAae002=document.all.bgAae002.value;
//	var edAae002=document.all.edAae002.value;
//	if(bgAae002!==null && bgAae002!="" && edAae002!=null && edAae002!=""){
//		if(bgAae002>edAae002){
//			odin.alert("开始年月大于结束年月");
//			return;
//		}
//	}
//	odin.loadPageGridWithQueryParams("gridItem",{aac001:aac001,bgAae002:bgAae002,edAae002:edAae002});
//
//}

function expPersonInfo(){
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
}

function defaultSumRender(v, params, data){
	return odin.round(v,2);
}

