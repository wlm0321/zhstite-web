<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getCardInfoByEac109Stub.js"></script>
<script type="text/javascript" src="CardReg.js"></script>
<script type="text/javascript" src="getCardInfoByaac001Stub.js"></script>
<script type="text/javascript" src="getCardInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="getOrgInfoByaac001Stub.js"></script>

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
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave"
	isLast="true" />
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
<odin:form action="/com/insigma/siis/local/module/cardmgmt/cardreg/SaveAction.do?method=save" method="post">


		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
			cellspacing="1">
			<tr bgcolor="#ffffff">
				<td>
				<table>
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="getOrgInf"
							dispWidth="530" />
					</tr>
					<tr>
					   <odin:textEdit property="eaz044" label=" 领卡人姓名" required="true"></odin:textEdit>		
					   <odin:textEdit property="eaz045" label="领卡人信息" required="true" width="450"></odin:textEdit>			
					</tr>
					<tr>
					   <odin:textEdit property="eac109" label="卡批次号" onchange="getCardInfo()"></odin:textEdit>					
					</tr>
				</table>
				</td>
			</tr>
		</table>
	<odin:editgrid property="ab02" title="人员卡信息" width="784" height="320" autoFill="false" >
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="check" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="eac051" />
				<odin:gridDataCol name="aac001" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="50" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="身份证" width="200"
					dataIndex="aae135"  edited="false" />
				<odin:gridColumn header="姓名" width="100" dataIndex="aac003"
					edited="false" editor="text" />
				<odin:gridColumn header="卡号" width="200" dataIndex="eac051"
					  edited="false" />				  
				<odin:gridColumn header="人员ID" width="100" dataIndex="aac001"
					hidden="true" editor="text" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
		</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</body>
</html>

	

