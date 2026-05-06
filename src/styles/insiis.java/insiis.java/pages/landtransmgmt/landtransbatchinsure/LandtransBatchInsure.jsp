<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地批量参保</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="LandtransBatchInsure.js"></script>
<script type="text/javascript" src="checkPersonInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/landtransmgmt/landtransbatchinsure/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="单位">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
			</tr>
			<tr>
			<td colspan="6">
				<table>
					<tr>
						<td>
							<input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/>
						</td>
					</tr>
				</table>
			</td>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:editgrid property="grid" width="784" height="300">
		<odin:gridDataModel>
  			<odin:gridDataCol name="aac003" />
  			<odin:gridDataCol name="aae135" />
  			<odin:gridDataCol name="aaz289" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
  			<odin:gridColumn header="姓名"  dataIndex="aac003" />
  			<odin:gridColumn header="身份证号" dataIndex="aae135" />
  			<odin:gridColumn header="缴费档次" dataIndex="aaz289" editor="select" edited="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
        	{data:[]}
     	</odin:gridJsonData>
	</odin:editgrid>
	
	<odin:editgrid property="grid_error" title="错误数据" width="784" height="300">
		<odin:gridDataModel>
  			<odin:gridDataCol name="aac003" />
  			<odin:gridDataCol name="aae135" />
  			<odin:gridDataCol name="aaz289" />
  			<odin:gridDataCol name="errorMessage" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
  			<odin:gridColumn header="姓名"  dataIndex="aac003" />
  			<odin:gridColumn header="身份证号" dataIndex="aae135" />
  			<odin:gridColumn header="缴费档次" dataIndex="aaz289" editor="select"/>
  			<odin:gridColumn header="错误原因" dataIndex="errorMessage" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
        	{data:[]}
     	</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

