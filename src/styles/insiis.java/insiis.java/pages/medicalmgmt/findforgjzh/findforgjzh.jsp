<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>共济账户绑定查询</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="findforgjzh.js"></script>
</head>
<body>
<odin:base>
	<table width="98%">
		<tr>
			<td><odin:groupBox title="输入查询条件">
				<table>
					<tr>
						<odin:textEdit property="aae13501" label="绑定人身份证号"></odin:textEdit>
						<odin:select property="yxbz" label="&nbsp;&nbsp;有效标志"
							data="['1', '有效'],['0', '无效'] " value="1"></odin:select>
						<td></td><td><odin:button text="查询(<U>Q</U>)"
							handler="onQuery" /></td>
					</tr>

				</table>
			</odin:groupBox></td>
		</tr>
	</table>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" topBarId="myToolBar1" bbarId="pagetoolbar" title="绑定信息"
		isFirstLoadData="true" forceNoScroll="false" url="/common/pageQueryAction.do?method=query"
		width="768" height="350" autoFill="false" pageSize="20">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac003_1" />
			<odin:gridDataCol name="eac001_1" />
			<odin:gridDataCol name="aae135_1" />
			<odin:gridDataCol name="dz" />
			<odin:gridDataCol name="aae100" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="绑定人姓名" dataIndex="aac003" edited="true"
				editor="text" width="70" />
			<odin:gridColumn header="绑定人社保编码" dataIndex="eac001" edited="true"
				width="90" editor="text" />
			<odin:gridColumn header="绑定人身份证号" dataIndex="aae135" edited="true"
				editor="text" width="150" />
			<odin:gridColumn header="被绑定人姓名" dataIndex="aac003_1" edited="true"
				editor="text" width="70" />
			<odin:gridColumn header="被绑定人社保编码" dataIndex="eac001_1" edited="true"
				width="90" editor="text" />
			<odin:gridColumn header="被绑定人身份证号" dataIndex="aae135_1" edited="true"
				editor="text" width="150" />
			<odin:gridColumn header="地址" dataIndex="dz" edited="true"
				editor="text" width="50" />
			<odin:gridColumn header="有效标志" dataIndex="aae100" edited="true"
				editor="select" width="70" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>
	</odin:editgrid>
	<script>
</script>
</odin:base>
</body>
</html>

