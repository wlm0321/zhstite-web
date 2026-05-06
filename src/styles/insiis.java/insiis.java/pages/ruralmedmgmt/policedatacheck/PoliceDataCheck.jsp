<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBk">
<title>公安数据核对</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PoliceDataCheck.js"></script>
<script type="text/javascript" src="checkStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
</head>
<body>
<odin:base>
	<div id="btnToolBarDiv" style="height: 0"></div>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:buttonForToolBar text="清屏" handler="doreset" />
		<odin:buttonForToolBar text="核对" handler="Check" />
		<odin:buttonForToolBar isLast="true" text="保存" handler="Save" />
	</odin:toolBar>
	<odin:groupBox title="导入公安数据">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<td>
					<input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/>
				</td>
			</tr>
		</table>	
	</odin:groupBox>
	<odin:editgrid property="ac06" title="公安人员信息" width="784" height="400">
		<odin:gridDataModel>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac005"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="check" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac005" header="民族" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" header="出生日期" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="check" header="核对结果" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:editgrid>
</odin:base>
</body>
</html>

