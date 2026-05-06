<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>征缴生成基金款项明细参数维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FundCollectionParaMaintain.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/fundcollectionparamaintain/SaveAction.do?method=save" method="post">
	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="查询" handler="search" />
		<odin:buttonForToolBar text="清屏" handler="clear"/>
		<odin:buttonForToolBar text="保存" handler="save" isLast="true" />
	</odin:toolBar>
	<odin:groupBox title="征缴生成基金款项明细参数维护">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
				<odin:textIconEdit property="aaa121_s" size="80" readonly="true"
					label="业务类型" required="false" colspan="4" iconClick="openaaa121"></odin:textIconEdit>
				<odin:hidden property="aaa121"/>
				
			</tr>
			<tr>
			<odin:textEdit property="eaa020" label="SQL参数" size="80" maxlength="200" ></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aaa121" codeType="aaa121"></odin:gridSelectColJs>
	<odin:editgrid property="ad30" title="征缴生成基金款项明细参数" width="780"
		height="385" autoFill="false" rowDbClick="doubleclick">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="aaa121_s" />
			<odin:gridDataCol name="eaa020" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="业务类型串" width="100"
				dataIndex="aaa121_s"  edited="false" />
			<odin:gridColumn header="业务类型串" width="100" dataIndex="aaa121"
				edited="false" hidden="true"/>
			<odin:gridColumn header="SQL参数" width="100" dataIndex="eaa020"
				edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>
	</odin:form>
</odin:base>
</body>
</html>



