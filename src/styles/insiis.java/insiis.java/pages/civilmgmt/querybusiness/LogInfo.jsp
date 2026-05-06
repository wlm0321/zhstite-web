<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员信息查询</title>
<odin:head/>
<script type="text/javascript" src="LogInfo.js"></script>
<script type="text/javascript" src="../../civilcheckmgmt/simpleinfoquery/SimpleInfoQuery.js"></script>
<script type="text/javascript" src="../../civilcheckmgmt/simpleinfoquery/queryInfoStub.js"></script>
<%
	String hkc001=request.getParameter("hkc001");
	String aac001=request.getParameter("aac001");
%>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:groupBox title="流程日志">
<odin:gridSelectColJs name="hkc184" codeType="HKC184" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" width="710" height="200" url="/common/pageQueryAction.do?method=query" autoFill="true" sm="row"  >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="title"/> 
	  <odin:gridDataCol name="hkc184"/>
	  <odin:gridDataCol name="hkc052"/>
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="aae012"/>
	  <odin:gridDataCol name="aae217" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="70" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="120" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="opseno" hidden="true"  edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true"   dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="业务名称"   width="160"  dataIndex="title" edited="false"/>
	  <odin:gridColumn  header="结果" width="90" edited="false" dataIndex="hkc184" editor="select" codeType="hkc184" />
	  <odin:gridColumn  header="备注"  width="190" dataIndex="hkc052" edited="false"/>
	  <odin:gridColumn  header="aae011" hidden="true"  dataIndex="aae011" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办人"   width="70" dataIndex="aae012" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间"  width="110"  dataIndex="aae217"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>	
</odin:gridWithPagingTool>	
</odin:groupBox>
<odin:groupBox title="接口信息">
	<table>
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
		    <odin:hidden property="aac001"/>
		    <odin:hidden property="hkc001"/>
		    <odin:hidden property="aac003"/>
		    <odin:hidden property="aae135"/>
			<odin:select property="hkc002" label="养老金额发放" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			<odin:select property="hkc003" label="失业金额发放" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
		</tr>
		<tr>
			<odin:select property="hkc004" label="车辆情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			<odin:select property="hkc005" label="购房情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
		</tr>
		<tr>
			<odin:select property="hkc006" label="住房公积金情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			<odin:select property="hkc007" label="工商登记情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
		</tr>
		<tr>
			<odin:select property="hkc008" label="银行存款情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			<odin:select property="hkc064" label="股票" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			<odin:select property="hkc065" label="基金" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
		</tr>
	</table>
</odin:groupBox>
</odin:base>
<script>
	Ext.onReady(function(){
		query2(<%=hkc001%>);
		queryInfo(<%=aac001%>,'0','',querySucc,queryFail);
	});
</script>
</body>
</html>


