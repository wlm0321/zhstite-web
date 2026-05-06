<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	String eab009 = com.lbs.leaf.cp.util.SysUtil.getCacheCurrentUser().getUser().getDept();
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>新农医参保人员名单打印</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InsureListPrint.js"></script>
<script type="text/javascript" src="getEaz077Stub.js"></script>
<script type="text/javascript" src="getEaz076Stub.js"></script>
</head>
<body>
<odin:base>
	<div id="btnToolBarDiv" style="height: 0"></div>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="打印" handler="Print" />
	</odin:toolBar>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="eab009" label="镇(街道)" codeType="EAB009" value="<%=eab009 %>" filter=" aaa102 between '330782001' and '330782015'" width="128" onchange="filterEaz076"></odin:select>
				<odin:select property="eaz076" label="街村委会"  onchange="filterEaz077" width="128" ></odin:select>
				<odin:select property="eaz077" label="街路巷" width="128"></odin:select>
				<odin:dateEdit property="aae001" label="年度" width="80" format="Y" value="<%=year%>"></odin:dateEdit>
			</tr>
		</table>
	</odin:groupBox>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	var eab009 = document.all.eab009.value;
	if(eab009 != "330782001" && eab009 != "330782003" && eab009 != "330782004" && eab009 != "330782005"
	 && eab009 != "330782006" && eab009 != "330782007" && eab009 != "330782008" && eab009 != "330782009"
	 && eab009 != "330782010" && eab009 != "330782011" && eab009 != "330782013" && eab009 != "330782014"
	 && eab009 != "330782015"){
	 	document.all.eab009.readonly = false;
	 	//odin.setSelectValue('eab009','330782001');
	 	//filterEaz076();
	}
	else{
		document.all.eab009.readonly = true;
		odin.setComboReadOnly('eab009',true);
		filterEaz076();
	}
});
</script>
</body>
</html>

