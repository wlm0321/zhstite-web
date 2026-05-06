<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>体检人员名单</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="examPersonList.js"></script>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<br>
<br>

<odin:groupBox title="查询信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
  <tr>
	 <odin:textEdit property="aae001" label="年度" required="true" size="15"/>
	 <odin:select property="aae140" label="险种" codeType="AAE140" filter="aaa102 in ('20','25')" size="15"/>
	 <odin:select property="aae040" label="体检对象" codeType="AAE040" size="15"/>
   </tr>
	 <odin:select property="aae050" label="年龄段" codeType="AAE050" size="15"/>
 	 <odin:select property="aae052" label="体检标准" codeType="AAE052" size="15"/>
     <odin:select property="aae053" label="是否事业中人" codeType="AAE053" size="15"/>
   <tr>
   </tr>
   <tr>
     <odin:select property="aae054" label="是否事业老人" codeType="AAE054" size="15"/>
     <odin:select property="aae055" label="是否省属单位" codeType="AAE055" size="15"/>
     <tags:BasicPeopleInfoSimple inputWidth="122"/>
   </tr>
   <tr>
     <odin:select property="bdsftj" label="本地是否体检" data="['0','未体检'],['1','已体检']" size="15"/>
     <odin:select property="ydsftj" label="异地是否体检" data="['0','未体检'],['1','已体检']" size="15"/>
 	 <td align="left" colspan="1"><td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
   </tr>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="eac001"/>
	 <odin:hidden property="aae135"/>
	 <odin:hidden property="aac003"/>
</table>
</odin:groupBox>
<odin:gridSelectColJs name="aab301" codeType="aab301"/>
<odin:gridSelectColJs name="eab009" codeType="eab009"/>
<odin:gridSelectColJs name="aae140" codeType="aae140"/>
<odin:gridSelectColJs name="aae040" codeType="aae040"/>
<odin:gridSelectColJs name="aae050" codeType="aae050"/>
<odin:gridSelectColJs name="aae052" codeType="aae052"/>
<odin:gridSelectColJs name="aae053" codeType="aae053"/>
<odin:gridSelectColJs name="aae054" codeType="aae054"/>
<odin:gridSelectColJs name="aae055" codeType="aae055"/>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出体检名单EXCEL" handler="expMyExcelML" tooltip="导出体检名单EXCEL"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:gridWithPagingTool property="grid1" autoFill="false" title="体检信息" topToolBar="myToolBar" url="/common/pageQueryAction.do?method=query" width="778" height="400" >
<odin:gridJsonDataModel>
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aae001"/>
   <odin:gridDataCol name="bdsftj"/>
   <odin:gridDataCol name="ydsftj"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac003"/>
   <odin:gridDataCol name="aae135"/>
   <odin:gridDataCol name="aab301"/>
   <odin:gridDataCol name="eab009"/>
   <odin:gridDataCol name="aae140"/>
   <odin:gridDataCol name="aae040"/>
   <odin:gridDataCol name="aae050"/>
   <odin:gridDataCol name="aae052"/>
   <odin:gridDataCol name="aae053"/>
   <odin:gridDataCol name="aae054"/>
   <odin:gridDataCol name="aae055"/>
   <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" />
  <odin:gridColumn  header="体检年度" dataIndex="aae001" hidden="true" />
  <odin:gridColumn  header="本地是否体检" dataIndex="bdsftj" edited="false" editor="text" width="80" />
  <odin:gridColumn  header="异地是否体检" dataIndex="ydsftj" edited="false" editor="text" width="80" />
  <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" editor="text" width="80" />
  <odin:gridColumn  header="姓名" dataIndex="aac003" edited="false" editor="text" width="60" />
  <odin:gridColumn  header="身份证号" dataIndex="aae135" edited="false" editor="text" width="120" />
  <odin:gridColumn  header="户籍所属区县" dataIndex="aab301" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="户籍所属镇街道" dataIndex="eab009" editor="select" edited="false" width="90" />
  <odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="体检对象" dataIndex="aae040" editor="select" edited="false" width="60" />
  <odin:gridColumn  header="年龄段" dataIndex="aae050" editor="select" edited="false" width="100" />
  <odin:gridColumn  header="体检标准" dataIndex="aae052" editor="select" edited="false" width="60" />
  <odin:gridColumn  header="是否事业中人" dataIndex="aae053" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="是否事业老人" dataIndex="aae054" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="是否省属单位" dataIndex="aae055" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="备注" dataIndex="aae013" editor="text" edited="false" width="100" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
    	data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:base>
<script>
	Ext.onReady(function(){
		var date=SysParam.sysdate;
	    var ym=date.format('Ym');
	    var sql=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
        var params = {};
        params.querySQL = sql;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;  
        document.all.aae001.value =data[0].aae001;	
	});
</script>
<tags:SysParam/>
</body>
</html>

