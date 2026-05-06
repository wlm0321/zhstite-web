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
<script type="text/javascript" src="buildinjuryfundcalc.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getAb02InfoStub.js"></script>
<script type="text/javascript" src="buildInjuryCalcStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/buildinjuryfundcalc/SaveAction.do?method=save"
		method="post">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:buttonForToolBar text="打印单据" />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="计算(<U>J</U>)" handler="calc" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br>
<br>
		<odin:groupBox title="单位信息">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo"  selectFailure="orgSearch" dispWidth="520"/>
					<odin:hidden property="aab019"/>
			   </tr>
		    </table>	
	    </odin:groupBox>
		<odin:groupBox title="建设项目信息">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut/>
				<tr>
				<odin:numberEdit property="aae019" label="项目合同金额(元)"  maxlength="16" decimalPrecision="2" readonly="true" ></odin:numberEdit>
				<odin:dateEdit property="elb001" label="开工日期" readonly="true"  />
				    <odin:dateEdit property="elb002" label="竣工日期" readonly="true"  />
				   	
				</tr>
				
				<tr>
					<odin:select property="aab033" label="征收方式" codeType="aab033" filter=" aaa102 in ('1','3')"></odin:select>
					<odin:select property="aaz289" label="缴费费率" codeType="aaz289" readonly="true"/>
					<odin:textEdit property="aae020" label="核定金额" readonly="true"/>
					
				</tr>
				
			</table>
		</odin:groupBox>
		
			<odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="aab033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab453" codeType="aab453"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>

		<odin:editgrid property="ab02" title="险种信息" width="784" height="280"
			autoFill="false" beforeedit="filterAaz289" >
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aab033" />
				<odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="aab453" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab051" />
				<odin:gridDataCol name="aaz040" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="50" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="险种类型" width="150"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
				<odin:gridColumn header="征收方式" width="200" dataIndex="aab033"
					codeType="AAB033" editor="select" />
				<odin:gridColumn header="征收费率" editorId="aaz289_filter" width="200"
					dataIndex="aaz289" codeType="AAZ289" editor="select" />
				<odin:gridColumn header="缴费周期" width="100" dataIndex="aab453"
					codeType="AAB453" editor="select" />
				<odin:gridColumn header="组织ID" width="100" hidden="true"
					dataIndex="aaz001" />
				<odin:gridColumn header="参保状态" width="100" hidden="true"
					dataIndex="aab051"  />
				<odin:gridColumn header="单位参保情况ID" width="100" hidden="true"
					dataIndex="aaz040" isLast="true"/>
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
<tags:SysCalControl/>


