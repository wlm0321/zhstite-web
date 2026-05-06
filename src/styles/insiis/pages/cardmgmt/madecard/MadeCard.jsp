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
<script type="text/javascript" src="MadeCard.js"></script>
<script type="text/javascript" src="getNewCardInfoByaac001Stub.js"></script>
<script type="text/javascript" src="getNewCardInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="getNewOrgInfoByaac001Stub.js"></script>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/cardmgmt/madecard/SaveAction.do?method=save" method="post">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" />
	<odin:buttonForToolBar text="社保卡制卡保存(<u>X</u>)" handler="societycardsave" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="X" alt="true"  fn="societycardsave" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />


		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
			cellspacing="1">
			<tr bgcolor="#ffffff">
				<td>
				<table>
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="getOrgInf"
							dispWidth="530" />
							<odin:hidden property="aac001"/>
					</tr>
				</table>
				</td>
			</tr>
		</table>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac054" codeType="EAC054"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac057" codeType="EAC057"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac056" codeType="EAC056"></odin:gridSelectColJs>
	<odin:editgrid property="ab02" title="人员卡信息" width="784" height="420" autoFill="false" >
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="check" />
			    <odin:gridDataCol name="eac109" />
			    <odin:gridDataCol name="eac054" />
			    <odin:gridDataCol name="eac057" />
			    <odin:gridDataCol name="eac056" />
			    <odin:gridDataCol name="eac051" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aac006" />
				<odin:gridDataCol name="aae005" />
				<odin:gridDataCol name="aae006" />
				<odin:gridDataCol name="aae044" />
				<odin:gridDataCol name="aac156" />
				<odin:gridDataCol name="aac001" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="50" dataIndex="check"
					editor="checkbox" edited="true"/>
				<odin:gridColumn header="卡批次号" width="100" dataIndex="eac109"
					  edited="false" hidden="true" />
				<odin:gridColumn header="卡状态" width="80" codeType="EAC054" editor="select" dataIndex="eac054"
					  edited="false" />		
				<odin:gridColumn header="卡变动原因" width="80" codeType="EAC057" editor="select" dataIndex="eac057"
					  edited="false" />	
				<odin:gridColumn header="挂失方式" width="80" codeType="EAC056" editor="select" dataIndex="eac056"
					  edited="false" />						  					  			  
				<odin:gridColumn header="卡号" width="150"  dataIndex="eac051"
					  edited="false" />
				<odin:gridColumn id="yes" header="身份证" width="150"
					dataIndex="aae135"  edited="false" />
				<odin:gridColumn header="性别" width="60"
					dataIndex="aac004"  edited="false" codeType="AAC004" editor="select"/>
				<odin:gridColumn header="姓名" width="80" dataIndex="aac003"
					edited="false" editor="text" />
				<odin:gridColumn header="出生日期" width="80" dataIndex="aac006"
					edited="false" editor="text"  />
                <odin:gridColumn header="联系电话" width="80" dataIndex="aae005"
					edited="false" editor="text" hidden="true"/>
				<odin:gridColumn header="家庭地址" width="100" dataIndex="aae006"
					edited="false" editor="text"  />
				<odin:gridColumn header="单位名称" width="150" dataIndex="aae044"
					edited="false" editor="text"  />
				<odin:gridColumn header="照片编号" width="100" dataIndex="aac156"
					edited="false" editor="text" />
				<odin:gridColumn header="人员ID" width="60" dataIndex="aac001"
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
<odin:hidden property="eac109"/>
</body>
</html>

	

