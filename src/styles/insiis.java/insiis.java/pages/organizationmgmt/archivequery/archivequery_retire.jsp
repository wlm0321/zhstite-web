<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<script type="text/javascript" src="getAllPersonTotalInfoStub.js"></script>
</head>
<body>
<odin:base>
	<table width="100%">
		<tr>
			<odin:select property="aae140" label="险种信息" codeType="AAE140" width="110"></odin:select>
			<odin:select property="ezd001" label="特殊标志" codeType="EZD001" width="110"></odin:select>
			<odin:select property="aac008" label="人员参保状态" codeType="AAC008" width="110"></odin:select>
			<odin:select property="aac031" label="人员缴费状态" codeType="AAC031" value="1" width="110"></odin:select>
			<td><odin:button handler="searchPerInfo" text="查询"></odin:button></td>
		</tr>
		<tr>
			<odin:textEdit property="allperson" label="总人数" readonly="true" width="110"/>
			<odin:textEdit property="allaic020" label="总基数" readonly="true" width="110"/>
		</tr>
			<odin:textEdit property="townperson" label="城镇人数" readonly="true" width="110"/>
			<odin:textEdit property="countryperson" label="农村人数" readonly="true" width="110"/>
			<odin:textEdit property="otherperson" label="其他人数" readonly="true" width="110"/>
		<tr>
		</tr>
	</table>

