<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>家庭账户共济关系认定</title>
<odin:head />
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="FamilyAccountAffirm.js"></script>
<script type="text/javascript" src="checkBeBoundPeopleStub.js"></script>
<script type="text/javascript" src="queryBoundInfoStub.js"></script>
<script type="text/javascript" src="queryBoundInfo1Stub.js"></script>
<script type="text/javascript" src="checkBoundPeopleStub.js"></script>

</head>
<body>
<odin:base>
	<br>
	<table>
		<tr>
			<td height="8"></td>
		</tr>
	</table>
	<!-- <odin:keyMap property="testAddKey">
	<odin:keyMapItem key="C" alt="true"  fn="deleteInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save"></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem> 
</odin:keyMap>  -->
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<!--	<odin:buttonForToolBar text="删除(<U>D</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"/>-->
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:separator />
		<odin:buttonForToolBar text="新增(<U>N</U>)" handler="addAffirm" iconCls="iconToolBarBtnAdd"/>
		<odin:separator />
		<odin:buttonForToolBar text="取消(<U>C</U>)" handler="cancelAffirm" iconCls="iconToolBarBtnRemove"/>
		<odin:separator />
		<odin:buttonForToolBar  text="修改(<U>S</U>)" handler="saveAffirm" iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:buttonForToolBar   text="打印(<U>S</U>)"  handler="doSavenew" iconCls="iconToolBarBtnSave" isLast="true"/>
	</odin:toolBar>

	<odin:form styleId="thisForm"
		action="/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/SaveAction.do?method=save"
		method="post">
		<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="clear" />
		<odin:groupBox title="人员信息">
			<table>
				<tr>
					 <tags:BasicPeopleInfoSimple />
					 <odin:textEdit property="aac003" label="&nbsp;&nbsp;被绑定人(使用方)姓名" size="16" />
					 <odin:textEdit property="aae135" label="&nbsp;&nbsp;被绑定人身份证号" />
					 <odin:hidden property="flag"/>
					 <odin:hidden property="aaz220"/>
				</tr> 
				<tr>
					<odin:select property="aae100" codeType="AAE100" label="有效标志" value="1" size="20"/>
				</tr>
				<tr>
					<odin:hidden property="aac002" />
					<odin:textEdit property="eac002" label="绑定人社保编码" required="true"
						readonly="true" size="20">
					</odin:textEdit>
					<odin:textEdit property="aac004" label="&nbsp;&nbsp;绑定人(授权方)姓名"
						size="16" readonly="true">
					</odin:textEdit>
					<odin:textEdit property="aae136" label="&nbsp;&nbsp;绑定人身份证号"
						size="27" readonly="true">
					</odin:textEdit>
				</tr>
				<tr>
					<odin:textEdit property="aae005" label="联系电话" size="20" readonly="false"/>
					<odin:select property="aaa170" codeType="AAA170" label="被绑定人(使用方)是绑定人(授权方)的" filter=" aaa102 in('1','2','3') "  colspan="4" size="20"/>
				</tr>
				<tr>
					<odin:textEdit property="aae013" label="备注" colspan="6" size="120">
					</odin:textEdit>
				</tr>
			</table>
		</odin:groupBox>
		
		<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
		<odin:editgrid property="grid" autoFill="false" width="784"
			height="200" sm="row" title="已绑定信息" rowDbClick="doClick">
			<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aaz220" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aac002" />
				<odin:gridDataCol name="aaa170" />
				<odin:gridDataCol name="aae005" />
				<odin:gridDataCol name="eac002" />
				<odin:gridDataCol name="aac004" />
				<odin:gridDataCol name="aae136" />
				<odin:gridDataCol name="aae100" />
				<odin:gridDataCol name="aae013" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae016" />
				<odin:gridDataCol name="aae036" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid" editor="checkbox" edited="true" />
				<odin:gridColumn header="人员绑定关系ID" dataIndex="aaz220" hidden="true" width="80" />
				<odin:gridColumn header="被绑定人ID" dataIndex="aac001" hidden="true" width="80" />
				<odin:gridColumn header="被绑定人社保编码" dataIndex="eac001" width="80" />
				<odin:gridColumn header="被绑定人姓名" dataIndex="aac003" width="80" />
				<odin:gridColumn header="被绑定人身份证号" dataIndex="aae135" width="150" />
				<odin:gridColumn header="绑定人ID" dataIndex="aac002" hidden="true" width="80" />
				<odin:gridColumn header="绑定关系" dataIndex="aaa170"  hidden="true" width="80" />
				<odin:gridColumn header="联系电话" dataIndex="aae005" hidden="true" width="80" />
				<odin:gridColumn header="绑定人社保编码" dataIndex="eac002" width="80" />
				<odin:gridColumn header="绑定人姓名" dataIndex="aac004" width="80" />
				<odin:gridColumn header="绑定人身份证号" dataIndex="aae136" width="150" />
				<odin:gridColumn header="有效标志" dataIndex="aae100" editor="select" edited="false" width="80" />
				<odin:gridColumn header="备注" dataIndex="aae013" width="100" />
				<odin:gridColumn header="经办人" dataIndex="aae011" width="80" />
				<odin:gridColumn header="复核标志" dataIndex="aae016" width="80" hidden="true"/>
				<odin:gridColumn header="经办时间" dataIndex="aae036" width="80"
					isLast="true" />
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
	document.all.aac001.value='<%=request.getParameter("aac001")%>';
	var aac001=document.all.aac001.value;
	
	if(aac001!=""||aac001!=null){
		odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/QueryBoundInfoAction.do?method=queryBoundInfo',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	});
</script>
</body>
</html>

