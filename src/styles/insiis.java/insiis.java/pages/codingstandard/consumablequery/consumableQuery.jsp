<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保医用耗材查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="consumableQuery.js"></script>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="gan009" label="国家医保耗材分类编码" size="20" />
						<odin:textEdit property="gan015" label="国家医保医用耗材分类名称" size="20" />
						<td align="right" colspan="1"><odin:button
							text="查询(<U>Q</U>)" handler="query" /></td>
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="grid1" autoFill="false"
		title="医保医用耗材信息" topToolBar="myToolBar1"
		url="/common/pageQueryAction.do?method=query" pageSize="2000"
		width="768" height="540" isFirstLoadData="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="gan001" />
			<odin:gridDataCol name="gan002" />
			<odin:gridDataCol name="gan003" />
			<odin:gridDataCol name="gan004" />
			<odin:gridDataCol name="gan005" />
			<odin:gridDataCol name="gan006" />
			<odin:gridDataCol name="gan007" />
			<odin:gridDataCol name="gan008" />
			<odin:gridDataCol name="gan009" />
			<odin:gridDataCol name="gan010" />
			<odin:gridDataCol name="gan011" />
			<odin:gridDataCol name="gan012" />
			<odin:gridDataCol name="gan013" />
			<odin:gridDataCol name="gan014" />
			<odin:gridDataCol name="gan015" />
			<odin:gridDataCol name="gan016" />
			<odin:gridDataCol name="gan017" />
			<odin:gridDataCol name="gan018" />
			<odin:gridDataCol name="gan019" />
			<odin:gridDataCol name="gan020" />
			<odin:gridDataCol name="gan021" />
			<odin:gridDataCol name="gan022" />
			<odin:gridDataCol name="gan023" />
			<odin:gridDataCol name="gan024" />
			<odin:gridDataCol name="gan025" />
			<odin:gridDataCol name="gan026" />
			<odin:gridDataCol name="gan027" />
			<odin:gridDataCol name="gan028" />
			<odin:gridDataCol name="gan029" />
			<odin:gridDataCol name="gan030" />
			<odin:gridDataCol name="gan031" />
			<odin:gridDataCol name="gan032" />
			<odin:gridDataCol name="gan033" />
			<odin:gridDataCol name="gan034" />
			<odin:gridDataCol name="gan035" />
			<odin:gridDataCol name="gan036" />
			<odin:gridDataCol name="gan037" />
			<odin:gridDataCol name="gan038" />
			<odin:gridDataCol name="gan039" />
			<odin:gridDataCol name="gan040" />
			<odin:gridDataCol name="gan041" />
			<odin:gridDataCol name="gan042" />
			<odin:gridDataCol name="gan043" />
			<odin:gridDataCol name="gan044" />
			<odin:gridDataCol name="gan045" />
			<odin:gridDataCol name="gan046" />
			<odin:gridDataCol name="gan047" />
			<odin:gridDataCol name="gan048" />
			<odin:gridDataCol name="gan049" />
			<odin:gridDataCol name="gan050" />
			<odin:gridDataCol name="gan051" />
			<odin:gridDataCol name="gan052" />
			<odin:gridDataCol name="gan053" />
			<odin:gridDataCol name="gan054" />
			<odin:gridDataCol name="gan055" />
			<odin:gridDataCol name="gan056" />
			<odin:gridDataCol name="gan057" />
			<odin:gridDataCol name="gan058" />
			<odin:gridDataCol name="gan059" />
			<odin:gridDataCol name="gan060" />
			<odin:gridDataCol name="gan061" />
			<odin:gridDataCol name="gan062" />
			<odin:gridDataCol name="gan063" />
			<odin:gridDataCol name="gan064" />
			<odin:gridDataCol name="gan065" />
			<odin:gridDataCol name="gan066" />
			<odin:gridDataCol name="gan067" />
			<odin:gridDataCol name="gan068" />
			<odin:gridDataCol name="gan069" />
			<odin:gridDataCol name="gan070" />
			<odin:gridDataCol name="gan071" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="序号" dataIndex="gan001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="浙江省药械采购平台的产品代码" dataIndex="gan002"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="浙江省药械采购平台的分类" dataIndex="gan003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="浙江省药械采购平台的二级目录" dataIndex="gan004"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="浙江省药械采购平台的产品名称" dataIndex="gan005"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="浙江省药械采购平台的投标企业" dataIndex="gan006"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="统一社会信用代码" dataIndex="gan007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="企业名称" dataIndex="gan008" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家医保耗材分类编码" dataIndex="gan009" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家平台流水号" dataIndex="gan010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan023" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家平台UDI-DI" dataIndex="gan011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家平台的规格型号ID" dataIndex="gan012" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家平台的规格" dataIndex="gan013" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家平台的型号" dataIndex="gan014" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家医保医用耗材分类名称" dataIndex="gan015" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="注册备案号" dataIndex="gan016" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家平台的单件产品名称" dataIndex="gan017" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="是否可单独收费" dataIndex="gan018" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="是否可医保报销" dataIndex="gan019" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="收费名称" dataIndex="gan020" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan021" width="80"
				editor="text" edited="false" />
			
			<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan024" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan026" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan027" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan029" width="80"
				editor="text" edited="false" isLast="ture" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>
	</odin:gridWithPagingTool>

</odin:base>

</body>
</html>

<tags:SysParam />

