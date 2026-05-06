<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<title></title>
<tags:BasicExcelReadAndExp/>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getPersonCardInfoStub.js"></script>
<script type="text/javascript" src="BatchcardChange.js"></script>
<script type="text/javascript" src="getNewCardInfoByAaz001Stub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="按条件批量制卡" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar text="全部批量生成" handler="saveAll" isLast="true" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/cardmgmt/batchcardchange/SaveAction.do?method=save" method="post">
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
			cellspacing="1">
			<tr bgcolor="#ffffff">
				<td>
				<table>
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="getOrgInf"
							dispWidth="530" />
					</tr>
				</table>
				</td>
			</tr>
		</table>
		<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="人员列表" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
	width="782" height="420" pageSize="50" url="/com/insigma/siis/local/module/cardmgmt/batchcardchange/GetNewCardInfoByAaz001Action.do?method=getNewCardInfoByAaz001" >
	<odin:gridJsonDataModel id="eac001" root="data" totalProperty="totalCount">
	    <odin:gridDataCol name="check"/>
		<odin:gridDataCol name="eac001"/>
	  	<odin:gridDataCol name="aae135"/>
	  	<odin:gridDataCol name="aac003"/>
	  	<odin:gridDataCol name="aac001"/>
	  	<odin:gridDataCol name="aac004"/>
	  	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="eac051" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
        <odin:gridRowNumColumn />
	    <odin:gridColumn  header="selectall"  dataIndex="check" gridName="queryList" width="30" dataIndex="check" editor="checkbox" edited="true"/>
	    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
		<odin:gridColumn  header="身份证"    dataIndex="aae135" width="100"/>
	  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="80" />
	  	<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>
	  	<odin:gridColumn  header="性别" dataIndex="aac004" width="80" editor="select" codeType="AAC004"/>
	  	<odin:gridColumn  header="单位名称" dataIndex="aae044" width="140"/>
	  	<odin:gridColumn  header="卡号" dataIndex="eac051" width="120" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:form>
</odin:base>
</body>
</html>