<odin:toolBar property="ToolBar">
	  <odin:separator />
	  <odin:buttonForToolBar text="全部人员导出" handler="excelOrgEmployee" isLast="true" /> 
	</odin:toolBar>    
    <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
    <odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
    <odin:gridSelectColJs name="aac031" codeType="AAC031"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac009" codeType="AAC009"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
    <odin:editgrid property="queryList" title="退休人员信息" width="780" height="550" autoFill="false" bbarId="pagetoolbar"
					forceNoScroll="false" pageSize="50" url="/common/pageQueryAction.do?method=query" sm="row"
					counting="true" groupCol="aae140" grouping="true" topBarId="ToolBar">
	   <odin:gridJsonDataModel>
	        <odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac007" />
			<odin:gridDataCol name="aac033" />
			<odin:gridDataCol name="aab050" />
			<odin:gridDataCol name="aac008" />
			<odin:gridDataCol name="aac031" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="eac070" />
			<odin:gridDataCol name="aac009" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="社保编号" width="80" dataIndex="eac001"
				edited="false" renderer="changeToRetire"/>
			<odin:gridColumn header="姓名" width="80" dataIndex="aac003"
				edited="false" />
			<odin:gridColumn header="险种类型" width="80" dataIndex="aae140"
				edited="false" editor="select"/>
			<odin:gridColumn header="特殊标志" width="60" dataIndex="ezd001"
				edited="false" editor="select"/>
			<odin:gridColumn header="人员ID" width="100" dataIndex="aac001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135" 
				edited="false" hidden="true"/>
			<odin:gridColumn header="缴费状态" width="80" dataIndex="aac031"
				edited="false" editor="select"/>	
			<odin:gridColumn header="缴费基数" width="60" dataIndex="aic020"
				edited="false"/>
			<odin:gridColumn header="待遇享受状态" width="80" dataIndex="eac070"
				edited="false" editor="select"/>	
			<odin:gridColumn header="参保状态" width="80" dataIndex="aac008"
				edited="false" editor="select"/>
			<odin:gridColumn header="参加工作时间" width="80" dataIndex="aac007"
				edited="false"/>
			<odin:gridColumn header="首次参保时间" width="80" dataIndex="aac033"
				edited="false"/>
			<odin:gridColumn header="参保时间" width="80" dataIndex="aab050"
				edited="false"/>
			<odin:gridColumn header="开始时间" width="80" dataIndex="aae030"
				edited="false"/>	
			<odin:gridColumn header="户口性质" width="80" dataIndex="aac009" 
				edited="false" editor="select" isLast="true"/>		
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
</odin:base>
<odin:hidden property="aaz001" value='<%= request.getParameter("aaz001")%>'/>
<script>
	Ext.onReady(function(){
	  	var aaz001='<%= request.getParameter("aaz001")%>';
	  	document.all.aaz001.value=aaz001;
		//searchPerInfo();
	});
	function searchPerInfo()
	{
		var aaz001 = document.all.aaz001.value;
	    var aae140 = document.all.aae140.value;
	    var ezd001 = document.all.ezd001.value;
		var aac008 = document.all.aac008.value;
		var aac031 = document.all.aac031.value;
		getAllPersonTotalInfo('AC20AC25',aae140,aaz001,ezd001,aac031,'1',aac008,getAllPersonTotalInfoSucc,null);	
  		
	    var querySQL="select  a.aac001,a.aic020,c.eac070,a.aae140,b.aac003,b.eac001,b.aae135,b.aac009,b.aac007,c.aab050,c.aac008,a.aac031,c.aae030,a.ezd001 "+ 
	    				" from ac20ac25 a,ac01 b,ac02 c " +
						" where a.aac001=b.aac001 and a.aaz159=c.aaz159  and a.aaz001="+aaz001+" and c.eac070 not in ('1','0')"
	  	if(aae140!=null&&aae140!=''){
		 	querySQL+=" and a.aae140='"+aae140+"'";
		}
	  	if(ezd001!=null&&ezd001!=''){
		 	querySQL+=" and a.ezd001='"+ezd001+"'";
		}
		if(aac008!=null&&aac008!=''){
			querySQL+=" and c.aac008='"+aac008+"'";
		}
	  	if(aac031!=null&&aac031!=''){
		 	querySQL+=" and a.aac031='"+aac031+"'";
		}
		querySQL+=" order by a.aae140 asc"
		//alert(querySQL);
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"}); 
	}
	function getAllPersonTotalInfoSucc(response){
		document.all.allperson.value=response.data.allperson;
  		document.all.allaic020.value=response.data.allaic020;
  		document.all.townperson.value=response.data.townperson;
  		document.all.countryperson.value=response.data.countryperson;
	}
     
	//////////////////变动信息超连接//////////////////////////
	function changeToRetire(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
       var aae140=record.data.aae140;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow3("+aac001+","+aae140+");'>"+value+"</a>";
	   }   
	}
	///////////////////打开养老人员综合查询////////////////////////////// 
	function openWindow3(aac001,aae140){
    	if(aae140 == "11"){
    		parent.odin.loadPageInTab("3015adb2dd32479b2fb931fe1af105ea","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_GOV&aac001="+aac001+"",true,"");
    	}else{
    		parent.odin.loadPageInTab("4028c97d16c1948e0116c20bacc00002","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_CORP&aac001="+aac001+"",true,"");
    	}
	}
	 function billPrintAllData(){
	 	var aaz001=document.all.aaz001.value;
	 	odin.billPrint("YW01030024","","aaz001 "+aaz001,true);	
	 }	
	 ////导出单位退休人员
	 
	var fileNameSim = "单位退休人员导出";
	var sheetNameSim ="单位退休人员导出";
	var querySQLSim = "";
     function excelOrgEmployee()
     {
     	var aaz001=document.all.aaz001.value;
     	if(aaz001!=null&&aaz001!='')
     	{
		    var aae140 = document.all.aae140.value;
		    var ezd001 = document.all.ezd001.value;
		    var aac008 = document.all.aac008.value;
		    querySQLSim="select b.aac003 "+'"人员姓名",'+"b.eac001 "+'"社保编码",'+"b.aae135 "+'"身份证",'+
	     				"c.aac033 "+'"首次参保年月",'+"b.aac007 "+'"参加工作日期",'+"a.aae030 "+'"本次参保日期",'+
	     				"SBP_Public.f_Get_CodeView('AAE140',c.aae140) "+'"险种类型",'+
	     				"SBP_Public.f_Get_CodeView('EZD001',a.ezd001) "+'"特殊标志",'+
	     				"SBP_Public.f_Get_CodeView('AAC008',c.aac008) "+'"参保状态",'+
	     				"SBP_Public.f_Get_CodeView('AAC031',a.aac031) "+'"征缴状态",'+
  						"a.aic020 "+'"缴费基数",'+"decode(a2.aaz289,'5001','城镇','5002','农村','无') "+'"失业缴费标准" '+
		    			" from ac20ac25 a,ac01 b,ac02 c,ac20ac25 a2 " +
						" where a.aac001=b.aac001 and a.aaz159=c.aaz159 and a.aaz001="+aaz001+" and c.eac070 not in ('1','0')"
		  	if(aae140!=null&&aae140!=''){
			 	querySQLSim+=" and a.aae140='"+aae140+"'";
			}
		  	if(ezd001!=null&&ezd001!=''){
			 	querySQLSim+=" and a.ezd001='"+ezd001+"'";
			}
			if(aac008!=null&&aac008!=''){
				querySQLSim+=" and c.aac008='"+aac008+"'";
			}
			querySQLSim+=" and a2.aac001(+)=a.aac001 and a2.aaz001(+)="+aaz001+" and a2.aae140(+)='50' order by b.eac001,c.aae140 asc";
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else
 		{
 			alert('请先选择单位');
 			return false;
 		}
     }
</script>
</body>
</html>

